package com.hotel.pms.service;

import com.hotel.pms.model.CorporateAccount;
import com.hotel.pms.repository.CorporateAccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CorporateAccountService {

    private final CorporateAccountRepository repository;

    public CorporateAccountService(CorporateAccountRepository repository) {
        this.repository = repository;
    }

    public List<CorporateAccount> getAll() {
        return repository.findAll();
    }

    public CorporateAccount getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cuenta corporativa no encontrada con id: " + id));
    }

    public Optional<CorporateAccount> findByTaxId(String taxId) {
        return repository.findByTaxId(taxId);
    }

    public CorporateAccount create(CorporateAccount account) {
        if (account.getStatus() == null || account.getStatus().isBlank()) {
            account.setStatus("ACTIVE");
        }
        return repository.save(account);
    }

    public CorporateAccount update(Long id, CorporateAccount updated) {
        CorporateAccount existing = getById(id);
        existing.setCompanyName(updated.getCompanyName());
        existing.setTaxId(updated.getTaxId());
        existing.setContactName(updated.getContactName());
        existing.setContactEmail(updated.getContactEmail());
        existing.setContactPhone(updated.getContactPhone());
        existing.setBillingAddress(updated.getBillingAddress());
        existing.setDiscountRate(updated.getDiscountRate());
        existing.setStatus(updated.getStatus());
        return repository.save(existing);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Cuenta corporativa no encontrada con id: " + id);
        }
        repository.deleteById(id);
    }
}