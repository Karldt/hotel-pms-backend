package com.hotel.pms.controller;

import com.hotel.pms.dto.ReportRequestDTO;
import com.hotel.pms.repository.AuditLogRepository;
import com.hotel.pms.repository.CashRegisterRepository;
import com.hotel.pms.service.PdfService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para generación de reportes.
 */
@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final AuditLogRepository auditLogRepository;
    private final CashRegisterRepository cashRegisterRepository;
    private final PdfService pdfService;

    public ReportController(AuditLogRepository auditLogRepository,
                            CashRegisterRepository cashRegisterRepository,
                            PdfService pdfService) {
        this.auditLogRepository = auditLogRepository;
        this.cashRegisterRepository = cashRegisterRepository;
        this.pdfService = pdfService;
    }

    /**
     * Generar reporte de auditoría (solo ADMIN).
     * POST /api/reports/audit
     */
    @PostMapping("/audit")
    public ResponseEntity<Map<String, String>> generateAuditReport(@Valid @RequestBody ReportRequestDTO request) {
        if (!"ADMIN".equalsIgnoreCase(request.getUserRole())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Acceso denegado: se requiere rol ADMIN.");
        }

        LocalDateTime start = request.getStartDate().atStartOfDay();
        LocalDateTime end = request.getEndDate().atTime(LocalTime.MAX);
        List<com.hotel.pms.model.AuditLog> logs = auditLogRepository.findByTimestampBetween(start, end);
        pdfService.generateAuditReportPdf(logs, start, end);

        return ResponseEntity.ok(Map.of("message", "Reporte de auditoría generado exitosamente."));
    }

    /**
     * Generar reporte de caja (solo ADMIN).
     * POST /api/reports/cashier
     */
    @PostMapping("/cashier")
    public ResponseEntity<Map<String, String>> generateCashierReport(@Valid @RequestBody ReportRequestDTO request) {
        if (!"ADMIN".equalsIgnoreCase(request.getUserRole())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Acceso denegado: se requiere rol ADMIN.");
        }

        LocalDateTime start = request.getStartDate().atStartOfDay();
        LocalDateTime end = request.getEndDate().atTime(LocalTime.MAX);
        List<com.hotel.pms.model.CashRegister> cajas = cashRegisterRepository.findByOpeningDateBetween(start, end);
        pdfService.generateCashierReportPdf(cajas, start, end);

        return ResponseEntity.ok(Map.of("message", "Reporte de caja generado exitosamente."));
    }
}
