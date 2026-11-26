package com.hotel.pms.repository;

import com.hotel.pms.model.TraRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TraRecordRepository extends JpaRepository<TraRecord, Long> {
    Optional<TraRecord> findByReservationId(Long reservationId);
    List<TraRecord> findByStatus(String status);
}