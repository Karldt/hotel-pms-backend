package com.hotel.pms.repository;

import com.hotel.pms.model.LoyaltyTier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoyaltyTierRepository extends JpaRepository<LoyaltyTier, Long> {
}