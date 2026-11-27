package com.hotel.pms.controller;

import com.hotel.pms.dto.RestaurantTableRequestDTO;
import com.hotel.pms.dto.RestaurantTableResponseDTO;
import com.hotel.pms.model.RestaurantTable;
import com.hotel.pms.service.RestaurantTableService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/restaurant-tables")
public class RestaurantTableController {

    private final RestaurantTableService tableService;

    public RestaurantTableController(RestaurantTableService tableService) {
        this.tableService = tableService;
    }

    @GetMapping
    public ResponseEntity<List<RestaurantTableResponseDTO>> getAll() {
        List<RestaurantTableResponseDTO> list = tableService.getAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantTableResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(toResponseDTO(tableService.getById(id)));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<RestaurantTableResponseDTO>> getByStatus(@PathVariable RestaurantTable.TableStatus status) {
        List<RestaurantTableResponseDTO> list = tableService.getByStatus(status).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @PostMapping
    public ResponseEntity<RestaurantTableResponseDTO> create(@Valid @RequestBody RestaurantTableRequestDTO request) {
        RestaurantTable entity = toEntity(request);
        RestaurantTable saved = tableService.create(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestaurantTableResponseDTO> update(@PathVariable Long id,
                                                             @Valid @RequestBody RestaurantTableRequestDTO request) {
        RestaurantTable entity = toEntity(request);
        RestaurantTable updated = tableService.update(id, entity);
        return ResponseEntity.ok(toResponseDTO(updated));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<RestaurantTableResponseDTO> changeStatus(@PathVariable Long id,
                                                                   @RequestParam RestaurantTable.TableStatus status) {
        RestaurantTable updated = tableService.changeStatus(id, status);
        return ResponseEntity.ok(toResponseDTO(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tableService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private RestaurantTableResponseDTO toResponseDTO(RestaurantTable t) {
        RestaurantTableResponseDTO dto = new RestaurantTableResponseDTO();
        dto.setId(t.getId());
        dto.setTableNumber(t.getTableNumber());
        dto.setCapacity(t.getCapacity());
        dto.setStatus(t.getStatus());
        dto.setLocation(t.getLocation());
        dto.setCreatedAt(t.getCreatedAt());
        dto.setUpdatedAt(t.getUpdatedAt());
        return dto;
    }

    private RestaurantTable toEntity(RestaurantTableRequestDTO dto) {
        RestaurantTable t = new RestaurantTable();
        t.setTableNumber(dto.getTableNumber());
        t.setCapacity(dto.getCapacity());
        t.setStatus(dto.getStatus() != null ? dto.getStatus() : RestaurantTable.TableStatus.LIBRE);
        t.setLocation(dto.getLocation());
        return t;
    }
}