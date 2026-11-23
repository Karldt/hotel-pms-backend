package com.hotel.pms.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

/**
 * DTO de entrada para abrir una caja.
 */
public class CashRegisterRequestDTO {

    @NotNull(message = "El usuario (cajero) es obligatorio")
    private String userName;

    @NotNull(message = "El fondo inicial es obligatorio")
    @Positive(message = "El fondo inicial debe ser mayor a cero")
    private BigDecimal initialFund;

    // Constructor vacío
    public CashRegisterRequestDTO() {
    }

    // Constructor completo
    public CashRegisterRequestDTO(String userName, BigDecimal initialFund) {
        this.userName = userName;
        this.initialFund = initialFund;
    }

    // Getters y Setters
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public BigDecimal getInitialFund() { return initialFund; }
    public void setInitialFund(BigDecimal initialFund) { this.initialFund = initialFund; }
}
