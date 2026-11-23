package com.hotel.pms.service;

import com.hotel.pms.model.CashRegister;
import com.hotel.pms.model.CashierTransaction;
import com.hotel.pms.repository.CashRegisterRepository;
import com.hotel.pms.repository.CashierTransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CashierService {

    private final CashRegisterRepository cashRegisterRepository;
    private final CashierTransactionRepository cashierTransactionRepository;

    public CashierService(CashRegisterRepository cashRegisterRepository,
                          CashierTransactionRepository cashierTransactionRepository) {
        this.cashRegisterRepository = cashRegisterRepository;
        this.cashierTransactionRepository = cashierTransactionRepository;
    }

    public CashRegister openCashRegister(String userName, BigDecimal initialFund) {
        CashRegister cashRegister = new CashRegister();
        cashRegister.setUserName(userName);
        cashRegister.setInitialFund(initialFund);
        cashRegister.setOpeningDate(LocalDateTime.now());
        cashRegister.setStatus("ABIERTA");
        return cashRegisterRepository.save(cashRegister);
    }

    public CashRegister closeCashRegister(Long cashRegisterId, BigDecimal physicalBalance) {
        Optional<CashRegister> optionalRegister = cashRegisterRepository.findById(cashRegisterId);
        if (optionalRegister.isEmpty()) {
            throw new IllegalArgumentException("No se encontró la caja con id: " + cashRegisterId);
        }

        CashRegister cashRegister = optionalRegister.get();
        if ("CERRADA".equalsIgnoreCase(cashRegister.getStatus())) {
            throw new IllegalArgumentException("La caja con id " + cashRegisterId + " ya está cerrada.");
        }

        BigDecimal theoretical = cashRegister.getInitialFund() != null
                ? cashRegister.getInitialFund() : BigDecimal.ZERO;

        List<CashierTransaction> transactions = cashierTransactionRepository.findAll();
        for (CashierTransaction tx : transactions) {
            if (tx.getCashRegister() != null && cashRegisterId.equals(tx.getCashRegister().getId())) {
                BigDecimal amount = tx.getAmount() != null ? tx.getAmount() : BigDecimal.ZERO;
                if ("INGRESO".equalsIgnoreCase(tx.getTransactionType())) {
                    theoretical = theoretical.add(amount);
                } else if ("EGRESO".equalsIgnoreCase(tx.getTransactionType())) {
                    theoretical = theoretical.subtract(amount);
                }
            }
        }

        cashRegister.setTheoreticalBalance(theoretical);
        cashRegister.setPhysicalBalance(physicalBalance);
        cashRegister.setDifference(theoretical.subtract(physicalBalance));
        cashRegister.setStatus("CERRADA");
        cashRegister.setClosingDate(LocalDateTime.now());

        return cashRegisterRepository.save(cashRegister);
    }
}
