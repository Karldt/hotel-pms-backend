package com.hotel.pms.controller;

import com.hotel.pms.dto.CampaignRequestDTO;
import com.hotel.pms.dto.CampaignResponseDTO;
import com.hotel.pms.model.Campaign;
import com.hotel.pms.service.CampaignService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/campaigns")
public class CampaignController {

    private final CampaignService service;

    public CampaignController(CampaignService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CampaignResponseDTO> create(@Valid @RequestBody CampaignRequestDTO request) {
        Campaign campaign = new Campaign();
        campaign.setName(request.getName());
        campaign.setDescription(request.getDescription());
        campaign.setTargetSegment(request.getTargetSegment());
        campaign.setChannel(request.getChannel());
        campaign.setSubject(request.getSubject());
        campaign.setBodyTemplate(request.getBodyTemplate());
        Campaign saved = service.createCampaign(campaign);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDTO(saved));
    }

    @PostMapping("/{id}/execute")
    public ResponseEntity<CampaignResponseDTO> execute(@PathVariable Long id) {
        Campaign executed = service.executeCampaign(id);
        return ResponseEntity.ok(toResponseDTO(executed));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CampaignResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(toResponseDTO(service.getCampaign(id)));
    }

    private CampaignResponseDTO toResponseDTO(Campaign c) {
        CampaignResponseDTO dto = new CampaignResponseDTO();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setStatus(c.getStatus());
        dto.setSentAt(c.getSentAt());
        return dto;
    }
}