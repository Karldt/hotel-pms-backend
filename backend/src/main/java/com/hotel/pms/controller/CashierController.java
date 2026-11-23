package com.hotel.pms.controller;

import com.hotel.pms.dto.CashRegisterRequestDTO;
import com.hotel.pms.dto.CashRegisterResponseDTO;
import com.hotel.pms.model.CashRegister;
import com.hotel.pms.service.CashierService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Controlador REST para gestión de caja.
 */
@RestController
@RequestMapping("/api/cashier")
public class CashierController {

    private final CashierService cashierService;

    public CashierController(CashierService cashierService) {
        this.cashierService = cashierService;
    }

    /**
     * Abrir una nueva caja/turno.
     * POST /api/cashier/open
     */
    @PostMapping("/open")
    public ResponseEntity<CashRegisterResponseDTO> openCashRegister(@Valid @RequestBody CashRegisterRequestDTO request) {
        CashRegister saved = cashierService.openCashRegister(request.getUserName(), request.getInitialFund());
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    /**
     * Cerrar una caja/turno.
     * PATCH /api/cashier/{id}/close
     */
    @PatchMapping("/{id}/close")
    public ResponseEntity<CashRegisterResponseDTO> closeCashRegister(@PathVariable Long id,
                                                                    @RequestBody BigDecimal physicalBalance) {
        CashRegister saved = cashierService.closeCashRegister(id, physicalBalance);
        return ResponseEntity.ok(toResponseDTO(saved));
    }

    // ═══════════════════════════════════════
    // Métodos privados de conversión (Entity → DTO)
    // ═══════════════════════════════════════

    private CashRegisterResponseDTO toResponseDTO(CashRegister cashRegister) {
        return new CashRegisterResponseDTO(
                cashRegister.getId(),
                cashRegister.getUserName(),
                cashRegister.getInitialFund(),
                cashRegister.getOpeningDate(),
                cashRegister.getClosingDate(),
                cashRegister.getTheoreticalBalance(),
                cashRegister.getPhysicalBalance(),
                cashRegister.getDifference(),
                cashRegister.getStatus()
        );
    }
}
