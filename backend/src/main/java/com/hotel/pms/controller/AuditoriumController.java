package com.hotel.pms.controller;

import com.hotel.pms.dto.AuditoriumRequestDTO;
import com.hotel.pms.dto.AuditoriumResponseDTO;
import com.hotel.pms.service.AuditoriumService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para gestión de auditorios.
 * Expone endpoints para CRUD de auditorios.
 */
@RestController
@RequestMapping("/api/auditoriums")
public class AuditoriumController {

    private final AuditoriumService auditoriumService;

    public AuditoriumController(AuditoriumService auditoriumService) {
        this.auditoriumService = auditoriumService;
    }

    /**
     * Obtener todos los auditorios.
     * GET /api/auditoriums
     */
    @GetMapping
    public ResponseEntity<List<AuditoriumResponseDTO>> getAllAuditoriums() {
        return ResponseEntity.ok(auditoriumService.getAll());
    }

    /**
     * Obtener un auditorio por ID.
     * GET /api/auditoriums/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<AuditoriumResponseDTO> getAuditoriumById(@PathVariable Long id) {
        return ResponseEntity.ok(auditoriumService.getById(id));
    }

    /**
     * Crear un nuevo auditorio.
     * POST /api/auditoriums
     */
    @PostMapping
    public ResponseEntity<AuditoriumResponseDTO> createAuditorium(@Valid @RequestBody AuditoriumRequestDTO request) {
        AuditoriumResponseDTO created = auditoriumService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Actualizar un auditorio existente.
     * PUT /api/auditoriums/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<AuditoriumResponseDTO> updateAuditorium(
            @PathVariable Long id,
            @Valid @RequestBody AuditoriumRequestDTO request) {
        AuditoriumResponseDTO updated = auditoriumService.update(id, request);
        return ResponseEntity.ok(updated);
    }

    /**
     * Eliminar un auditorio.
     * DELETE /api/auditoriums/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuditorium(@PathVariable Long id) {
        auditoriumService.delete(id);
        return ResponseEntity.noContent().build();
    }
}