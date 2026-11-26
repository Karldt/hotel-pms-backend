package com.hotel.pms.service;

import com.hotel.pms.model.Charge;
import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.model.Room;
import com.hotel.pms.repository.ReservationRepository;
import com.hotel.pms.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@Service
public class ReservationService {

    private static final BigDecimal IVA_RATE = new BigDecimal("0.19");
    private static final BigDecimal ONE_PLUS_IVA = new BigDecimal("1.19");

    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;
    private final ChargeService chargeService;
    private final FolioService folioService;
    private final TraRecordService traRecordService;

    public ReservationService(ReservationRepository reservationRepository,
                             RoomRepository roomRepository,
                             ChargeService chargeService,
                             FolioService folioService,
                             TraRecordService traRecordService) {
        this.reservationRepository = reservationRepository;
        this.roomRepository = roomRepository;
        this.chargeService = chargeService;
        this.folioService = folioService;
        this.traRecordService = traRecordService;
    }

    public Reservation createReservation(Reservation reservation) {
        LocalDate checkInDate = reservation.getCheckInDate();
        LocalDate checkOutDate = reservation.getCheckOutDate();

        if (checkInDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de check-in no puede ser una fecha en el pasado.");
        }

        if (!checkOutDate.isAfter(checkInDate)) {
            throw new IllegalArgumentException("La fecha de check-out debe ser posterior a la fecha de check-in.");
        }

        Long roomId = reservation.getRoom().getId();
        if (reservationRepository.existsOverlapping(roomId, checkInDate, checkOutDate)) {
            throw new IllegalArgumentException("La habitación ya está ocupada en las fechas seleccionadas.");
        }

        if (reservation.getRateType() == null || reservation.getRateType().isBlank()) {
            reservation.setRateType("FLEXIBLE");
        }
        if (reservation.getTotalPrice() == null) {
            reservation.setTotalPrice(BigDecimal.ZERO);
        }

        return reservationRepository.save(reservation);
    }

    public void processCheckIn(Long reservationId) {
        Optional<Reservation> optionalReservation = reservationRepository.findById(reservationId);
        if (optionalReservation.isEmpty()) {
            throw new IllegalArgumentException("No se encontró la reserva con id: " + reservationId);
        }

        Reservation reservation = optionalReservation.get();
        reservation.setStatus("EN_CURSO");

        Room room = reservation.getRoom();
        room.setStatus(Room.RoomStatus.OCUPADA);

        reservationRepository.save(reservation);
        roomRepository.save(room);

        // Generar registro TRA (Ley 2068/2020) - obligatorio en check-in
        traRecordService.generateTraRecord(reservation);
    }

    public void processCheckOut(Long reservationId) {
        Optional<Reservation> optionalReservation = reservationRepository.findById(reservationId);
        if (optionalReservation.isEmpty()) {
            throw new IllegalArgumentException("No se encontró la reserva con id: " + reservationId);
        }

        Reservation reservation = optionalReservation.get();
        reservation.setStatus("COMPLETADA");

        Room room = reservation.getRoom();
        room.setStatus(Room.RoomStatus.LIMPIEZA);

        reservationRepository.save(reservation);
        roomRepository.save(room);
    }

    // ===================== CANCELACION =====================

    public BigDecimal cancelReservation(Long reservationId) {
        return cancelReservation(reservationId, LocalDateTime.now());
    }

