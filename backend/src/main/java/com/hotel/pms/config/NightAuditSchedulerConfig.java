package com.hotel.pms.config;

import com.hotel.pms.service.NightAuditService;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@Configuration
@EnableScheduling
public class NightAuditSchedulerConfig {

    private final NightAuditService nightAuditService;

    public NightAuditSchedulerConfig(NightAuditService nightAuditService) {
        this.nightAuditService = nightAuditService;
    }

    @Scheduled(cron = "0 0 2 * * *")
    public void scheduledNightAudit() {
        try {
            nightAuditService.runNightAudit();
        } catch (Exception ignored) {
            // Idempotencia: si ya se ejecuto, no fallar el scheduler
        }
    }
}