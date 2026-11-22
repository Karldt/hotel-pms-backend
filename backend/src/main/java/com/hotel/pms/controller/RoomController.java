package com.hotel.pms.controller;

import com.hotel.pms.dto.RoomRequestDTO;
import com.hotel.pms.dto.RoomResponseDTO;
import com.hotel.pms.model.Room;
import com.hotel.pms.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador REST para gestión de habitaciones.
 * Expone endpoints para CRUD de habitaciones.
 */
@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    /**
     * Obtener todas las habitaciones.
     * GET /api/rooms
     */
    @GetMapping
    public ResponseEntity<List<RoomResponseDTO>> getAllRooms() {
        List<RoomResponseDTO> rooms = roomService.getAllRooms().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(rooms);
    }

    /**
     * Obtener una habitación por ID.
     * GET /api/rooms/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<RoomResponseDTO> getRoomById(@PathVariable Long id) {
        return roomService.getRoomById(id)
                .map(this::toResponseDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crear una nueva habitación.
     * POST /api/rooms
     */
    @PostMapping
    public ResponseEntity<RoomResponseDTO> createRoom(@Valid @RequestBody RoomRequestDTO request) {
        Room room = toEntity(request);
        Room saved = roomService.createRoom(room);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    /**
     * Actualizar una habitación existente.
     * PUT /api/rooms/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<RoomResponseDTO> updateRoom(
            @PathVariable Long id,
            @Valid @RequestBody RoomRequestDTO request) {
        Room room = toEntity(request);
        Room updated = roomService.updateRoom(id, room);
        return ResponseEntity.ok(toResponseDTO(updated));
    }

    /**
     * Eliminar una habitación.
     * DELETE /api/rooms/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }

    // ═══════════════════════════════════════
    // Métodos privados de conversión (DTO ↔ Entity)
    // ═══════════════════════════════════════

    private RoomResponseDTO toResponseDTO(Room room) {
        return new RoomResponseDTO(
                room.getId(),
                room.getRoomNumber(),
                room.getRoomType(),
                room.getFloor(),
                room.getCapacity(),
                room.getPricePerNight(),
                room.getStatus(),
                room.getDescription()
        );
    }

    private Room toEntity(RoomRequestDTO dto) {
        Room room = new Room();
        room.setRoomNumber(dto.getRoomNumber());
        room.setRoomType(dto.getRoomType());
        room.setFloor(dto.getFloor());
        room.setCapacity(dto.getCapacity());
        room.setPricePerNight(dto.getPricePerNight());
        room.setStatus(dto.getStatus());
        room.setDescription(dto.getDescription());
        return room;
    }
}
