package com.hotel.pms.service;

import com.hotel.pms.model.Guest;
import com.hotel.pms.model.LoyaltyAccount;
import com.hotel.pms.model.LoyaltyTier;
import com.hotel.pms.repository.GuestRepository;
import com.hotel.pms.repository.LoyaltyAccountRepository;
import com.hotel.pms.repository.LoyaltyTierRepository;
import com.hotel.pms.repository.LoyaltyTransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoyaltyServiceTest {

    @Mock
    private LoyaltyAccountRepository accountRepository;

    @Mock
    private LoyaltyTransactionRepository transactionRepository;

    @Mock
    private LoyaltyTierRepository tierRepository;

    @Mock
    private GuestRepository guestRepository;

    @InjectMocks
    private LoyaltyService loyaltyService;

    private Guest sampleGuest;
    private LoyaltyTier bronze;
    private LoyaltyTier silver;

    @BeforeEach
    void setUp() {
        sampleGuest = new Guest();
        sampleGuest.setId(10L);
        sampleGuest.setFullName("Juan Perez");

        bronze = new LoyaltyTier();
        bronze.setId(1L);
        bronze.setName("BRONZE");
        bronze.setMinPoints(0);

        silver = new LoyaltyTier();
        silver.setId(2L);
        silver.setName("SILVER");
        silver.setMinPoints(100);
    }

    @Test
    void earnPoints_ShouldAccumulatePointsAndUpdateTier() {
        LoyaltyAccount account = new LoyaltyAccount();
        account.setId(1L);
        account.setGuest(sampleGuest);
        account.setPointsBalance(0);
        account.setLifetimePoints(0);
        account.setStatus("ACTIVE");
        account.setTier(bronze);

        when(accountRepository.findByGuestId(10L)).thenReturn(Optional.of(account));
        when(tierRepository.findAll()).thenReturn(List.of(bronze, silver));
        when(accountRepository.save(any(LoyaltyAccount.class))).thenAnswer(inv -> inv.getArgument(0));
        when(transactionRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        LoyaltyAccount updated = loyaltyService.earnPoints(10L, 150, "FOLIO", 1L, "Puntos por folio");

        assertEquals(150, updated.getPointsBalance());
        assertEquals(150, updated.getLifetimePoints());
        assertEquals("SILVER", updated.getTier().getName());
        verify(transactionRepository, times(1)).save(any());
    }

    @Test
    void redeemPoints_WithSufficientBalance_ShouldSubtractPoints() {
        LoyaltyAccount account = new LoyaltyAccount();
        account.setId(1L);
        account.setGuest(sampleGuest);
        account.setPointsBalance(200);
        account.setLifetimePoints(200);
        account.setStatus("ACTIVE");

        when(accountRepository.findByGuestId(10L)).thenReturn(Optional.of(account));
        when(accountRepository.save(any(LoyaltyAccount.class))).thenAnswer(inv -> inv.getArgument(0));
        when(transactionRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        LoyaltyAccount updated = loyaltyService.redeemPoints(10L, 50, "Canje de descuento");

        assertEquals(150, updated.getPointsBalance());
        ArgumentCaptor<com.hotel.pms.model.LoyaltyTransaction> captor =
                ArgumentCaptor.forClass(com.hotel.pms.model.LoyaltyTransaction.class);
        verify(transactionRepository).save(captor.capture());
        assertEquals(-50, captor.getValue().getPoints());
        assertEquals("REDEEM", captor.getValue().getType());
    }

    @Test
    void redeemPoints_WithInsufficientBalance_ShouldThrowIllegalArgumentException() {
        LoyaltyAccount account = new LoyaltyAccount();
        account.setId(1L);
        account.setGuest(sampleGuest);
        account.setPointsBalance(10);
        account.setLifetimePoints(10);
        account.setStatus("ACTIVE");

        when(accountRepository.findByGuestId(10L)).thenReturn(Optional.of(account));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            loyaltyService.redeemPoints(10L, 50, "Canje fallido");
        });
        assertTrue(ex.getMessage().toLowerCase().contains("saldo") || ex.getMessage().toLowerCase().contains("insuficiente"));
        verify(transactionRepository, never()).save(any());
        verify(accountRepository, never()).save(any());
    }
}