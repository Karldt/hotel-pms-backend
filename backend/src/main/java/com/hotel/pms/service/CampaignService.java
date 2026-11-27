package com.hotel.pms.service;

import com.hotel.pms.model.Campaign;
import com.hotel.pms.model.CampaignRecipient;
import com.hotel.pms.model.Guest;
import com.hotel.pms.model.GuestProfile;
import com.hotel.pms.repository.CampaignRecipientRepository;
import com.hotel.pms.repository.CampaignRepository;
import com.hotel.pms.repository.GuestProfileRepository;
import com.hotel.pms.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CampaignService {

    private final CampaignRepository campaignRepository;
    private final CampaignRecipientRepository recipientRepository;
    private final GuestRepository guestRepository;
    private final GuestProfileRepository profileRepository;
    private final java.util.Map<String, CommunicationService> communicationServiceMap;

    public CampaignService(CampaignRepository campaignRepository,
                           CampaignRecipientRepository recipientRepository,
                           GuestRepository guestRepository,
                           GuestProfileRepository profileRepository,
                           java.util.Map<String, CommunicationService> communicationServiceMap) {
        this.campaignRepository = campaignRepository;
        this.recipientRepository = recipientRepository;
        this.guestRepository = guestRepository;
        this.profileRepository = profileRepository;
        this.communicationServiceMap = communicationServiceMap;
    }

    public Campaign createCampaign(Campaign campaign) {
        if (campaign.getBodyTemplate() == null || campaign.getBodyTemplate().isBlank()) {
            throw new IllegalArgumentException("El bodyTemplate de la campaña es obligatorio.");
        }
        if (campaign.getStatus() == null || campaign.getStatus().isBlank()) {
            campaign.setStatus("DRAFT");
        }
        return campaignRepository.save(campaign);
    }

    public Campaign getCampaign(Long id) {
        return campaignRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Campaña no encontrada con id: " + id));
    }

    public java.util.List<Campaign> getAll() {
        return campaignRepository.findAll();
    }

    public Campaign executeCampaign(Long campaignId) {
        Campaign campaign = getCampaign(campaignId);
        if (!"DRAFT".equalsIgnoreCase(campaign.getStatus())) {
            throw new IllegalArgumentException("Solo campañas en estado DRAFT pueden ejecutarse.");
        }

        List<Guest> targets = resolveTargets(campaign.getTargetSegment());

        for (Guest guest : targets) {
            CampaignRecipient recipient = new CampaignRecipient();
            recipient.setCampaign(campaign);
            recipient.setGuest(guest);
            recipient.setStatus("PENDING");
            recipientRepository.save(recipient);

            try {
                String channel = campaign.getChannel() != null ? campaign.getChannel().toUpperCase() : "";
                CommunicationService service = communicationServiceMap.get("mock" + channel.charAt(0) + channel.substring(1).toLowerCase() + "Service");
                // Fallback: buscar por nombre que contenga el canal
                if (service == null) {
                    for (java.util.Map.Entry<String, CommunicationService> entry : communicationServiceMap.entrySet()) {
                        if (entry.getKey().toLowerCase().contains(channel.toLowerCase())) {
                            service = entry.getValue();
                            break;
                        }
                    }
                }
                if (service == null) {
                    throw new IllegalArgumentException("Canal no soportado: " + campaign.getChannel());
                }
                service.send(guest.getId(), channel, campaign.getSubject(), campaign.getBodyTemplate());
                recipient.setStatus("SENT");
                recipient.setSentAt(LocalDateTime.now());
            } catch (Exception e) {
                recipient.setStatus("FAILED");
                recipient.setErrorMessage(e.getMessage());
            }
            recipientRepository.save(recipient);
        }

        campaign.setStatus("SENT");
        campaign.setSentAt(LocalDateTime.now());
        return campaignRepository.save(campaign);
    }

    private List<Guest> resolveTargets(String targetSegment) {
        if (targetSegment == null || targetSegment.isBlank() || "ALL".equalsIgnoreCase(targetSegment)) {
            return guestRepository.findAll();
        }
        List<Guest> result = new ArrayList<>();
        for (GuestProfile profile : profileRepository.findBySegmentIgnoreCase(targetSegment)) {
            if (profile.getGuest() != null) {
                result.add(profile.getGuest());
            }
        }
        return result;
    }
}