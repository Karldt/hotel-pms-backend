package com.hotel.pms.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "cash_registers")
public class CashRegister {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 150)
    @Column(name = "user_name", nullable = false, length = 150)
    private String userName;

    @NotNull
    @Column(name = "initial_fund", nullable = false, precision = 12, scale = 2)
    private BigDecimal initialFund;

    @NotNull
    @Column(name = "opening_date", nullable = false)
    private LocalDateTime openingDate;

    @Column(name = "closing_date")
    private LocalDateTime closingDate;

    @NotNull
    @Column(name = "theoretical_balance", nullable = false, precision = 12, scale = 2)
    private BigDecimal theoreticalBalance;

    @Column(name = "physical_balance", precision = 12, scale = 2)
    private BigDecimal physicalBalance;

    @Column(precision = 12, scale = 2)
    private BigDecimal difference;

    @NotBlank
    @Size(max = 20)
    @Column(nullable = false, length = 20)
    private String status;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public CashRegister() {
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.initialFund == null) {
            this.initialFund = BigDecimal.ZERO;
        }
        if (this.theoreticalBalance == null) {
            this.theoreticalBalance = this.initialFund;
        }
        if (this.status == null) {
            this.status = "ABIERTA";
        }
        if (this.openingDate == null) {
            this.openingDate = LocalDateTime.now();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public BigDecimal getInitialFund() {
        return initialFund;
    }

    public void setInitialFund(BigDecimal initialFund) {
        this.initialFund = initialFund;
    }

    public LocalDateTime getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDateTime openingDate) {
        this.openingDate = openingDate;
    }

    public LocalDateTime getClosingDate() {
        return closingDate;
    }

    public void setClosingDate(LocalDateTime closingDate) {
        this.closingDate = closingDate;
    }

    public BigDecimal getTheoreticalBalance() {
        return theoreticalBalance;
    }

    public void setTheoreticalBalance(BigDecimal theoreticalBalance) {
        this.theoreticalBalance = theoreticalBalance;
    }

    public BigDecimal getPhysicalBalance() {
        return physicalBalance;
    }

    public void setPhysicalBalance(BigDecimal physicalBalance) {
        this.physicalBalance = physicalBalance;
    }

    public BigDecimal getDifference() {
        return difference;
    }

    public void setDifference(BigDecimal difference) {
        this.difference = difference;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
