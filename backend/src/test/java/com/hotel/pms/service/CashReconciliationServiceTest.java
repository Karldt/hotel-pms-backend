package com.hotel.pms.service;

import com.hotel.pms.model.CashRegister;
import com.hotel.pms.model.CashierTransaction;
import com.hotel.pms.repository.CashRegisterRepository;
import com.hotel.pms.repository.CashierTransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para CashReconciliationService.
 */
@ExtendWith(MockitoExtension.class)
class CashReconciliationServiceTest {

    @Mock
    private CashRegisterRepository cashRegisterRepository;

    @Mock
    private CashierTransactionRepository cashierTransactionRepository;

    @InjectMocks
    private CashReconciliationService cashReconciliationService;

    private CashRegister sampleRegister;
    private List<CashierTransaction> sampleTransactions;

    @BeforeEach
    void setUp() {
        sampleRegister = new CashRegister();
        sampleRegister.setId(1L);
        sampleRegister.setInitialFund(new BigDecimal("100000.00"));
        sampleRegister.setPhysicalBalance(new BigDecimal("150000.00"));
        sampleRegister.setStatus("CERRADA");

        CashierTransaction tx1 = new CashierTransaction();
        tx1.setCashRegister(sampleRegister);
        tx1.setTransactionType("INGRESO");
        tx1.setAmount(new BigDecimal("50000.00"));

        CashierTransaction tx2 = new CashierTransaction();
        tx2.setCashRegister(sampleRegister);
        tx2.setTransactionType("INGRESO");
        tx2.setAmount(new BigDecimal("20000.00"));

        CashierTransaction tx3 = new CashierTransaction();
        tx3.setCashRegister(sampleRegister);
        tx3.setTransactionType("EGRESO");
        tx3.setAmount(new BigDecimal("20000.00"));

        sampleTransactions = Arrays.asList(tx1, tx2, tx3);
    }

    @Test
    void generateReconciliationReport_SuccessfulReconciliation() {
        // Arrange
        when(cashRegisterRepository.findById(1L)).thenReturn(Optional.of(sampleRegister));
        when(cashierTransactionRepository.findAll()).thenReturn(sampleTransactions);

        // Act
        Map<String, BigDecimal> report = cashReconciliationService.generateReconciliationReport(1L);

        // Assert
        assertEquals(0, new BigDecimal("100000.00").compareTo(report.get("fondoInicial")));
        assertEquals(0, new BigDecimal("70000.00").compareTo(report.get("totalIngresos")));
        assertEquals(0, new BigDecimal("20000.00").compareTo(report.get("totalEgresos")));
        assertEquals(0, new BigDecimal("150000.00").compareTo(report.get("saldoTeorico")));
        assertEquals(0, new BigDecimal("150000.00").compareTo(report.get("saldoFisico")));
        assertEquals(0, new BigDecimal("0.00").compareTo(report.get("diferencia")));

        verify(cashRegisterRepository, times(1)).findById(1L);
        verify(cashierTransactionRepository, times(1)).findAll();
    }
}
