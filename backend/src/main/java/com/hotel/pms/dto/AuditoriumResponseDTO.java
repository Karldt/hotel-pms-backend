package com.hotel.pms.dto;

import com.hotel.pms.model.Auditorium;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AuditoriumResponseDTO {

    private Long id;
    private String name;
    private Integer capacity;
    private BigDecimal pricePerHour;
    private Auditorium.AuditoriumStatus status;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public AuditoriumResponseDTO() {
    }

    public AuditoriumResponseDTO(Long id, String name, Integer capacity, BigDecimal pricePerHour,
                                 Auditorium.AuditoriumStatus status, String description,
                                 LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.pricePerHour = pricePerHour;
        this.status = status;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public BigDecimal getPricePerHour() { return pricePerHour; }
    public void setPricePerHour(BigDecimal pricePerHour) { this.pricePerHour = pricePerHour; }

    public Auditorium.AuditoriumStatus getStatus() { return status; }
    public void setStatus(Auditorium.AuditoriumStatus status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}