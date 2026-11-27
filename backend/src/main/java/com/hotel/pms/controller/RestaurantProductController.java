package com.hotel.pms.controller;

import com.hotel.pms.dto.RestaurantProductRequestDTO;
import com.hotel.pms.dto.RestaurantProductResponseDTO;
import com.hotel.pms.model.RestaurantProduct;
import com.hotel.pms.service.RestaurantProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/restaurant-products")
public class RestaurantProductController {

    private final RestaurantProductService productService;

    public RestaurantProductController(RestaurantProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<RestaurantProductResponseDTO>> getAll() {
        List<RestaurantProductResponseDTO> list = productService.getAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantProductResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(toResponseDTO(productService.getById(id)));
    }

    @GetMapping("/outlet/{outlet}")
    public ResponseEntity<List<RestaurantProductResponseDTO>> getByOutlet(@PathVariable RestaurantProduct.Outlet outlet) {
        List<RestaurantProductResponseDTO> list = productService.getByOutlet(outlet).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @PostMapping
    public ResponseEntity<RestaurantProductResponseDTO> create(@Valid @RequestBody RestaurantProductRequestDTO request) {
        RestaurantProduct entity = toEntity(request);
        RestaurantProduct saved = productService.create(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RestaurantProductResponseDTO> update(@PathVariable Long id,
                                                              @Valid @RequestBody RestaurantProductRequestDTO request) {
        RestaurantProduct entity = toEntity(request);
        RestaurantProduct updated = productService.update(id, entity);
        return ResponseEntity.ok(toResponseDTO(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private RestaurantProductResponseDTO toResponseDTO(RestaurantProduct p) {
        RestaurantProductResponseDTO dto = new RestaurantProductResponseDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setCategory(p.getCategory());
        dto.setPrice(p.getPrice());
        dto.setTaxRate(p.getTaxRate());
        dto.setOutlet(p.getOutlet());
        dto.setActive(p.getActive());
        dto.setDescription(p.getDescription());
        dto.setCreatedAt(p.getCreatedAt());
        dto.setUpdatedAt(p.getUpdatedAt());
        return dto;
    }

    private RestaurantProduct toEntity(RestaurantProductRequestDTO dto) {
        RestaurantProduct p = new RestaurantProduct();
        p.setName(dto.getName());
        p.setCategory(dto.getCategory());
        p.setPrice(dto.getPrice());
        p.setTaxRate(dto.getTaxRate() != null ? dto.getTaxRate() : new java.math.BigDecimal("19.00"));
        p.setOutlet(dto.getOutlet());
        p.setActive(dto.getActive() != null ? dto.getActive() : true);
        p.setDescription(dto.getDescription());
        return p;
    }
}