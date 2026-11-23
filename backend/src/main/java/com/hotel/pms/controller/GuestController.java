package com.hotel.pms.controller;

import com.hotel.pms.dto.GuestRequestDTO;
import com.hotel.pms.dto.GuestResponseDTO;
import com.hotel.pms.model.Guest;
import com.hotel.pms.service.GuestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador REST para gestión de huéspedes.
 * Expone endpoints para CRUD de huéspedes.
 */
@RestController
@RequestMapping("/api/guests")
public class GuestController {

    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    /**
     * Obtener todos los huéspedes.
     * GET /api/guests
     */
    @GetMapping
    public ResponseEntity<List<GuestResponseDTO>> getAllGuests() {
        List<GuestResponseDTO> guests = guestService.getAllGuests().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(guests);
    }

    /**
     * Crear un nuevo huésped.
     * POST /api/guests
     */
    @PostMapping
    public ResponseEntity<GuestResponseDTO> createGuest(@Valid @RequestBody GuestRequestDTO request) {
        Guest guest = toEntity(request);
        Guest saved = guestService.saveGuest(guest);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    // ═══════════════════════════════════════
    // Métodos privados de conversión (DTO ↔ Entity)
    // ═══════════════════════════════════════

    private GuestResponseDTO toResponseDTO(Guest guest) {
        return new GuestResponseDTO(
                guest.getId(),
                guest.getDocumentType(),
                guest.getDocumentNumber(),
                guest.getFullName(),
                guest.getNationality(),
                guest.getEmail(),
                guest.getPhone(),
                guest.getBirthDate(),
                guest.getIsMinor(),
                guest.getAdultCompanionName(),
                guest.getAdultCompanionDocument(),
                guest.getAuthorizationType(),
                guest.getAuthorizationDocumentUrl(),
                guest.getCreatedAt(),
                guest.getUpdatedAt()
        );
    }

    private Guest toEntity(GuestRequestDTO dto) {
        Guest guest = new Guest();
        guest.setDocumentType(dto.getDocumentType());
        guest.setDocumentNumber(dto.getDocumentNumber());
        guest.setFullName(dto.getFullName());
        guest.setNationality(dto.getNationality());
        guest.setEmail(dto.getEmail());
        guest.setPhone(dto.getPhone());
        guest.setBirthDate(dto.getBirthDate());
        guest.setIsMinor(dto.getIsMinor());
        guest.setAdultCompanionName(dto.getAdultCompanionName());
        guest.setAdultCompanionDocument(dto.getAdultCompanionDocument());
        guest.setAuthorizationType(dto.getAuthorizationType());
        guest.setAuthorizationDocumentUrl(dto.getAuthorizationDocumentUrl());
        return guest;
    }
}
