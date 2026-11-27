package com.hotel.pms.repository;

import com.hotel.pms.model.GuestProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GuestProfileRepository extends JpaRepository<GuestProfile, Long> {
    Optional<GuestProfile> findByGuestId(Long guestId);
    List<GuestProfile> findBySegmentIgnoreCase(String segment);
}