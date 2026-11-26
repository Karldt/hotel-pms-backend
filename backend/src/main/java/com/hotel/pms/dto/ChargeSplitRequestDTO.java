package com.hotel.pms.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.List;

/**
 * DTO de entrada para dividir un cargo (split bill).
 */
public class ChargeSplitRequestDTO {

    @NotNull(message = "Las partes del split son obligatorias")
    private List<Part> parts;

    public ChargeSplitRequestDTO() {
    }

    public ChargeSplitRequestDTO(List<Part> parts) {
        this.parts = parts;
    }

    public List<Part> getParts() { return parts; }
    public void setParts(List<Part> parts) { this.parts = parts; }

    public static class Part {
        private Long guestId;
        @NotNull(message = "El monto es obligatorio")
        private BigDecimal amount;
        @NotNull(message = "El impuesto es obligatorio")
        private BigDecimal taxAmount;

        public Part() {
        }

        public Part(Long guestId, BigDecimal amount, BigDecimal taxAmount) {
            this.guestId = guestId;
            this.amount = amount;
            this.taxAmount = taxAmount;
        }

        public Long getGuestId() { return guestId; }
        public void setGuestId(Long guestId) { this.guestId = guestId; }

        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }

        public BigDecimal getTaxAmount() { return taxAmount; }
        public void setTaxAmount(BigDecimal taxAmount) { this.taxAmount = taxAmount; }
    }
}