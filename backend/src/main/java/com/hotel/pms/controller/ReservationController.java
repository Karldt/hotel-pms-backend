package com.hotel.pms.controller;

import com.hotel.pms.dto.ReservationRequestDTO;
import com.hotel.pms.dto.ReservationResponseDTO;
import com.hotel.pms.model.Guest;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.model.Room;
import com.hotel.pms.service.ReservationService;
import jakarta.validation.Valid;

import java.math.BigDecimal;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controlador REST para gestión de reservas.
 */
@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    /**
     * Crear una nueva reserva.
     * POST /api/reservations
     */
    @PostMapping
    public ResponseEntity<ReservationResponseDTO> createReservation(@Valid @RequestBody ReservationRequestDTO request) {
        Reservation reservation = toEntity(request);
        Reservation saved = reservationService.createReservation(reservation);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    /**
     * Realizar check-in de una reserva.
     * PATCH /api/reservations/{id}/checkin
     */
    @PatchMapping("/{id}/checkin")
    public ResponseEntity<Map<String, String>> checkIn(@PathVariable Long id) {
        reservationService.processCheckIn(id);
        return ResponseEntity.ok(Map.of("message", "Check-in realizado exitosamente."));
    }

    /**
     * Realizar check-out de una reserva.
     * PATCH /api/reservations/{id}/checkout
     */
    @PatchMapping("/{id}/checkout")
    public ResponseEntity<Map<String, String>> checkOut(@PathVariable Long id) {
        reservationService.processCheckOut(id);
        return ResponseEntity.ok(Map.of("message", "Check-out realizado exitosamente."));
    }

    /**
     * Cancelar una reserva.
     * PATCH /api/reservations/{id}/cancel
     */
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Map<String, Object>> cancel(@PathVariable Long id) {
        BigDecimal penalty = reservationService.cancelReservation(id);
        return ResponseEntity.ok(Map.of("message", "Reserva cancelada.", "penalty", penalty));
    }

    /**
     * Marcar reserva como no-show.
     * PATCH /api/reservations/{id}/noshow
     */
    @PatchMapping("/{id}/noshow")
    public ResponseEntity<Map<String, Object>> noShow(@PathVariable Long id) {
        BigDecimal penalty = reservationService.processNoShow(id);
        return ResponseEntity.ok(Map.of("message", "Reserva marcada como no-show.", "penalty", penalty));
    }

    /**
     * Registrar salida anticipada (early departure).
     * PATCH /api/reservations/{id}/early-departure
     */
    @PatchMapping("/{id}/early-departure")
    public ResponseEntity<Map<String, Object>> earlyDeparture(@PathVariable Long id,
            @RequestParam(required = false) @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate actualCheckOutDate,
            @RequestParam(defaultValue = "false") boolean notified24h) {
        BigDecimal penalty = reservationService.processEarlyDeparture(id, actualCheckOutDate, notified24h);
        return ResponseEntity.ok(Map.of("message", "Salida anticipada registrada.", "penalty", penalty));
    }

    // ═══════════════════════════════════════
    // Métodos privados de conversión (DTO ↔ Entity)
    // ═══════════════════════════════════════

    private ReservationResponseDTO toResponseDTO(Reservation reservation) {
        Long roomId = reservation.getRoom() != null ? reservation.getRoom().getId() : null;
        Long guestId = reservation.getGuest() != null ? reservation.getGuest().getId() : null;
        return new ReservationResponseDTO(
                reservation.getId(),
                roomId,
                guestId,
                reservation.getCheckInDate(),
                reservation.getCheckOutDate(),
                reservation.getStatus(),
                reservation.getTotalPrice(),
                reservation.getCreatedAt(),
                reservation.getRateType(),
                reservation.getActualCheckOutDate(),
                reservation.getCancelledAt(),
                reservation.getPenaltyAmount(),
                reservation.isEarlyDepartureNotified()
        );
    }

    private Reservation toEntity(ReservationRequestDTO dto) {
        Reservation reservation = new Reservation();
        Room room = new Room();
        room.setId(dto.getRoomId());
        Guest guest = new Guest();
        guest.setId(dto.getGuestId());
        reservation.setRoom(room);
        reservation.setGuest(guest);
        reservation.setCheckInDate(dto.getCheckInDate());
        reservation.setCheckOutDate(dto.getCheckOutDate());
        reservation.setStatus("CONFIRMADA");
        reservation.setRateType(dto.getRateType() != null && !dto.getRateType().isBlank() ? dto.getRateType() : "FLEXIBLE");
        return reservation;
    }
}
