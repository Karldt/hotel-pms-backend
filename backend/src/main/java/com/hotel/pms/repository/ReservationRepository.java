package com.hotel.pms.repository;

import com.hotel.pms.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("SELECT COUNT(r) > 0 FROM Reservation r WHERE r.room.id = :roomId " +
           "AND :checkIn < r.checkOutDate AND :checkOut > r.checkInDate")
    boolean existsOverlapping(@Param("roomId") Long roomId,
                              @Param("checkIn") LocalDate checkIn,
                              @Param("checkOut") LocalDate checkOut);

    List<Reservation> findByStatus(String status);

    List<Reservation> findByStatusAndCheckInDate(String status, LocalDate checkInDate);
}