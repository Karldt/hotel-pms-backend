package com.hotel.pms.controller;

import com.hotel.pms.dto.NightAuditReportDTO;
import com.hotel.pms.model.NightAuditLog;
import com.hotel.pms.repository.NightAuditLogRepository;
import com.hotel.pms.service.NightAuditService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/night-audit")
public class NightAuditController {

    private final NightAuditService service;
    private final NightAuditLogRepository logRepository;

    public NightAuditController(NightAuditService service, NightAuditLogRepository logRepository) {
        this.service = service;
        this.logRepository = logRepository;
    }

    @PostMapping("/run")
    public ResponseEntity<NightAuditReportDTO> run() {
        NightAuditReportDTO report = service.runNightAudit();
        return ResponseEntity.ok(report);
    }

    @PostMapping("/run/{date}")
    public ResponseEntity<NightAuditReportDTO> runForDate(@PathVariable LocalDate date) {
        NightAuditReportDTO report = service.runNightAudit(date);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/{date}")
    public ResponseEntity<NightAuditLog> getByDate(@PathVariable LocalDate date) {
        return logRepository.findByAuditDate(date)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}