    public BigDecimal cancelReservation(Long reservationId, LocalDateTime cancellationTime) {
        Optional<Reservation> optionalReservation = reservationRepository.findById(reservationId);
        if (optionalReservation.isEmpty()) {
            throw new IllegalArgumentException("No se encontró la reserva con id: " + reservationId);
        }

        Reservation reservation = optionalReservation.get();
        String status = reservation.getStatus();
        if ("CANCELADA".equalsIgnoreCase(status) || "COMPLETADA".equalsIgnoreCase(status)
                || "NO_SHOW".equalsIgnoreCase(status)) {
            throw new IllegalArgumentException("La reserva no puede cancelarse en su estado actual: " + status);
        }

        BigDecimal penalty = calculateCancellationPenalty(reservation, cancellationTime);

        // Postear penalidad al folio antes de cambiar estado (ChargeService bloquea solo COMPLETADA)
        postPenaltyCharge(reservation, penalty, "Cancelación (penalidad)");

        reservation.setStatus("CANCELADA");
        reservation.setCancelledAt(cancellationTime);
        reservation.setPenaltyAmount(penalty);
        reservationRepository.save(reservation);

        Room room = reservation.getRoom();
        if ("EN_CURSO".equalsIgnoreCase(status)) {
            room.setStatus(Room.RoomStatus.LIMPIEZA);
        } else {
            room.setStatus(Room.RoomStatus.DISPONIBLE);
        }
        roomRepository.save(room);

        return penalty;
    }

    public BigDecimal calculateCancellationPenalty(Reservation reservation, LocalDateTime cancellationTime) {
        if (reservation == null) {
            throw new IllegalArgumentException("La reserva es obligatoria.");
        }
        if ("COMPLETADA".equalsIgnoreCase(reservation.getStatus())) {
            return BigDecimal.ZERO;
        }

        String rateType = reservation.getRateType() == null ? "FLEXIBLE" : reservation.getRateType().toUpperCase();
        BigDecimal pricePerNight = (reservation.getRoom() != null && reservation.getRoom().getPricePerNight() != null)
                ? reservation.getRoom().getPricePerNight() : BigDecimal.ZERO;

        LocalDateTime checkInDateTime = reservation.getCheckInDate().atTime(LocalTime.of(15, 0));
        long hoursUntilCheckIn = ChronoUnit.HOURS.between(cancellationTime, checkInDateTime);

        if ("PREPAID".equals(rateType)) {
            if (hoursUntilCheckIn < 24) {
                // Menos de 24h: pierde el monto completo (total)
                BigDecimal total = reservation.getTotalPrice() != null ? reservation.getTotalPrice() : BigDecimal.ZERO;
                return total.compareTo(BigDecimal.ZERO) > 0 ? total : pricePerNight.multiply(ONE_PLUS_IVA);
            } else if (hoursUntilCheckIn < 48) {
                return pricePerNight.multiply(ONE_PLUS_IVA);
            } else {
                return BigDecimal.ZERO;
            }
        }

        // FLEXIBLE
        if (hoursUntilCheckIn >= 48) {
            return BigDecimal.ZERO;
        }
        // 24-48h o menos de 24h: 1 noche + IVA
        return pricePerNight.multiply(ONE_PLUS_IVA);
    }

    // ===================== NO-SHOW =====================

    public BigDecimal processNoShow(Long reservationId) {
        Optional<Reservation> optionalReservation = reservationRepository.findById(reservationId);
        if (optionalReservation.isEmpty()) {
            throw new IllegalArgumentException("No se encontró la reserva con id: " + reservationId);
        }

        Reservation reservation = optionalReservation.get();
        if (!"CONFIRMADA".equalsIgnoreCase(reservation.getStatus())) {
            throw new IllegalArgumentException("Solo reservas confirmadas pueden marcarse como no-show.");
        }

        BigDecimal penalty = calculateNoShowPenalty(reservation);

        postPenaltyCharge(reservation, penalty, "No-Show (penalidad)");

        reservation.setStatus("NO_SHOW");
        reservation.setPenaltyAmount(penalty);
        reservationRepository.save(reservation);

        Room room = reservation.getRoom();
        room.setStatus(Room.RoomStatus.DISPONIBLE);
        roomRepository.save(room);

        return penalty;
    }

    public BigDecimal calculateNoShowPenalty(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("La reserva es obligatoria.");
        }
        String rateType = reservation.getRateType() == null ? "FLEXIBLE" : reservation.getRateType().toUpperCase();
        BigDecimal pricePerNight = (reservation.getRoom() != null && reservation.getRoom().getPricePerNight() != null)
                ? reservation.getRoom().getPricePerNight() : BigDecimal.ZERO;

