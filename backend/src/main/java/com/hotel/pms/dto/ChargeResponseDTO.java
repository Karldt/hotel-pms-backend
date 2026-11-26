package com.hotel.pms.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de salida para Cargo (Charge).
 */
public class ChargeResponseDTO {

    private Long id;
    private String description;
    private BigDecimal amount;
    private BigDecimal taxAmount;
    private String outlet;
    private String employeeName;
    private LocalDateTime chargeDate;
    private Long assignedGuestId;

    // Constructor vacío
    public ChargeResponseDTO() {
    }

    // Constructor completo
    public ChargeResponseDTO(Long id, String description, BigDecimal amount, BigDecimal taxAmount,
                             String outlet, String employeeName, LocalDateTime chargeDate) {
        this(id, description, amount, taxAmount, outlet, employeeName, chargeDate, null);
    }

    public ChargeResponseDTO(Long id, String description, BigDecimal amount, BigDecimal taxAmount,
                             String outlet, String employeeName, LocalDateTime chargeDate, Long assignedGuestId) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.taxAmount = taxAmount;
        this.outlet = outlet;
        this.employeeName = employeeName;
        this.chargeDate = chargeDate;
        this.assignedGuestId = assignedGuestId;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public LocalDateTime getChargeDate() { return chargeDate; }
    public void setChargeDate(LocalDateTime chargeDate) { this.chargeDate = chargeDate; }

    public Long getAssignedGuestId() { return assignedGuestId; }
    public void setAssignedGuestId(Long assignedGuestId) { this.assignedGuestId = assignedGuestId; }
}
