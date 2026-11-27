package com.hotel.pms.controller;

import com.hotel.pms.dto.AuditoriumReservationRequestDTO;
import com.hotel.pms.dto.AuditoriumReservationResponseDTO;
import com.hotel.pms.service.AuditoriumReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auditorium-reservations")
public class AuditoriumReservationController {

    private final AuditoriumReservationService reservationService;

    public AuditoriumReservationController(AuditoriumReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public ResponseEntity<List<AuditoriumReservationResponseDTO>> getAll() {
        return ResponseEntity.ok(reservationService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuditoriumReservationResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.getById(id));
    }

    @GetMapping("/auditorium/{auditoriumId}")
    public ResponseEntity<List<AuditoriumReservationResponseDTO>> getByAuditorium(@PathVariable Long auditoriumId) {
        return ResponseEntity.ok(reservationService.getByAuditorium(auditoriumId));
    }

    @PostMapping
    public ResponseEntity<AuditoriumReservationResponseDTO> create(@Valid @RequestBody AuditoriumReservationRequestDTO request) {
        AuditoriumReservationResponseDTO created = reservationService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<AuditoriumReservationResponseDTO> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.cancel(id));
    }

    @PatchMapping("/{id}/start")
    public ResponseEntity<AuditoriumReservationResponseDTO> startUse(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.startUse(id));
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<AuditoriumReservationResponseDTO> complete(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.complete(id));
    }
}