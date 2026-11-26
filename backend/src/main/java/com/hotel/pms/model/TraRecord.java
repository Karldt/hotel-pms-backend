package com.hotel.pms.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tra_records")
public class TraRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @ManyToOne
    @JoinColumn(name = "folio_id")
    private Folio folio;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "guest_id", nullable = false)
    private Guest guest;

    @NotBlank
    @Size(max = 30)
    @Column(name = "document_type", nullable = false, length = 30)
    private String documentType;

    @NotBlank
    @Size(max = 30)
    @Column(name = "document_number", nullable = false, length = 30)
    private String documentNumber;

    @NotBlank
    @Size(max = 150)
    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String nationality;

    @NotNull
    @Column(name = "is_foreign", nullable = false)
    private Boolean isForeign = false;

    @Size(max = 100)
    @Column(name = "country_of_origin", length = 100)
    private String countryOfOrigin;

    @Column(name = "entry_date_to_country")
    private LocalDate entryDateToCountry;

    @NotNull
    @Column(name = "check_in_date", nullable = false)
    private LocalDate checkInDate;

    @NotNull
    @Column(name = "check_out_date", nullable = false)
    private LocalDate checkOutDate;

    @NotNull
    @Column(name = "is_minor", nullable = false)
    private Boolean isMinor = false;

    @NotNull
    @Column(name = "travels_with_adult", nullable = false)
    private Boolean travelsWithAdult = false;

    @Size(max = 150)
    @Column(name = "adult_companion_name", length = 150)
    private String adultCompanionName;

    @Size(max = 30)
    @Column(name = "adult_companion_document", length = 30)
    private String adultCompanionDocument;

    @NotBlank
    @Size(max = 20)
    @Column(nullable = false, length = 20)
    private String status = "PENDIENTE";

    @Column(name = "generated_at")
    private LocalDateTime generatedAt;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public TraRecord() {
    }

    @PrePersist
    protected void onCreate() {
        this.generatedAt = LocalDateTime.now();
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.status == null || this.status.isBlank()) {
            this.status = "PENDIENTE";
        }
        if (this.isForeign == null) {
            this.isForeign = false;
        }
        if (this.isMinor == null) {
            this.isMinor = false;
        }
        if (this.travelsWithAdult == null) {
            this.travelsWithAdult = false;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Reservation getReservation() { return reservation; }
    public void setReservation(Reservation reservation) { this.reservation = reservation; }

    public Folio getFolio() { return folio; }
    public void setFolio(Folio folio) { this.folio = folio; }

    public Guest getGuest() { return guest; }
    public void setGuest(Guest guest) { this.guest = guest; }

    public String getDocumentType() { return documentType; }
    public void setDocumentType(String documentType) { this.documentType = documentType; }

    public String getDocumentNumber() { return documentNumber; }
    public void setDocumentNumber(String documentNumber) { this.documentNumber = documentNumber; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getNationality() { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public Boolean getIsForeign() { return isForeign; }
    public void setIsForeign(Boolean isForeign) { this.isForeign = isForeign; }

    public String getCountryOfOrigin() { return countryOfOrigin; }
    public void setCountryOfOrigin(String countryOfOrigin) { this.countryOfOrigin = countryOfOrigin; }

    public LocalDate getEntryDateToCountry() { return entryDateToCountry; }
    public void setEntryDateToCountry(LocalDate entryDateToCountry) { this.entryDateToCountry = entryDateToCountry; }

    public LocalDate getCheckInDate() { return checkInDate; }
    public void setCheckInDate(LocalDate checkInDate) { this.checkInDate = checkInDate; }

    public LocalDate getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(LocalDate checkOutDate) { this.checkOutDate = checkOutDate; }

    public Boolean getIsMinor() { return isMinor; }
    public void setIsMinor(Boolean isMinor) { this.isMinor = isMinor; }

    public Boolean getTravelsWithAdult() { return travelsWithAdult; }
    public void setTravelsWithAdult(Boolean travelsWithAdult) { this.travelsWithAdult = travelsWithAdult; }

    public String getAdultCompanionName() { return adultCompanionName; }
    public void setAdultCompanionName(String adultCompanionName) { this.adultCompanionName = adultCompanionName; }

    public String getAdultCompanionDocument() { return adultCompanionDocument; }
    public void setAdultCompanionDocument(String adultCompanionDocument) { this.adultCompanionDocument = adultCompanionDocument; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getGeneratedAt() { return generatedAt; }
    public void setGeneratedAt(LocalDateTime generatedAt) { this.generatedAt = generatedAt; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}