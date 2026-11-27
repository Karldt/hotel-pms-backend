package com.hotel.pms.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class GuestProfileRequestDTO {

    private Long corporateAccountId;
    private String segment;
    private String preferredRoomType;
    private Integer preferredFloor;
    private String dietaryRestrictions;
    private String language;
    private String internalNotes;
    private LocalDate firstStayDate;
    private LocalDate lastStayDate;
    private Integer totalStays;
    private BigDecimal totalSpent;

    public GuestProfileRequestDTO() {
    }

    public Long getCorporateAccountId() { return corporateAccountId; }
    public void setCorporateAccountId(Long corporateAccountId) { this.corporateAccountId = corporateAccountId; }

    public String getSegment() { return segment; }
    public void setSegment(String segment) { this.segment = segment; }

    public String getPreferredRoomType() { return preferredRoomType; }
    public void setPreferredRoomType(String preferredRoomType) { this.preferredRoomType = preferredRoomType; }

    public Integer getPreferredFloor() { return preferredFloor; }
    public void setPreferredFloor(Integer preferredFloor) { this.preferredFloor = preferredFloor; }

    public String getDietaryRestrictions() { return dietaryRestrictions; }
    public void setDietaryRestrictions(String dietaryRestrictions) { this.dietaryRestrictions = dietaryRestrictions; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getInternalNotes() { return internalNotes; }
    public void setInternalNotes(String internalNotes) { this.internalNotes = internalNotes; }

    public LocalDate getFirstStayDate() { return firstStayDate; }
    public void setFirstStayDate(LocalDate firstStayDate) { this.firstStayDate = firstStayDate; }

    public LocalDate getLastStayDate() { return lastStayDate; }
    public void setLastStayDate(LocalDate lastStayDate) { this.lastStayDate = lastStayDate; }

    public Integer getTotalStays() { return totalStays; }
    public void setTotalStays(Integer totalStays) { this.totalStays = totalStays; }

    public BigDecimal getTotalSpent() { return totalSpent; }
    public void setTotalSpent(BigDecimal totalSpent) { this.totalSpent = totalSpent; }
}