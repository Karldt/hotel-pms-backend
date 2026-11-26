package com.hotel.pms.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO de salida para Reserva.
 */
public class ReservationResponseDTO {

    private Long id;
    private Long roomId;
    private Long guestId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String status;
    private BigDecimal totalPrice;
    private LocalDateTime createdAt;
    private String rateType;
    private LocalDate actualCheckOutDate;
    private LocalDateTime cancelledAt;
    private BigDecimal penaltyAmount;
    private boolean earlyDepartureNotified;

    // Constructor vacío
    public ReservationResponseDTO() {
    }

    // Constructor completo
    public ReservationResponseDTO(Long id, Long roomId, Long guestId, LocalDate checkInDate,
                                 LocalDate checkOutDate, String status, BigDecimal totalPrice,
                                 LocalDateTime createdAt) {
        this(id, roomId, guestId, checkInDate, checkOutDate, status, totalPrice, createdAt,
             null, null, null, null, false);
    }

    public ReservationResponseDTO(Long id, Long roomId, Long guestId, LocalDate checkInDate,
                                 LocalDate checkOutDate, String status, BigDecimal totalPrice,
                                 LocalDateTime createdAt, String rateType, LocalDate actualCheckOutDate,
                                 LocalDateTime cancelledAt, BigDecimal penaltyAmount,
                                 boolean earlyDepartureNotified) {
        this.id = id;
        this.roomId = roomId;
        this.guestId = guestId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.status = status;
        this.totalPrice = totalPrice;
        this.createdAt = createdAt;
        this.rateType = rateType;
        this.actualCheckOutDate = actualCheckOutDate;
        this.cancelledAt = cancelledAt;
        this.penaltyAmount = penaltyAmount;
        this.earlyDepartureNotified = earlyDepartureNotified;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }

    public Long getGuestId() { return guestId; }
    public void setGuestId(Long guestId) { this.guestId = guestId; }

    public LocalDate getCheckInDate() { return checkInDate; }
    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }

    public LocalDate getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public String getRateType() { return rateType; }
    public void setRateType(String rateType) { this.rateType = rateType; }

    public LocalDate getActualCheckOutDate() { return actualCheckOutDate; }
    public void setActualCheckOutDate(LocalDate actualCheckOutDate) { this.actualCheckOutDate = actualCheckOutDate; }

    public LocalDateTime getCancelledAt() { return cancelledAt; }
    public void setCancelledAt(LocalDateTime cancelledAt) { this.cancelledAt = cancelledAt; }

    public BigDecimal getPenaltyAmount() { return penaltyAmount; }
    public void setPenaltyAmount(BigDecimal penaltyAmount) { this.penaltyAmount = penaltyAmount; }

    public boolean isEarlyDepartureNotified() { return earlyDepartureNotified; }
    public void setEarlyDepartureNotified(boolean earlyDepartureNotified) { this.earlyDepartureNotified = earlyDepartureNotified; }
}
