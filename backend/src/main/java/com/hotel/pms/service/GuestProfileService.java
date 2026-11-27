package com.hotel.pms.service;

import com.hotel.pms.model.CorporateAccount;
import com.hotel.pms.model.Guest;
import com.hotel.pms.model.GuestProfile;
import com.hotel.pms.repository.CorporateAccountRepository;
import com.hotel.pms.repository.GuestProfileRepository;
import com.hotel.pms.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GuestProfileService {

    private final GuestProfileRepository profileRepository;
    private final GuestRepository guestRepository;
    private final CorporateAccountRepository corporateRepository;

    public GuestProfileService(GuestProfileRepository profileRepository,
                              GuestRepository guestRepository,
                              CorporateAccountRepository corporateRepository) {
        this.profileRepository = profileRepository;
        this.guestRepository = guestRepository;
        this.corporateRepository = corporateRepository;
    }

    public GuestProfile getOrCreateProfile(Long guestId) {
        Optional<GuestProfile> existing = profileRepository.findByGuestId(guestId);
        if (existing.isPresent()) {
            return existing.get();
        }
        Guest guest = guestRepository.findById(guestId)
                .orElseThrow(() -> new IllegalArgumentException("Huésped no encontrado con id: " + guestId));
        GuestProfile profile = new GuestProfile();
        profile.setGuest(guest);
        return profileRepository.save(profile);
    }

    public GuestProfile getByGuestId(Long guestId) {
        return profileRepository.findByGuestId(guestId)
                .orElseThrow(() -> new IllegalArgumentException("Perfil CRM no encontrado para el huésped: " + guestId));
    }

    public GuestProfile updateProfile(Long guestId, GuestProfile updated) {
        GuestProfile existing = getOrCreateProfile(guestId);
        existing.setSegment(updated.getSegment());
        existing.setPreferredRoomType(updated.getPreferredRoomType());
        existing.setPreferredFloor(updated.getPreferredFloor());
        existing.setDietaryRestrictions(updated.getDietaryRestrictions());
        existing.setLanguage(updated.getLanguage());
        existing.setInternalNotes(updated.getInternalNotes());
        existing.setFirstStayDate(updated.getFirstStayDate());
        existing.setLastStayDate(updated.getLastStayDate());
        existing.setTotalStays(updated.getTotalStays());
        existing.setTotalSpent(updated.getTotalSpent());
        if (updated.getCorporateAccount() != null && updated.getCorporateAccount().getId() != null) {
            CorporateAccount corp = corporateRepository.findById(updated.getCorporateAccount().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Cuenta corporativa no encontrada."));
            existing.setCorporateAccount(corp);
        }
        return profileRepository.save(existing);
    }

    public GuestProfile addInternalNote(Long guestId, String note) {
        GuestProfile profile = getOrCreateProfile(guestId);
        String current = profile.getInternalNotes();
        if (current == null || current.isBlank()) {
            profile.setInternalNotes(note);
        } else {
            profile.setInternalNotes(current + "\n" + note);
        }
        return profileRepository.save(profile);
    }
}