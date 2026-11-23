package com.hotel.pms.service;

import com.hotel.pms.model.Guest;
import com.hotel.pms.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuestService {

    private final GuestRepository guestRepository;

    public GuestService(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    public Guest saveGuest(Guest guest) {
        guest.updateMinorStatus();

        if (Boolean.TRUE.equals(guest.getIsMinor())) {
            if (guest.getAdultCompanionName() == null || guest.getAdultCompanionName().isBlank()) {
                throw new IllegalArgumentException(
                        "No se puede registrar al menor sin la autorización correspondiente: falta el nombre del acompañante adulto.");
            }
            if (guest.getAdultCompanionDocument() == null || guest.getAdultCompanionDocument().isBlank()) {
                throw new IllegalArgumentException(
                        "No se puede registrar al menor sin la autorización correspondiente: falta el documento del acompañante adulto.");
            }
            if (guest.getAuthorizationDocumentUrl() == null || guest.getAuthorizationDocumentUrl().isBlank()) {
                throw new IllegalArgumentException(
                        "No se puede registrar al menor sin la autorización correspondiente: falta el documento de autorización notariada.");
            }
        }

        return guestRepository.save(guest);
    }

    public List<Guest> getAllGuests() {
        return guestRepository.findAll();
    }
}
