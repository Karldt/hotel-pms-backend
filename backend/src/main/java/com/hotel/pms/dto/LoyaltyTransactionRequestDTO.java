package com.hotel.pms.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class LoyaltyTransactionRequestDTO {

    @NotNull(message = "El id del huésped es obligatorio")
    private Long guestId;

    @NotNull(message = "Los puntos son obligatorios")
    @Min(value = 1, message = "Los puntos deben ser mayores a cero")
    private Integer points;

    private String description;

    public LoyaltyTransactionRequestDTO() {
    }

    public Long getGuestId() { return guestId; }
    public void setGuestId(Long guestId) { this.guestId = guestId; }

    public Integer getPoints() { return points; }
    public void setPoints(Integer points) { this.points = points; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}