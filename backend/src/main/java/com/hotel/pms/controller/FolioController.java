package com.hotel.pms.controller;

import com.hotel.pms.service.FolioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para gestión de folios.
 */
@RestController
@RequestMapping("/api/folios")
public class FolioController {

    private final FolioService folioService;

    public FolioController(FolioService folioService) {
        this.folioService = folioService;
    }

    /**
     * Abrir un folio para una reserva.
     * POST /api/folios/{reservationId}
     */
    @PostMapping("/{reservationId}")
    public ResponseEntity<Void> openFolio(@PathVariable Long reservationId) {
        folioService.openFolio(reservationId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
