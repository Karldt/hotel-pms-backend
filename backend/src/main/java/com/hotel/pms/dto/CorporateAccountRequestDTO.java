package com.hotel.pms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class CorporateAccountRequestDTO {

    @NotBlank(message = "El nombre de la empresa es obligatorio")
    @Size(max = 150)
    private String companyName;

    @NotBlank(message = "El NIT es obligatorio")
    @Size(max = 30)
    private String taxId;

    @Size(max = 150)
    private String contactName;

    @Size(max = 150)
    private String contactEmail;

    @Size(max = 20)
    private String contactPhone;

    @Size(max = 255)
    private String billingAddress;

    private BigDecimal discountRate;

    private String status;

    public CorporateAccountRequestDTO() {
    }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getTaxId() { return taxId; }
    public void setTaxId(String taxId) { this.taxId = taxId; }

    public String getContactName() { return contactName; }
    public void setContactName(String contactName) { this.contactName = contactName; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }

    public String getBillingAddress() { return billingAddress; }
    public void setBillingAddress(String billingAddress) { this.billingAddress = billingAddress; }

    public BigDecimal getDiscountRate() { return discountRate; }
    public void setDiscountRate(BigDecimal discountRate) { this.discountRate = discountRate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}