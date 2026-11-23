package com.hotel.pms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * DTO de entrada para solicitar reportes por rango de fechas.
 */
public class ReportRequestDTO {

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate startDate;

    @NotNull(message = "La fecha de fin es obligatoria")
    private LocalDate endDate;

    @NotBlank(message = "El rol del usuario es obligatorio")
    private String userRole;

    // Constructor vacío
    public ReportRequestDTO() {
    }

    // Constructor completo
    public ReportRequestDTO(LocalDate startDate, LocalDate endDate, String userRole) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.userRole = userRole;
    }

    // Getters y Setters
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public String getUserRole() { return userRole; }
    public void setUserRole(String userRole) { this.userRole = userRole; }
}
