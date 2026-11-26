package com.hotel.pms.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

/**
 * DTO de entrada para pago mixto (varios medios de pago en un solo folio).
 */
public class MixedPaymentRequestDTO {

    @NotNull(message = "La lista de pagos es obligatoria")
    @NotEmpty(message = "Debe incluir al menos un pago")
    private List<PaymentRequestDTO> payments;

    public MixedPaymentRequestDTO() {
    }

    public MixedPaymentRequestDTO(List<PaymentRequestDTO> payments) {
        this.payments = payments;
    }

    public List<PaymentRequestDTO> getPayments() { return payments; }
    public void setPayments(List<PaymentRequestDTO> payments) { this.payments = payments; }
}