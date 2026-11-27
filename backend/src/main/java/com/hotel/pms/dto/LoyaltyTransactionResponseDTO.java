package com.hotel.pms.dto;

import java.time.LocalDateTime;

public class LoyaltyTransactionResponseDTO {

    private Long id;
    private Long loyaltyAccountId;
    private String type;
    private Integer points;
    private String referenceType;
    private Long referenceId;
    private String description;
    private LocalDateTime createdAt;

    public LoyaltyTransactionResponseDTO() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getLoyaltyAccountId() { return loyaltyAccountId; }
    public void setLoyaltyAccountId(Long loyaltyAccountId) { this.loyaltyAccountId = loyaltyAccountId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Integer getPoints() { return points; }
    public void setPoints(Integer points) { this.points = points; }

    public String getReferenceType() { return referenceType; }
    public void setReferenceType(String referenceType) { this.referenceType = referenceType; }

    public Long getReferenceId() { return referenceId; }
    public void setReferenceId(Long referenceId) { this.referenceId = referenceId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}