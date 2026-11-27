package com.hotel.pms.service;

import com.hotel.pms.event.FolioClosedEvent;
import com.hotel.pms.model.Guest;
import com.hotel.pms.model.LoyaltyAccount;
import com.hotel.pms.model.LoyaltyTier;
import com.hotel.pms.model.LoyaltyTransaction;
import com.hotel.pms.repository.GuestRepository;
import com.hotel.pms.repository.LoyaltyAccountRepository;
import com.hotel.pms.repository.LoyaltyTierRepository;
import com.hotel.pms.repository.LoyaltyTransactionRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class LoyaltyService {

    private final LoyaltyAccountRepository accountRepository;
    private final LoyaltyTransactionRepository transactionRepository;
    private final LoyaltyTierRepository tierRepository;
    private final GuestRepository guestRepository;

    public LoyaltyService(LoyaltyAccountRepository accountRepository,
                         LoyaltyTransactionRepository transactionRepository,
                         LoyaltyTierRepository tierRepository,
                         GuestRepository guestRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.tierRepository = tierRepository;
        this.guestRepository = guestRepository;
    }

    public LoyaltyAccount createAccount(Guest guest) {
        Optional<LoyaltyAccount> existing = accountRepository.findByGuestId(guest.getId());
        if (existing.isPresent()) {
            return existing.get();
        }
        LoyaltyAccount account = new LoyaltyAccount();
        account.setGuest(guest);
        account.setPointsBalance(0);
        account.setLifetimePoints(0);
        account.setStatus("ACTIVE");
        // Asignar tier inicial (el de menor minPoints)
        LoyaltyTier initialTier = tierRepository.findAll().stream()
                .min((a, b) -> Integer.compare(a.getMinPoints(), b.getMinPoints()))
                .orElse(null);
        account.setTier(initialTier);
        return accountRepository.save(account);
    }

    public LoyaltyAccount getAccount(Long guestId) {
        return accountRepository.findByGuestId(guestId)
                .orElseThrow(() -> new IllegalArgumentException("Cuenta de fidelización no encontrada para el huésped: " + guestId));
    }

    public LoyaltyAccount earnPoints(Long guestId, int points, String referenceType, Long referenceId, String description) {
        if (points <= 0) {
            throw new IllegalArgumentException("Los puntos a acumular deben ser mayores a cero.");
        }
        LoyaltyAccount account = getOrCreateAccount(guestId);
        account.setPointsBalance(account.getPointsBalance() + points);
        account.setLifetimePoints(account.getLifetimePoints() + points);
        accountRepository.save(account);

        LoyaltyTransaction tx = new LoyaltyTransaction();
        tx.setLoyaltyAccount(account);
        tx.setType("EARN");
        tx.setPoints(points);
        tx.setReferenceType(referenceType);
        tx.setReferenceId(referenceId);
        tx.setDescription(description);
        transactionRepository.save(tx);

        updateTierIfEligible(account);
        return accountRepository.save(account);
    }

    public LoyaltyAccount redeemPoints(Long guestId, int points, String description) {
        if (points <= 0) {
            throw new IllegalArgumentException("Los puntos a canjear deben ser mayores a cero.");
        }
        LoyaltyAccount account = getAccount(guestId);
        if (account.getPointsBalance() < points) {
            throw new IllegalArgumentException("Saldo insuficiente. Disponible: " + account.getPointsBalance());
        }
        account.setPointsBalance(account.getPointsBalance() - points);
        accountRepository.save(account);

        LoyaltyTransaction tx = new LoyaltyTransaction();
        tx.setLoyaltyAccount(account);
        tx.setType("REDEEM");
        tx.setPoints(-points);
        tx.setDescription(description);
        transactionRepository.save(tx);

        return account;
    }

    public void updateTierIfEligible(LoyaltyAccount account) {
        if (account == null) return;
        List<LoyaltyTier> tiers = tierRepository.findAll();
        LoyaltyTier eligible = null;
        for (LoyaltyTier tier : tiers) {
            if (account.getLifetimePoints() >= tier.getMinPoints()) {
                if (eligible == null || tier.getMinPoints() > eligible.getMinPoints()) {
                    eligible = tier;
                }
            }
        }
        if (eligible != null) {
            account.setTier(eligible);
        }
    }

    @EventListener
    public void onFolioClosed(FolioClosedEvent event) {
        if (event == null || event.getGuestId() == null || event.getTotalAmount() == null) {
            return;
        }
        BigDecimal total = event.getTotalAmount();
        int points = total.divide(new BigDecimal("10"), java.math.RoundingMode.DOWN).intValue();
        if (points > 0) {
            earnPoints(event.getGuestId(), points, "FOLIO", null, "Puntos por cierre de folio");
        }
    }

    private LoyaltyAccount getOrCreateAccount(Long guestId) {
        Optional<LoyaltyAccount> existing = accountRepository.findByGuestId(guestId);
        if (existing.isPresent()) {
            return existing.get();
        }
        Guest guest = guestRepository.findById(guestId)
                .orElseThrow(() -> new IllegalArgumentException("Huésped no encontrado con id: " + guestId));
        return createAccount(guest);
    }
}