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
    private String cardLast4Digits;
    private String cardType;
    private String bankName;
    private String referenceNumber;
    private String checkNumber;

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

    public PaymentResponseDTO(Long id, Long folioId, BigDecimal amount, PaymentMethod paymentMethod,
                               LocalDateTime paymentDate, String cardLast4Digits, String cardType,
                               String bankName, String referenceNumber, String checkNumber) {
        this.id = id;
        this.folioId = folioId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.cardLast4Digits = cardLast4Digits;
        this.cardType = cardType;
        this.bankName = bankName;
        this.referenceNumber = referenceNumber;
        this.checkNumber = checkNumber;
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

    public String getCardLast4Digits() { return cardLast4Digits; }
    public void setCardLast4Digits(String cardLast4Digits) { this.cardLast4Digits = cardLast4Digits; }

    public String getCardType() { return cardType; }
    public void setCardType(String cardType) { this.cardType = cardType; }

    public String getBankName() { return bankName; }
    public void setBankName(String bankName) { this.bankName = bankName; }

    public String getReferenceNumber() { return referenceNumber; }
    public void setReferenceNumber(String referenceNumber) { this.referenceNumber = referenceNumber; }

    public String getCheckNumber() { return checkNumber; }
    public void setCheckNumber(String checkNumber) { this.checkNumber = checkNumber; }
}
