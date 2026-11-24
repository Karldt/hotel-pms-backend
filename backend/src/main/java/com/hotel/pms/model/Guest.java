package com.hotel.pms.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "guests")
public class Guest {

    public enum DocumentType {
        CEDULA_CIUDADANIA,
        TARJETA_IDENTIDAD,
        REGISTRO_CIVIL,
        CEDULA_EXTRANJERIA,
        PASAPORTE,
        PEP,
        PPT
    }

    public enum AuthorizationType {
        CON_AMBOS_PADRES,
        CON_UN_PADRE,
        CON_TERCERO
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "document_type", nullable = false)
    private DocumentType documentType;

    @NotBlank
    @Size(max = 30)
    @Pattern(regexp = "^[A-Za-z0-9]+$")
    @Column(name = "document_number", nullable = false, unique = true, length = 30)
    private String documentNumber;

    @NotBlank
    @Size(max = 150)
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]+$")
    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @NotBlank
    @Size(max = 100)
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]+$")
    @Column(nullable = false, length = 100)
    private String nationality;

    @NotBlank
    @Email
    @Size(max = 150)
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "El teléfono debe tener 10 dígitos")
    @Column(length = 20)
    private String phone;

    @NotNull
    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @NotNull
    @Column(name = "is_minor", nullable = false)
    private Boolean isMinor;

    @Size(max = 150)
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]+$")
    @Column(name = "adult_companion_name", length = 150)
    private String adultCompanionName;

    @Size(max = 30)
    @Column(name = "adult_companion_document", length = 30)
    private String adultCompanionDocument;

    @Enumerated(EnumType.STRING)
    @Column(name = "authorization_type")
    private AuthorizationType authorizationType;

    @Size(max = 255)
    @Column(name = "authorization_document_url", length = 255)
    private String authorizationDocumentUrl;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Constructor vacío (obligatorio para JPA)
    public Guest() {
    }

    // Constructor con todos los argumentos excepto id, createdAt, updatedAt
    public Guest(DocumentType documentType, String documentNumber, String fullName,
                 String nationality, String email, String phone, LocalDate birthDate,
                 Boolean isMinor, String adultCompanionName, String adultCompanionDocument,
                 AuthorizationType authorizationType, String authorizationDocumentUrl) {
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
    }

    /**
     * Calcula si el huésped es menor de edad basado en su fecha de nacimiento.
     * Se considera menor si tiene menos de 18 años.
     */
    private boolean calculateIsMinor() {
        if (this.birthDate == null) {
            return false;
        }
        return this.birthDate.plusYears(18).isAfter(LocalDate.now());
    }

    /**
     * Actualiza el campo isMinor automáticamente.
     * Debe llamarse antes de save() en el servicio.
     */
    public void updateMinorStatus() {
        this.isMinor = calculateIsMinor();
    }

    @PrePersist
    protected void onCreate() {
        this.fullName = capitalizeWords(this.fullName);
        this.nationality = capitalizeWords(this.nationality);
        this.adultCompanionName = capitalizeWords(this.adultCompanionName);
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.fullName = capitalizeWords(this.fullName);
        this.nationality = capitalizeWords(this.nationality);
        this.adultCompanionName = capitalizeWords(this.adultCompanionName);
        this.updatedAt = LocalDateTime.now();
    }

    // Getters y Setters para TODOS los campos
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public DocumentType getDocumentType() { return documentType; }
    public void setDocumentType(DocumentType documentType) { this.documentType = documentType; }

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

    public AuthorizationType getAuthorizationType() { return authorizationType; }
    public void setAuthorizationType(AuthorizationType authorizationType) { this.authorizationType = authorizationType; }

    public String getAuthorizationDocumentUrl() { return authorizationDocumentUrl; }
    public void setAuthorizationDocumentUrl(String authorizationDocumentUrl) { this.authorizationDocumentUrl = authorizationDocumentUrl; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    /**
     * Capitaliza la primera letra de cada palabra del texto recibido.
     */
    private static String capitalizeWords(String text) {
        if (text == null || text.isBlank()) {
            return text;
        }
        String[] words = text.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                sb.append(Character.toUpperCase(word.charAt(0)))
                   .append(word.substring(1).toLowerCase())
                   .append(' ');
            }
        }
        return sb.toString().trim();
    }
}