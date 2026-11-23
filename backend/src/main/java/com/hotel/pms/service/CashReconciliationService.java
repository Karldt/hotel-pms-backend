package com.hotel.pms.service;

import com.hotel.pms.model.CashRegister;
import com.hotel.pms.model.CashierTransaction;
import com.hotel.pms.repository.CashRegisterRepository;
import com.hotel.pms.repository.CashierTransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CashReconciliationService {

    private final CashRegisterRepository cashRegisterRepository;
    private final CashierTransactionRepository cashierTransactionRepository;

    public CashReconciliationService(CashRegisterRepository cashRegisterRepository,
                                    CashierTransactionRepository cashierTransactionRepository) {
        this.cashRegisterRepository = cashRegisterRepository;
        this.cashierTransactionRepository = cashierTransactionRepository;
    }

    public Map<String, BigDecimal> generateReconciliationReport(Long cashRegisterId) {
        Optional<CashRegister> optionalRegister = cashRegisterRepository.findById(cashRegisterId);
        if (optionalRegister.isEmpty()) {
            throw new IllegalArgumentException("No se encontró la caja con id: " + cashRegisterId);
        }

        CashRegister cashRegister = optionalRegister.get();

        BigDecimal fondoInicial = cashRegister.getInitialFund() != null
                ? cashRegister.getInitialFund() : BigDecimal.ZERO;

        BigDecimal totalIngresos = BigDecimal.ZERO;
        BigDecimal totalEgresos = BigDecimal.ZERO;

        List<CashierTransaction> transactions = cashierTransactionRepository.findAll();
        for (CashierTransaction tx : transactions) {
            if (tx.getCashRegister() != null && cashRegisterId.equals(tx.getCashRegister().getId())) {
                BigDecimal amount = tx.getAmount() != null ? tx.getAmount() : BigDecimal.ZERO;
                if ("INGRESO".equalsIgnoreCase(tx.getTransactionType())) {
                    totalIngresos = totalIngresos.add(amount);
                } else if ("EGRESO".equalsIgnoreCase(tx.getTransactionType())) {
                    totalEgresos = totalEgresos.add(amount);
                }
            }
        }

        BigDecimal saldoTeorico = fondoInicial.add(totalIngresos).subtract(totalEgresos);

        BigDecimal saldoFisico = cashRegister.getPhysicalBalance() != null
                ? cashRegister.getPhysicalBalance() : BigDecimal.ZERO;

        BigDecimal diferencia = saldoTeorico.subtract(saldoFisico);

        Map<String, BigDecimal> report = new HashMap<>();
        report.put("fondoInicial", fondoInicial);
        report.put("totalIngresos", totalIngresos);
        report.put("totalEgresos", totalEgresos);
        report.put("saldoTeorico", saldoTeorico);
        report.put("saldoFisico", saldoFisico);
        report.put("diferencia", diferencia);

        return report;
    }
}
