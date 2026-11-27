package com.hotel.pms.service;

import com.hotel.pms.event.FolioClosedEvent;
import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Reservation;
import com.hotel.pms.repository.FolioRepository;
import com.hotel.pms.repository.ReservationRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class FolioService {

    private final FolioRepository folioRepository;
    private final ReservationRepository reservationRepository;
    private final ApplicationEventPublisher eventPublisher;

    public FolioService(FolioRepository folioRepository, ReservationRepository reservationRepository,
                       ApplicationEventPublisher eventPublisher) {
        this.folioRepository = folioRepository;
        this.reservationRepository = reservationRepository;
        this.eventPublisher = eventPublisher;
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

    public Folio closeFolio(Long folioId) {
        Optional<Folio> optionalFolio = folioRepository.findById(folioId);
        if (optionalFolio.isEmpty()) {
            throw new IllegalArgumentException("No se encontró el folio con id: " + folioId);
        }
        Folio folio = optionalFolio.get();
        folio.setStatus("CERRADO");
        Folio saved = folioRepository.save(folio);

        if (saved.getReservation() != null && saved.getReservation().getGuest() != null) {
            eventPublisher.publishEvent(new FolioClosedEvent(saved.getReservation().getGuest().getId(), saved.getTotalAmount()));
        }
        return saved;
    }
}
