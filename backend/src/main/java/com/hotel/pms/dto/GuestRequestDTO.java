package com.hotel.pms.dto;

import com.hotel.pms.model.Guest;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

/**
 * DTO de entrada para crear/actualizar Huésped.
 * Incluye validaciones para garantizar datos correctos desde el cliente.
 */
public class GuestRequestDTO {

    @NotNull(message = "El tipo de documento es obligatorio")
    private Guest.DocumentType documentType;

    @NotBlank(message = "El número de documento es obligatorio")
    private String documentNumber;

    @NotBlank(message = "El nombre completo es obligatorio")
    private String fullName;

    @NotBlank(message = "La nacionalidad es obligatoria")
    private String nationality;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato válido")
    private String email;

    private String phone;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    private LocalDate birthDate;

    private Boolean isMinor;

    private String adultCompanionName;

    private String adultCompanionDocument;

    private Guest.AuthorizationType authorizationType;

    private String authorizationDocumentUrl;

    // Constructor vacío
    public GuestRequestDTO() {
    }

    // Getters y Setters para todos los campos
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
}
