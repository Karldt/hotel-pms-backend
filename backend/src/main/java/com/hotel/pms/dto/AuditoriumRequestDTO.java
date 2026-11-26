package com.hotel.pms.dto;

import com.hotel.pms.model.Auditorium;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class AuditoriumRequestDTO {

    @NotNull(message = "El nombre del auditorio es obligatorio")
    @NotBlank(message = "El nombre del auditorio es obligatorio")
    @Size(max = 100, message = "El nombre del auditorio no puede exceder 100 caracteres")
    private String name;

    @NotNull(message = "La capacidad es obligatoria")
    @Min(value = 1, message = "La capacidad mínima es 1 persona")
    private Integer capacity;

    @NotNull(message = "El precio por hora es obligatorio")
    @Positive(message = "El precio por hora debe ser positivo")
    private BigDecimal pricePerHour;

    private Auditorium.AuditoriumStatus status;

    private String description;

    public AuditoriumRequestDTO() {
    }

    public AuditoriumRequestDTO(String name, Integer capacity, BigDecimal pricePerHour,
                                Auditorium.AuditoriumStatus status, String description) {
        this.name = name;
        this.capacity = capacity;
        this.pricePerHour = pricePerHour;
        this.status = status;
        this.description = description;
    }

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
}