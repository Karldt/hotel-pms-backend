package com.hotel.pms.service;

import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class FolioService {

    private final FolioRepository folioRepository;
    private final ReservationRepository reservationRepository;

    public FolioService(FolioRepository folioRepository, ReservationRepository reservationRepository) {
        this.folioRepository = folioRepository;
        this.reservationRepository = reservationRepository;
    }

    public Folio openFolio(Long reservationId) {
        Optional<Reservation> optionalReservation = reservationRepository.findById(reservationId);
        if (optionalReservation.isEmpty()) {
            throw new IllegalArgumentException("No se encontró la reserva con id: " + reservationId);
        }

        Reservation reservation = optionalReservation.get();

        Folio folio = new Folio();
        folio.setReservation(reservation);
        folio.setTotalAmount(BigDecimal.ZERO);
        folio.setStatus("ABIERTO");

        return folioRepository.save(folio);
    }

    public Folio getOrCreateFolio(Long reservationId) {
        Optional<Folio> existing = folioRepository.findByReservationId(reservationId);
        if (existing.isPresent()) {
            return existing.get();
        }
        return openFolio(reservationId);
    }
}
