package com.hotel.pms.repository;

import com.hotel.pms.model.CashRegister;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CashRegisterRepository extends JpaRepository<CashRegister, Long> {

    List<CashRegister> findByOpeningDateBetween(LocalDateTime start, LocalDateTime end);
}
