package com.hotel.pms.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class NightAuditReportDTO {

    private LocalDate auditDate;
    private LocalDateTime executedAt;
    private int inHouseCount;
    private int noShowCount;
    private int arrivalsCount;
    private int departuresCount;
    private BigDecimal roomChargesPosted;
    private BigDecimal noShowPenaltiesPosted;
    private int roomsReset;
    private String summary;

    public NightAuditReportDTO() {
    }

    public LocalDate getAuditDate() { return auditDate; }
    public void setAuditDate(LocalDate auditDate) { this.auditDate = auditDate; }

    public LocalDateTime getExecutedAt() { return executedAt; }
    public void setExecutedAt(LocalDateTime executedAt) { this.executedAt = executedAt; }

    public int getInHouseCount() { return inHouseCount; }
    public void setInHouseCount(int inHouseCount) { this.inHouseCount = inHouseCount; }

    public int getNoShowCount() { return noShowCount; }
    public void setNoShowCount(int noShowCount) { this.noShowCount = noShowCount; }

    public int getArrivalsCount() { return arrivalsCount; }
    public void setArrivalsCount(int arrivalsCount) { this.arrivalsCount = arrivalsCount; }

    public int getDeparturesCount() { return departuresCount; }
    public void setDeparturesCount(int departuresCount) { this.departuresCount = departuresCount; }

    public BigDecimal getRoomChargesPosted() { return roomChargesPosted; }
    public void setRoomChargesPosted(BigDecimal roomChargesPosted) { this.roomChargesPosted = roomChargesPosted; }

    public BigDecimal getNoShowPenaltiesPosted() { return noShowPenaltiesPosted; }
    public void setNoShowPenaltiesPosted(BigDecimal noShowPenaltiesPosted) { this.noShowPenaltiesPosted = noShowPenaltiesPosted; }

    public int getRoomsReset() { return roomsReset; }
    public void setRoomsReset(int roomsReset) { this.roomsReset = roomsReset; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
}