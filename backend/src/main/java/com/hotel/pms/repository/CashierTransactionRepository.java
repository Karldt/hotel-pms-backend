package com.hotel.pms.repository;

import com.hotel.pms.model.CashierTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CashierTransactionRepository extends JpaRepository<CashierTransaction, Long> {
}
