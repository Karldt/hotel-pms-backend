package com.hotel.pms.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de salida para Factura (Invoice).
 */
public class InvoiceResponseDTO {

    private Long id;
    private Long folioId;
    private String invoiceNumber;
    private String cuf;
    private String cufe;
    private BigDecimal subtotal;
    private BigDecimal ivaAmount;
    private BigDecimal icaAmount;
    private BigDecimal touristTaxAmount;
    private BigDecimal totalAmount;
    private LocalDateTime issueDate;
    private String status;

    // Constructor vacío
    public InvoiceResponseDTO() {
    }

    // Constructor completo
    public InvoiceResponseDTO(Long id, Long folioId, String invoiceNumber, String cuf, String cufe,
                             BigDecimal subtotal, BigDecimal ivaAmount, BigDecimal icaAmount,
                             BigDecimal touristTaxAmount, BigDecimal totalAmount,
                             LocalDateTime issueDate, String status) {
        this.id = id;
        this.folioId = folioId;
        this.invoiceNumber = invoiceNumber;
        this.cuf = cuf;
        this.cufe = cufe;
        this.subtotal = subtotal;
        this.ivaAmount = ivaAmount;
        this.icaAmount = icaAmount;
        this.touristTaxAmount = touristTaxAmount;
        this.totalAmount = totalAmount;
        this.issueDate = issueDate;
        this.status = status;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getFolioId() { return folioId; }
    public void setFolioId(Long folioId) { this.folioId = folioId; }

    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public String getCuf() { return cuf; }
    public void setCuf(String cuf) { this.cuf = cuf; }

    public String getCufe() { return cufe; }
    public void setCufe(String cufe) { this.cufe = cufe; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

    public BigDecimal getIvaAmount() { return ivaAmount; }
    public void setIvaAmount(BigDecimal ivaAmount) { this.ivaAmount = ivaAmount; }

    public BigDecimal getIcaAmount() { return icaAmount; }
    public void setIcaAmount(BigDecimal icaAmount) { this.icaAmount = icaAmount; }

    public BigDecimal getTouristTaxAmount() { return touristTaxAmount; }
    public void setTouristTaxAmount(BigDecimal touristTaxAmount) { this.touristTaxAmount = touristTaxAmount; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public LocalDateTime getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDateTime issueDate) { this.issueDate = issueDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
