package com.hotel.pms.service;

import com.hotel.pms.dto.NightAuditReportDTO;
import com.hotel.pms.model.Charge;
import com.hotel.pms.model.Folio;
import com.hotel.pms.model.NightAuditLog;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.model.Room;
import com.hotel.pms.repository.ChargeRepository;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.NightAuditLogRepository;
import com.hotel.pms.repository.ReservationRepository;
import com.hotel.pms.repository.RoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NightAuditService {

    private static final BigDecimal IVA_RATE = new BigDecimal("0.19");

    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;
    private final FolioRepository folioRepository;
    private final ChargeRepository chargeRepository;
    private final NightAuditLogRepository auditLogRepository;
    private final ReservationService reservationService;
    private final FolioService folioService;

    public NightAuditService(ReservationRepository reservationRepository,
                             RoomRepository roomRepository,
                             FolioRepository folioRepository,
                             ChargeRepository chargeRepository,
                             NightAuditLogRepository auditLogRepository,
                             ReservationService reservationService,
                             FolioService folioService) {
        this.reservationRepository = reservationRepository;
        this.roomRepository = roomRepository;
        this.folioRepository = folioRepository;
        this.chargeRepository = chargeRepository;
        this.auditLogRepository = auditLogRepository;
        this.reservationService = reservationService;
        this.folioService = folioService;
    }

    public NightAuditReportDTO runNightAudit() {
        return runNightAudit(LocalDate.now());
    }

    @Transactional
    public NightAuditReportDTO runNightAudit(LocalDate auditDate) {
        // Idempotencia: no ejecutar dos veces el mismo dia
        if (auditLogRepository.findByAuditDate(auditDate).isPresent()) {
            throw new IllegalArgumentException("Night audit ya ejecutado para la fecha: " + auditDate);
        }

        List<Reservation> inHouse = reservationRepository.findByStatus("EN_CURSO");
        List<Reservation> noShowCandidates = reservationRepository.findByStatusAndCheckInDate("CONFIRMADA", auditDate);

        int arrivalsCount = 0;
        int departuresCount = 0;
        for (Reservation r : reservationRepository.findAll()) {
            if (auditDate.equals(r.getCheckInDate())) arrivalsCount++;
            if (auditDate.equals(r.getCheckOutDate())) departuresCount++;
        }

        BigDecimal roomChargesPosted = BigDecimal.ZERO;
        BigDecimal noShowPenaltiesPosted = BigDecimal.ZERO;

        // 1. Postear cargo de habitacion a todos los in-house
        for (Reservation reservation : inHouse) {
            Folio folio = folioService.getOrCreateFolio(reservation.getId());
            BigDecimal pricePerNight = (reservation.getRoom() != null && reservation.getRoom().getPricePerNight() != null)
                    ? reservation.getRoom().getPricePerNight() : BigDecimal.ZERO;
            BigDecimal taxAmount = pricePerNight.multiply(IVA_RATE).setScale(2, RoundingMode.HALF_UP);

            Charge charge = new Charge();
            charge.setFolio(folio);
            charge.setDescription("Cargo de habitación - Night Audit");
            charge.setAmount(pricePerNight);
            charge.setTaxAmount(taxAmount);
            charge.setOutlet("ROOM");
            charge.setEmployeeName("Night Audit");
            Charge saved = chargeRepository.save(charge);

            BigDecimal chargeTotal = saved.getAmount().add(saved.getTaxAmount() != null ? saved.getTaxAmount() : BigDecimal.ZERO);
            if (folio.getTotalAmount() == null) {
                folio.setTotalAmount(BigDecimal.ZERO);
            }
            folio.setTotalAmount(folio.getTotalAmount().add(chargeTotal));
            folioRepository.save(folio);

            roomChargesPosted = roomChargesPosted.add(chargeTotal);
        }

        // 2. Procesar no-shows
        int noShowCount = 0;
        for (Reservation reservation : noShowCandidates) {
            try {
                BigDecimal penalty = reservationService.processNoShow(reservation.getId());
                noShowPenaltiesPosted = noShowPenaltiesPosted.add(penalty);
                noShowCount++;
            } catch (Exception ignored) {
                // Si falla un no-show, continuar con los demás
            }
        }

        // 3. Resetear habitaciones para housekeeping (LIMPIEZA -> DISPONIBLE)
        int roomsReset = 0;
        for (Room room : roomRepository.findByStatus(Room.RoomStatus.LIMPIEZA)) {
            room.setStatus(Room.RoomStatus.DISPONIBLE);
            roomRepository.save(room);
            roomsReset++;
        }

        // 4. Generar reporte
        NightAuditReportDTO report = new NightAuditReportDTO();
        report.setAuditDate(auditDate);
        report.setExecutedAt(LocalDateTime.now());
        report.setInHouseCount(inHouse.size());
        report.setNoShowCount(noShowCount);
        report.setArrivalsCount(arrivalsCount);
        report.setDeparturesCount(departuresCount);
        report.setRoomChargesPosted(roomChargesPosted);
        report.setNoShowPenaltiesPosted(noShowPenaltiesPosted);
        report.setRoomsReset(roomsReset);
        report.setSummary(String.format(
                "Night Audit %s: %d in-house, %d no-shows, %d arrivals, %d departures, %d rooms reset, revenue posted: %s",
                auditDate, inHouse.size(), noShowCount, arrivalsCount, departuresCount, roomsReset, roomChargesPosted));

        // 5. Persistir log
        NightAuditLog log = new NightAuditLog();
        log.setAuditDate(auditDate);
        log.setExecutedAt(report.getExecutedAt());
        log.setStatus("SUCCESS");
        log.setInHouseCount(inHouse.size());
        log.setNoShowCount(noShowCount);
        log.setArrivalsCount(arrivalsCount);
        log.setDeparturesCount(departuresCount);
        log.setRoomChargesPosted(roomChargesPosted);
        log.setNoShowPenaltiesPosted(noShowPenaltiesPosted);
        log.setRoomsReset(roomsReset);
        log.setSummary(report.getSummary());
        auditLogRepository.save(log);

        // TODO Fase 14: Reconciliar cargos de POS (órdenes de restaurante cerradas con chargeToRoom) con folios.

        return report;
    }

}