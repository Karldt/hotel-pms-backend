package com.hotel.pms.repository;

import com.hotel.pms.model.AuditoriumReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuditoriumReservationRepository extends JpaRepository<AuditoriumReservation, Long> {

    List<AuditoriumReservation> findByAuditoriumId(Long auditoriumId);

    @Query("SELECT COUNT(r) > 0 FROM AuditoriumReservation r " +
           "WHERE r.auditorium.id = :auditoriumId " +
           "AND r.status <> 'CANCELADA' " +
           "AND :start < r.endTime AND :end > r.startTime")
    boolean existsOverlapping(@Param("auditoriumId") Long auditoriumId,
                              @Param("start") LocalDateTime start,
                              @Param("end") LocalDateTime end);
}