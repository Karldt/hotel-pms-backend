package com.hotel.pms.controller;

import com.hotel.pms.dto.LoyaltyAccountResponseDTO;
import com.hotel.pms.dto.LoyaltyTransactionRequestDTO;
import com.hotel.pms.model.LoyaltyAccount;
import com.hotel.pms.service.LoyaltyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loyalty")
public class LoyaltyController {

    private final LoyaltyService service;

    public LoyaltyController(LoyaltyService service) {
        this.service = service;
    }

    @GetMapping("/{guestId}")
    public ResponseEntity<LoyaltyAccountResponseDTO> getAccount(@PathVariable Long guestId) {
        return ResponseEntity.ok(toResponseDTO(service.getAccount(guestId)));
    }

    @PostMapping("/earn")
    public ResponseEntity<LoyaltyAccountResponseDTO> earn(@Valid @RequestBody LoyaltyTransactionRequestDTO request) {
        LoyaltyAccount updated = service.earnPoints(request.getGuestId(), request.getPoints(), "MANUAL", null,
                request.getDescription() != null ? request.getDescription() : "Acumulación manual");
        return ResponseEntity.ok(toResponseDTO(updated));
    }

    @PostMapping("/redeem")
    public ResponseEntity<LoyaltyAccountResponseDTO> redeem(@Valid @RequestBody LoyaltyTransactionRequestDTO request) {
        LoyaltyAccount updated = service.redeemPoints(request.getGuestId(), request.getPoints(),
                request.getDescription() != null ? request.getDescription() : "Canje de puntos");
        return ResponseEntity.ok(toResponseDTO(updated));
    }

    private LoyaltyAccountResponseDTO toResponseDTO(LoyaltyAccount a) {
        LoyaltyAccountResponseDTO dto = new LoyaltyAccountResponseDTO();
        dto.setId(a.getId());
        dto.setGuestId(a.getGuest() != null ? a.getGuest().getId() : null);
        dto.setGuestName(a.getGuest() != null ? a.getGuest().getFullName() : null);
        dto.setTierName(a.getTier() != null ? a.getTier().getName() : null);
        dto.setPointsBalance(a.getPointsBalance());
        dto.setLifetimePoints(a.getLifetimePoints());
        dto.setStatus(a.getStatus());
        return dto;
    }
}