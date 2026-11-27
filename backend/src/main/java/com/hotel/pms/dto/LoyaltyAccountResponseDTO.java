package com.hotel.pms.dto;

public class LoyaltyAccountResponseDTO {

    private Long id;
    private Long guestId;
    private String guestName;
    private String tierName;
    private Integer pointsBalance;
    private Integer lifetimePoints;
    private String status;

    public LoyaltyAccountResponseDTO() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getGuestId() { return guestId; }
    public void setGuestId(Long guestId) { this.guestId = guestId; }

    public String getGuestName() { return guestName; }
    public void setGuestName(String guestName) { this.guestName = guestName; }

    public String getTierName() { return tierName; }
    public void setTierName(String tierName) { this.tierName = tierName; }

    public Integer getPointsBalance() { return pointsBalance; }
    public void setPointsBalance(Integer pointsBalance) { this.pointsBalance = pointsBalance; }

    public Integer getLifetimePoints() { return lifetimePoints; }
    public void setLifetimePoints(Integer lifetimePoints) { this.lifetimePoints = lifetimePoints; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}