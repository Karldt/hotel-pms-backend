package com.hotel.pms.controller;

import com.hotel.pms.dto.CrmDashboardResponseDTO;
import com.hotel.pms.model.GuestProfile;
import com.hotel.pms.service.CrmReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/crm/reports")
public class CrmReportController {

    private final CrmReportService service;

    public CrmReportController(CrmReportService service) {
        this.service = service;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<CrmDashboardResponseDTO> getDashboard() {
        Map<String, Object> data = service.generateDashboard();

        CrmDashboardResponseDTO dto = new CrmDashboardResponseDTO();
        dto.setTotalGuests((Long) data.get("totalGuests"));
        dto.setVipCount((Long) data.get("vipCount"));

        @SuppressWarnings("unchecked")
        List<GuestProfile> topProfiles = (List<GuestProfile>) data.get("topSpenders");
        List<CrmDashboardResponseDTO.TopSpenderDTO> topSpenders = new ArrayList<>();
        if (topProfiles != null) {
            for (GuestProfile p : topProfiles) {
                String name = p.getGuest() != null ? p.getGuest().getFullName() : "N/A";
                BigDecimal spent = p.getTotalSpent() != null ? p.getTotalSpent() : BigDecimal.ZERO;
                topSpenders.add(new CrmDashboardResponseDTO.TopSpenderDTO(name, spent));
            }
        }
        dto.setTopSpenders(topSpenders);

        @SuppressWarnings("unchecked")
        Map<String, BigDecimal> revenue = (Map<String, BigDecimal>) data.get("revenueBySegment");
        dto.setRevenueBySegment(revenue);

        return ResponseEntity.ok(dto);
    }
}