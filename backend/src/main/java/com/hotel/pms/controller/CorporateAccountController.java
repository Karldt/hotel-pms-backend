package com.hotel.pms.controller;

import com.hotel.pms.dto.CorporateAccountRequestDTO;
import com.hotel.pms.dto.CorporateAccountResponseDTO;
import com.hotel.pms.model.CorporateAccount;
import com.hotel.pms.service.CorporateAccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/corporate-accounts")
public class CorporateAccountController {

    private final CorporateAccountService service;

    public CorporateAccountController(CorporateAccountService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CorporateAccountResponseDTO>> getAll() {
        List<CorporateAccountResponseDTO> list = service.getAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CorporateAccountResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(toResponseDTO(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<CorporateAccountResponseDTO> create(@Valid @RequestBody CorporateAccountRequestDTO request) {
        CorporateAccount entity = toEntity(request);
        CorporateAccount saved = service.create(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CorporateAccountResponseDTO> update(@PathVariable Long id,
                                                             @Valid @RequestBody CorporateAccountRequestDTO request) {
        CorporateAccount entity = toEntity(request);
        CorporateAccount updated = service.update(id, entity);
        return ResponseEntity.ok(toResponseDTO(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    private CorporateAccountResponseDTO toResponseDTO(CorporateAccount c) {
        CorporateAccountResponseDTO dto = new CorporateAccountResponseDTO();
        dto.setId(c.getId());
        dto.setCompanyName(c.getCompanyName());
        dto.setTaxId(c.getTaxId());
        dto.setContactName(c.getContactName());
        dto.setContactEmail(c.getContactEmail());
        dto.setContactPhone(c.getContactPhone());
        dto.setBillingAddress(c.getBillingAddress());
        dto.setDiscountRate(c.getDiscountRate());
        dto.setStatus(c.getStatus());
        dto.setCreatedAt(c.getCreatedAt());
        dto.setUpdatedAt(c.getUpdatedAt());
        return dto;
    }

    private CorporateAccount toEntity(CorporateAccountRequestDTO dto) {
        CorporateAccount c = new CorporateAccount();
        c.setCompanyName(dto.getCompanyName());
        c.setTaxId(dto.getTaxId());
        c.setContactName(dto.getContactName());
        c.setContactEmail(dto.getContactEmail());
        c.setContactPhone(dto.getContactPhone());
        c.setBillingAddress(dto.getBillingAddress());
        c.setDiscountRate(dto.getDiscountRate());
        c.setStatus(dto.getStatus() != null ? dto.getStatus() : "ACTIVE");
        return c;
    }
}