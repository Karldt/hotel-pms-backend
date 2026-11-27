package com.hotel.pms.repository;

import com.hotel.pms.model.NightAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface NightAuditLogRepository extends JpaRepository<NightAuditLog, Long> {
    Optional<NightAuditLog> findByAuditDate(LocalDate auditDate);
}