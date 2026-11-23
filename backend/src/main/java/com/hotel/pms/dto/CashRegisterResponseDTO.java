package com.hotel.pms.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de salida para Caja (CashRegister).
 */
public class CashRegisterResponseDTO {

    private Long id;
    private String userName;
    private BigDecimal initialFund;
    private LocalDateTime openingDate;
    private LocalDateTime closingDate;
    private BigDecimal theoreticalBalance;
    private BigDecimal physicalBalance;
    private BigDecimal difference;
    private String status;

    // Constructor vacío
    public CashRegisterResponseDTO() {
    }

    // Constructor completo
    public CashRegisterResponseDTO(Long id, String userName, BigDecimal initialFund,
                                  LocalDateTime openingDate, LocalDateTime closingDate,
                                  BigDecimal theoreticalBalance, BigDecimal physicalBalance,
                                  BigDecimal difference, String status) {
        this.id = id;
        this.userName = userName;
        this.initialFund = initialFund;
        this.openingDate = openingDate;
        this.closingDate = closingDate;
        this.theoreticalBalance = theoreticalBalance;
        this.physicalBalance = physicalBalance;
        this.difference = difference;
        this.status = status;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public BigDecimal getInitialFund() { return initialFund; }
    public void setInitialFund(BigDecimal initialFund) { this.initialFund = initialFund; }

    public LocalDateTime getOpeningDate() { return openingDate; }
    public void setOpeningDate(LocalDateTime openingDate) { this.openingDate = openingDate; }

    public LocalDateTime getClosingDate() { return closingDate; }
    public void setClosingDate(LocalDateTime closingDate) { this.closingDate = closingDate; }

    public BigDecimal getTheoreticalBalance() { return theoreticalBalance; }
    public void setTheoreticalBalance(BigDecimal theoreticalBalance) { this.theoreticalBalance = theoreticalBalance; }

    public BigDecimal getPhysicalBalance() { return physicalBalance; }
    public void setPhysicalBalance(BigDecimal physicalBalance) { this.physicalBalance = physicalBalance; }

    public BigDecimal getDifference() { return difference; }
    public void setDifference(BigDecimal difference) { this.difference = difference; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
