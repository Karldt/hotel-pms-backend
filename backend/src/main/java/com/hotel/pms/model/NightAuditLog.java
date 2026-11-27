package com.hotel.pms.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "night_audit_log")
public class NightAuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "audit_date", nullable = false, unique = true)
    private LocalDate auditDate;

    @NotNull
    @Column(name = "executed_at", nullable = false)
    private LocalDateTime executedAt;

    @NotBlank
    @Size(max = 20)
    @Column(nullable = false, length = 20)
    private String status;

    @Column(name = "in_house_count", nullable = false)
    private Integer inHouseCount = 0;

    @Column(name = "no_show_count", nullable = false)
    private Integer noShowCount = 0;

    @Column(name = "arrivals_count", nullable = false)
    private Integer arrivalsCount = 0;

    @Column(name = "departures_count", nullable = false)
    private Integer departuresCount = 0;

    @Column(name = "room_charges_posted", nullable = false, precision = 12, scale = 2)
    private BigDecimal roomChargesPosted = BigDecimal.ZERO;

    @Column(name = "no_show_penalties_posted", nullable = false, precision = 12, scale = 2)
    private BigDecimal noShowPenaltiesPosted = BigDecimal.ZERO;

    @Column(name = "rooms_reset", nullable = false)
    private Integer roomsReset = 0;

    @Column(columnDefinition = "TEXT")
    private String summary;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public NightAuditLog() {
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.inHouseCount == null) this.inHouseCount = 0;
        if (this.noShowCount == null) this.noShowCount = 0;
        if (this.arrivalsCount == null) this.arrivalsCount = 0;
        if (this.departuresCount == null) this.departuresCount = 0;
        if (this.roomChargesPosted == null) this.roomChargesPosted = BigDecimal.ZERO;
        if (this.noShowPenaltiesPosted == null) this.noShowPenaltiesPosted = BigDecimal.ZERO;
        if (this.roomsReset == null) this.roomsReset = 0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getAuditDate() { return auditDate; }
    public void setAuditDate(LocalDate auditDate) { this.auditDate = auditDate; }

    public LocalDateTime getExecutedAt() { return executedAt; }
    public void setExecutedAt(LocalDateTime executedAt) { this.executedAt = executedAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getInHouseCount() { return inHouseCount; }
    public void setInHouseCount(Integer inHouseCount) { this.inHouseCount = inHouseCount; }

    public Integer getNoShowCount() { return noShowCount; }
    public void setNoShowCount(Integer noShowCount) { this.noShowCount = noShowCount; }

    public Integer getArrivalsCount() { return arrivalsCount; }
    public void setArrivalsCount(Integer arrivalsCount) { this.arrivalsCount = arrivalsCount; }

    public Integer getDeparturesCount() { return departuresCount; }
    public void setDeparturesCount(Integer departuresCount) { this.departuresCount = departuresCount; }

    public BigDecimal getRoomChargesPosted() { return roomChargesPosted; }
    public void setRoomChargesPosted(BigDecimal roomChargesPosted) { this.roomChargesPosted = roomChargesPosted; }

    public BigDecimal getNoShowPenaltiesPosted() { return noShowPenaltiesPosted; }
    public void setNoShowPenaltiesPosted(BigDecimal noShowPenaltiesPosted) { this.noShowPenaltiesPosted = noShowPenaltiesPosted; }

    public Integer getRoomsReset() { return roomsReset; }
    public void setRoomsReset(Integer roomsReset) { this.roomsReset = roomsReset; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}