        if ("PREPAID".equals(rateType)) {
            BigDecimal total = reservation.getTotalPrice() != null ? reservation.getTotalPrice() : BigDecimal.ZERO;
            return total.compareTo(BigDecimal.ZERO) > 0 ? total : pricePerNight.multiply(ONE_PLUS_IVA);
        }
        return pricePerNight.multiply(ONE_PLUS_IVA);
    }

    // ===================== EARLY DEPARTURE =====================

    public BigDecimal processEarlyDeparture(Long reservationId, LocalDate actualCheckOutDate, boolean notified24h) {
        Optional<Reservation> optionalReservation = reservationRepository.findById(reservationId);
        if (optionalReservation.isEmpty()) {
            throw new IllegalArgumentException("No se encontró la reserva con id: " + reservationId);
        }

        Reservation reservation = optionalReservation.get();
        if (!"EN_CURSO".equalsIgnoreCase(reservation.getStatus())) {
            throw new IllegalArgumentException("Solo reservas en curso pueden tener salida anticipada.");
        }

        if (actualCheckOutDate == null) {
            actualCheckOutDate = LocalDate.now();
        }
        if (!actualCheckOutDate.isBefore(reservation.getCheckOutDate())) {
            // No es salida anticipada
            reservation.setActualCheckOutDate(actualCheckOutDate);
            reservation.setEarlyDepartureNotified(notified24h);
            reservation.setPenaltyAmount(BigDecimal.ZERO);
            // delegar a check-out normal
            processCheckOut(reservationId);
            return BigDecimal.ZERO;
        }

        BigDecimal penalty = calculateEarlyDeparturePenalty(reservation, actualCheckOutDate, notified24h);

        // Postear penalidad ANTES de marcar COMPLETADA (ChargeService bloquea COMPLETADA)
        postPenaltyCharge(reservation, penalty, "Early Departure Fee");

        reservation.setActualCheckOutDate(actualCheckOutDate);
        reservation.setEarlyDepartureNotified(notified24h);
        reservation.setPenaltyAmount(penalty);
        reservation.setStatus("COMPLETADA");
        reservationRepository.save(reservation);

        Room room = reservation.getRoom();
        room.setStatus(Room.RoomStatus.LIMPIEZA);
        roomRepository.save(room);

        return penalty;
    }

    public BigDecimal calculateEarlyDeparturePenalty(Reservation reservation, LocalDate actualCheckOutDate, boolean notified24h) {
        if (reservation == null) {
            throw new IllegalArgumentException("La reserva es obligatoria.");
        }
        if (actualCheckOutDate == null || !actualCheckOutDate.isBefore(reservation.getCheckOutDate())) {
            return BigDecimal.ZERO;
        }

        String rateType = reservation.getRateType() == null ? "FLEXIBLE" : reservation.getRateType().toUpperCase();
        BigDecimal pricePerNight = (reservation.getRoom() != null && reservation.getRoom().getPricePerNight() != null)
                ? reservation.getRoom().getPricePerNight() : BigDecimal.ZERO;

        // Aviso con 24h en tarifa flexible: sin penalidad
        if (notified24h && "FLEXIBLE".equals(rateType)) {
            return BigDecimal.ZERO;
        }

        // Regla base: 1 noche completa + IVA
        return pricePerNight.multiply(ONE_PLUS_IVA);
    }

    // ===================== HELPERS =====================

    private void postPenaltyCharge(Reservation reservation, BigDecimal penalty, String description) {
        if (penalty == null || penalty.compareTo(BigDecimal.ZERO) <= 0) {
            return;
        }
        Folio folio = folioService.getOrCreateFolio(reservation.getId());
        // TODO Fase 14: Refinar contablemente - separar base e IVA del cargo de penalidad
        Charge charge = new Charge();
        charge.setDescription(description);
        charge.setAmount(penalty);
        charge.setTaxAmount(BigDecimal.ZERO);
        charge.setOutlet("ROOM");
        charge.setEmployeeName("Sistema");
        chargeService.addCharge(folio.getId(), charge);
    }
}