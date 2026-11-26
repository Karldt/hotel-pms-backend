package com.hotel.pms.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * DTO de entrada para crear un Cargo (Charge).
 */
public class ChargeRequestDTO {

    @NotNull(message = "La descripción es obligatoria")
    private String description;

    @NotNull(message = "El monto es obligatorio")
    private BigDecimal amount;

    @NotNull(message = "El impuesto es obligatorio")
    private BigDecimal taxAmount;

    @NotNull(message = "El origen (outlet) es obligatorio")
    private String outlet;

    @NotNull(message = "El empleado es obligatorio")
    private String employeeName;

    private Long assignedGuestId;

    // Constructor vacío
    public ChargeRequestDTO() {
    }

    // Constructor completo
    public ChargeRequestDTO(String description, BigDecimal amount, BigDecimal taxAmount,
                            String outlet, String employeeName) {
        this.description = description;
        this.amount = amount;
        this.taxAmount = taxAmount;
        this.outlet = outlet;
        this.employeeName = employeeName;
    }

    // Getters y Setters
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public BigDecimal getTaxAmount() { return taxAmount; }
    public void setTaxAmount(BigDecimal taxAmount) { this.taxAmount = taxAmount; }

    public String getOutlet() { return outlet; }
    public void setOutlet(String outlet) { this.outlet = outlet; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public Long getAssignedGuestId() { return assignedGuestId; }
    public void setAssignedGuestId(Long assignedGuestId) { this.assignedGuestId = assignedGuestId; }
}
