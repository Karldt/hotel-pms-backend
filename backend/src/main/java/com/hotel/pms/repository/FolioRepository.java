package com.hotel.pms.repository;

import com.hotel.pms.model.Folio;
import com.hotel.pms.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FolioRepository extends JpaRepository<Folio, Long> {
    Optional<Folio> findByReservation(Reservation reservation);
    Optional<Folio> findByReservationId(Long reservationId);
}
