package com.hotel.pms.controller;

import com.hotel.pms.service.AccountingMetricsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Controlador REST para métricas contables.
 */
@RestController
@RequestMapping("/api/metrics")
public class AccountingMetricsController {

    private final AccountingMetricsService accountingMetricsService;

    public AccountingMetricsController(AccountingMetricsService accountingMetricsService) {
        this.accountingMetricsService = accountingMetricsService;
    }

    /**
     * Dashboard de métricas gerenciales.
     * GET /api/metrics/dashboard
     */
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard() {
        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("actualRevenue", accountingMetricsService.calculateActualRevenue());
        dashboard.put("projectedRevenue", accountingMetricsService.calculateProjectedRevenue());
        dashboard.put("pendingReceivables", accountingMetricsService.calculatePendingReceivables());
        dashboard.put("occupancyPercentage", accountingMetricsService.calculateOccupancyPercentage());
        return ResponseEntity.ok(dashboard);
    }
}
