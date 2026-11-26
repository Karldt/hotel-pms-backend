package com.hotel.pms.service;

import com.hotel.pms.model.Guest;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.model.TraRecord;
import com.hotel.pms.repository.TraRecordRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TraRecordService {

    private final TraRecordRepository traRecordRepository;

    public TraRecordService(TraRecordRepository traRecordRepository) {
        this.traRecordRepository = traRecordRepository;
    }

    public TraRecord generateTraRecord(Reservation reservation) {
        if (reservation == null || reservation.getGuest() == null) {
            throw new IllegalArgumentException("La reserva y el huésped son obligatorios para generar el TRA.");
        }

        Guest guest = reservation.getGuest();
        String documentType = guest.getDocumentType() != null ? guest.getDocumentType().name() : null;
        boolean isForeign = isForeignGuest(guest);

        TraRecord record = new TraRecord();
        record.setReservation(reservation);
        record.setGuest(guest);
        record.setDocumentType(documentType);
        record.setDocumentNumber(guest.getDocumentNumber());
        record.setFullName(guest.getFullName());
        record.setNationality(guest.getNationality());
        record.setIsForeign(isForeign);
        if (isForeign) {
            record.setCountryOfOrigin(guest.getNationality());
            // entryDateToCountry se deja NULL (no disponible en Guest); completar manualmente si aplica
        }
        record.setCheckInDate(reservation.getCheckInDate());
        record.setCheckOutDate(reservation.getCheckOutDate());
        record.setIsMinor(Boolean.TRUE.equals(guest.getIsMinor()));
        record.setTravelsWithAdult(Boolean.TRUE.equals(guest.getIsMinor()));
        record.setAdultCompanionName(guest.getAdultCompanionName());
        record.setAdultCompanionDocument(guest.getAdultCompanionDocument());
        record.setStatus("PENDIENTE");

        return traRecordRepository.save(record);
    }

    public Optional<TraRecord> getTraRecordByReservation(Long reservationId) {
        return traRecordRepository.findByReservationId(reservationId);
    }

    private boolean isForeignGuest(Guest guest) {
        if (guest.getDocumentType() == null) {
            return guest.getNationality() != null && !guest.getNationality().equalsIgnoreCase("Colombia");
        }
        switch (guest.getDocumentType()) {
            case CEDULA_EXTRANJERIA:
            case PASAPORTE:
            case PEP:
            case PPT:
                return true;
            default:
                return guest.getNationality() != null && !guest.getNationality().equalsIgnoreCase("Colombia");
        }
    }
}