package com.hotel.pms.dto;

import com.hotel.pms.model.PaymentMethod;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de salida para Pago.
 */
public class PaymentResponseDTO {

    private Long id;
    private Long folioId;
    private BigDecimal amount;
    private PaymentMethod paymentMethod;
    private LocalDateTime paymentDate;

    // Constructor vacío
    public PaymentResponseDTO() {
    }

    // Constructor completo
    public PaymentResponseDTO(Long id, Long folioId, BigDecimal amount, PaymentMethod paymentMethod,
                              LocalDateTime paymentDate) {
        this.id = id;
        this.folioId = folioId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getFolioId() { return folioId; }
    public void setFolioId(Long folioId) { this.folioId = folioId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }

    public LocalDateTime getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDateTime paymentDate) { this.paymentDate = paymentDate; }
}
