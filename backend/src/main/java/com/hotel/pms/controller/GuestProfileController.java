package com.hotel.pms.controller;

import com.hotel.pms.dto.GuestProfileRequestDTO;
import com.hotel.pms.dto.GuestProfileResponseDTO;
import com.hotel.pms.model.GuestProfile;
import com.hotel.pms.service.GuestProfileService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/guest-profiles")
public class GuestProfileController {

    private final GuestProfileService service;

    public GuestProfileController(GuestProfileService service) {
        this.service = service;
    }

    @GetMapping("/guest/{guestId}")
    public ResponseEntity<GuestProfileResponseDTO> getByGuestId(@PathVariable Long guestId) {
        GuestProfile profile = service.getByGuestId(guestId);
        return ResponseEntity.ok(toResponseDTO(profile));
    }

    @PostMapping("/guest/{guestId}")
    public ResponseEntity<GuestProfileResponseDTO> create(@PathVariable Long guestId) {
        GuestProfile profile = service.getOrCreateProfile(guestId);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(profile));
    }

    @PutMapping("/guest/{guestId}")
    public ResponseEntity<GuestProfileResponseDTO> update(@PathVariable Long guestId,
                                                          @Valid @RequestBody GuestProfileRequestDTO request) {
        GuestProfile updated = toEntity(request, guestId);
        GuestProfile saved = service.updateProfile(guestId, updated);
        return ResponseEntity.ok(toResponseDTO(saved));
    }

    @PatchMapping("/guest/{guestId}/notes")
    public ResponseEntity<GuestProfileResponseDTO> addNote(@PathVariable Long guestId,
                                                           @RequestBody String note) {
        GuestProfile saved = service.addInternalNote(guestId, note);
        return ResponseEntity.ok(toResponseDTO(saved));
    }

    private GuestProfileResponseDTO toResponseDTO(GuestProfile p) {
        GuestProfileResponseDTO dto = new GuestProfileResponseDTO();
        dto.setId(p.getId());
        dto.setGuestId(p.getGuest() != null ? p.getGuest().getId() : null);
        dto.setGuestName(p.getGuest() != null ? p.getGuest().getFullName() : null);
        dto.setCorporateAccountId(p.getCorporateAccount() != null ? p.getCorporateAccount().getId() : null);
        dto.setSegment(p.getSegment());
        dto.setPreferredRoomType(p.getPreferredRoomType());
        dto.setPreferredFloor(p.getPreferredFloor());
        dto.setDietaryRestrictions(p.getDietaryRestrictions());
        dto.setLanguage(p.getLanguage());
        dto.setInternalNotes(p.getInternalNotes());
        dto.setFirstStayDate(p.getFirstStayDate());
        dto.setLastStayDate(p.getLastStayDate());
        dto.setTotalStays(p.getTotalStays());
        dto.setTotalSpent(p.getTotalSpent());
        dto.setCreatedAt(p.getCreatedAt());
        dto.setUpdatedAt(p.getUpdatedAt());
        return dto;
    }

    private GuestProfile toEntity(GuestProfileRequestDTO dto, Long guestId) {
        GuestProfile p = new GuestProfile();
        if (dto.getCorporateAccountId() != null) {
            com.hotel.pms.model.CorporateAccount ca = new com.hotel.pms.model.CorporateAccount();
            ca.setId(dto.getCorporateAccountId());
            p.setCorporateAccount(ca);
        }
        p.setSegment(dto.getSegment());
        p.setPreferredRoomType(dto.getPreferredRoomType());
        p.setPreferredFloor(dto.getPreferredFloor());
        p.setDietaryRestrictions(dto.getDietaryRestrictions());
        p.setLanguage(dto.getLanguage());
        p.setInternalNotes(dto.getInternalNotes());
        p.setFirstStayDate(dto.getFirstStayDate());
        p.setLastStayDate(dto.getLastStayDate());
        p.setTotalStays(dto.getTotalStays());
        p.setTotalSpent(dto.getTotalSpent());
        return p;
    }
}