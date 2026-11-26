package com.hotel.pms.controller;

import com.hotel.pms.dto.ChargeRequestDTO;
import com.hotel.pms.dto.ChargeResponseDTO;
import com.hotel.pms.dto.ChargeSplitRequestDTO;
import com.hotel.pms.model.Charge;
import com.hotel.pms.service.ChargeService;

import java.util.List;
import java.util.stream.Collectors;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para gestión de cargos.
 */
@RestController
@RequestMapping("/api/charges")
public class ChargeController {

    private final ChargeService chargeService;

    public ChargeController(ChargeService chargeService) {
        this.chargeService = chargeService;
    }

    /**
     * Agregar un cargo a un folio.
     * POST /api/charges/{folioId}
     */
    @PostMapping("/{folioId}")
    public ResponseEntity<ChargeResponseDTO> addCharge(@PathVariable Long folioId,
                                                      @Valid @RequestBody ChargeRequestDTO request) {
        Charge charge = toEntity(request);
        Charge saved = chargeService.addCharge(folioId, charge);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    /**
     * Dividir un cargo en varios (split bill).
     * POST /api/charges/{chargeId}/split
     */
    @PostMapping("/{chargeId}/split")
    public ResponseEntity<List<ChargeResponseDTO>> splitCharge(@PathVariable Long chargeId,
                                                              @Valid @RequestBody ChargeSplitRequestDTO request) {
        List<Charge> created = chargeService.splitCharge(chargeId, request.getParts());
        List<ChargeResponseDTO> response = created.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ═══════════════════════════════════════
    // Métodos privados de conversión (DTO ↔ Entity)
    // ═══════════════════════════════════════

    private ChargeResponseDTO toResponseDTO(Charge charge) {
        return new ChargeResponseDTO(
                charge.getId(),
                charge.getDescription(),
                charge.getAmount(),
                charge.getTaxAmount(),
                charge.getOutlet(),
                charge.getEmployeeName(),
                charge.getChargeDate(),
                charge.getAssignedGuestId()
        );
    }

    private Charge toEntity(ChargeRequestDTO dto) {
        Charge charge = new Charge();
        charge.setDescription(dto.getDescription());
        charge.setAmount(dto.getAmount());
        charge.setTaxAmount(dto.getTaxAmount());
        charge.setOutlet(dto.getOutlet());
        charge.setEmployeeName(dto.getEmployeeName());
        charge.setAssignedGuestId(dto.getAssignedGuestId());
        return charge;
    }
}
