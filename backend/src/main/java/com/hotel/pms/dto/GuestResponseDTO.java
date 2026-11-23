package com.hotel.pms.dto;

import com.hotel.pms.model.Guest;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO de salida para Huésped.
 * Expone al cliente solo la información necesaria, sin la entidad JPA.
 */
public class GuestResponseDTO {

    private Long id;
    private Guest.DocumentType documentType;
    private String documentNumber;
    private String fullName;
    private String nationality;
    private String email;
    private String phone;
    private LocalDate birthDate;
    private Boolean isMinor;
    private String adultCompanionName;
    private String adultCompanionDocument;
    private Guest.AuthorizationType authorizationType;
    private String authorizationDocumentUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructor vacío
    public GuestResponseDTO() {
    }

    // Constructor completo
    public GuestResponseDTO(Long id, Guest.DocumentType documentType, String documentNumber,
                           String fullName, String nationality, String email, String phone,
                           LocalDate birthDate, Boolean isMinor, String adultCompanionName,
                           String adultCompanionDocument, Guest.AuthorizationType authorizationType,
                           String authorizationDocumentUrl, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.documentType = documentType;
        this.documentNumber = documentNumber;
        this.fullName = fullName;
        this.nationality = nationality;
        this.email = email;
        this.phone = phone;
        this.birthDate = birthDate;
        this.isMinor = isMinor;
        this.adultCompanionName = adultCompanionName;
        this.adultCompanionDocument = adultCompanionDocument;
        this.authorizationType = authorizationType;
        this.authorizationDocumentUrl = authorizationDocumentUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters y Setters para todos los campos
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Guest.DocumentType getDocumentType() { return documentType; }
    public void setDocumentType(Guest.DocumentType documentType) { this.documentType = documentType; }

    public String getDocumentNumber() { return documentNumber; }
    public void setDocumentNumber(String documentNumber) { this.documentNumber = documentNumber; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public Boolean getIsMinor() { return isMinor; }
    public void setIsMinor(Boolean isMinor) { this.isMinor = isMinor; }

    public String getAdultCompanionName() { return adultCompanionName; }
    public void setAdultCompanionName(String adultCompanionName) { this.adultCompanionName = adultCompanionName; }

    public String getAdultCompanionDocument() { return adultCompanionDocument; }
    public void setAdultCompanionDocument(String adultCompanionDocument) { this.adultCompanionDocument = adultCompanionDocument; }

    public Guest.AuthorizationType getAuthorizationType() { return authorizationType; }
    public void setAuthorizationType(Guest.AuthorizationType authorizationType) { this.authorizationType = authorizationType; }

    public String getAuthorizationDocumentUrl() { return authorizationDocumentUrl; }
    public void setAuthorizationDocumentUrl(String authorizationDocumentUrl) { this.authorizationDocumentUrl = authorizationDocumentUrl; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
