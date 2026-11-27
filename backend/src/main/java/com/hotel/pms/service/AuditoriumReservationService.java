package com.hotel.pms.service;

import com.hotel.pms.dto.AuditoriumReservationRequestDTO;
import com.hotel.pms.dto.AuditoriumReservationResponseDTO;
import com.hotel.pms.model.Auditorium;
import com.hotel.pms.model.AuditoriumReservation;
import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Guest;
import com.hotel.pms.repository.AuditoriumRepository;
import com.hotel.pms.repository.AuditoriumReservationRepository;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuditoriumReservationService {

    private final AuditoriumReservationRepository reservationRepository;
    private final AuditoriumRepository auditoriumRepository;
    private final GuestRepository guestRepository;
    private final FolioRepository folioRepository;

    public AuditoriumReservationService(AuditoriumReservationRepository reservationRepository,
                                       AuditoriumRepository auditoriumRepository,
                                       GuestRepository guestRepository,
                                       FolioRepository folioRepository) {
        this.reservationRepository = reservationRepository;
        this.auditoriumRepository = auditoriumRepository;
        this.guestRepository = guestRepository;
        this.folioRepository = folioRepository;
    }

    public AuditoriumReservationResponseDTO create(AuditoriumReservationRequestDTO dto) {
        if (dto.getStartTime() == null || dto.getEndTime() == null || !dto.getEndTime().isAfter(dto.getStartTime())) {
            throw new IllegalArgumentException("La fecha/hora de fin debe ser posterior a la de inicio.");
        }

        Auditorium auditorium = auditoriumRepository.findById(dto.getAuditoriumId())
                .orElseThrow(() -> new IllegalArgumentException("Auditorio no encontrado con id: " + dto.getAuditoriumId()));

        Guest guest = guestRepository.findById(dto.getGuestId())
                .orElseThrow(() -> new IllegalArgumentException("Huésped no encontrado con id: " + dto.getGuestId()));

        if (reservationRepository.existsOverlapping(auditorium.getId(), dto.getStartTime(), dto.getEndTime())) {
            throw new IllegalArgumentException("El auditorio ya está reservado en el horario seleccionado.");
        }

        Folio folio = null;
        if (dto.getFolioId() != null) {
            folio = folioRepository.findById(dto.getFolioId())
                    .orElseThrow(() -> new IllegalArgumentException("Folio no encontrado con id: " + dto.getFolioId()));
        }

        // Calcular total: (minutos * pricePerHour) / 60, BigDecimal, escala 2, HALF_UP
        long minutes = Duration.between(dto.getStartTime(), dto.getEndTime()).toMinutes();
        BigDecimal totalPrice = auditorium.getPricePerHour()
                .multiply(new BigDecimal(minutes))
                .divide(new BigDecimal(60), 2, RoundingMode.HALF_UP);

        AuditoriumReservation reservation = new AuditoriumReservation();
        reservation.setAuditorium(auditorium);
        reservation.setGuest(guest);
        reservation.setFolio(folio);
        reservation.setStartTime(dto.getStartTime());
        reservation.setEndTime(dto.getEndTime());
        reservation.setEventType(dto.getEventType());
        reservation.setNotes(dto.getNotes());
        reservation.setTotalPrice(totalPrice);
        reservation.setStatus("RESERVADA");

        AuditoriumReservation saved = reservationRepository.save(reservation);
        return toResponseDTO(saved);
    }

    public AuditoriumReservationResponseDTO getById(Long id) {
        AuditoriumReservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva de auditorio no encontrada con id: " + id));
        return toResponseDTO(reservation);
    }

    public List<AuditoriumReservationResponseDTO> getAll() {
        return reservationRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<AuditoriumReservationResponseDTO> getByAuditorium(Long auditoriumId) {
        return reservationRepository.findByAuditoriumId(auditoriumId).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public AuditoriumReservationResponseDTO cancel(Long id) {
        AuditoriumReservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva de auditorio no encontrada con id: " + id));
        if ("CANCELADA".equalsIgnoreCase(reservation.getStatus()) || "COMPLETADA".equalsIgnoreCase(reservation.getStatus())) {
            throw new IllegalArgumentException("La reserva no puede cancelarse en su estado actual: " + reservation.getStatus());
        }
        reservation.setStatus("CANCELADA");
        AuditoriumReservation saved = reservationRepository.save(reservation);
        return toResponseDTO(saved);
    }

    public AuditoriumReservationResponseDTO startUse(Long id) {
        AuditoriumReservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva de auditorio no encontrada con id: " + id));
        if (!"RESERVADA".equalsIgnoreCase(reservation.getStatus())) {
            throw new IllegalArgumentException("Solo reservas en estado RESERVADA pueden pasar a EN_USO.");
        }
        reservation.setStatus("EN_USO");
        AuditoriumReservation saved = reservationRepository.save(reservation);
        return toResponseDTO(saved);
    }

    public AuditoriumReservationResponseDTO complete(Long id) {
        AuditoriumReservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva de auditorio no encontrada con id: " + id));
        if (!"EN_USO".equalsIgnoreCase(reservation.getStatus())) {
            throw new IllegalArgumentException("Solo reservas en estado EN_USO pueden completarse.");
        }
        reservation.setStatus("COMPLETADA");
        AuditoriumReservation saved = reservationRepository.save(reservation);
        return toResponseDTO(saved);
    }

    private AuditoriumReservationResponseDTO toResponseDTO(AuditoriumReservation r) {
        AuditoriumReservationResponseDTO dto = new AuditoriumReservationResponseDTO();
        dto.setId(r.getId());
        dto.setAuditoriumId(r.getAuditorium() != null ? r.getAuditorium().getId() : null);
        dto.setAuditoriumName(r.getAuditorium() != null ? r.getAuditorium().getName() : null);
        dto.setGuestId(r.getGuest() != null ? r.getGuest().getId() : null);
        dto.setGuestName(r.getGuest() != null ? r.getGuest().getFullName() : null);
        dto.setFolioId(r.getFolio() != null ? r.getFolio().getId() : null);
        dto.setStartTime(r.getStartTime());
        dto.setEndTime(r.getEndTime());
        dto.setEventType(r.getEventType());
        dto.setStatus(r.getStatus());
        dto.setNotes(r.getNotes());
        dto.setTotalPrice(r.getTotalPrice());
        dto.setCreatedAt(r.getCreatedAt());
        return dto;
    }
}