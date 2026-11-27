package com.hotel.pms.service;

import com.hotel.pms.model.Campaign;
import com.hotel.pms.model.CampaignRecipient;
import com.hotel.pms.model.Guest;
import com.hotel.pms.model.GuestProfile;
import com.hotel.pms.repository.CampaignRecipientRepository;
import com.hotel.pms.repository.CampaignRepository;
import com.hotel.pms.repository.GuestProfileRepository;
import com.hotel.pms.repository.GuestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CampaignServiceTest {

    @Mock
    private CampaignRepository campaignRepository;

    @Mock
    private CampaignRecipientRepository recipientRepository;

    @Mock
    private GuestRepository guestRepository;

    @Mock
    private GuestProfileRepository profileRepository;

    @Mock
    private CommunicationService communicationService;

    private CampaignService campaignService;

    private Guest vipGuest;
    private Guest normalGuest;
    private Campaign vipCampaign;
    private GuestProfile vipProfile;

    @BeforeEach
    void setUp() {
        vipGuest = new Guest();
        vipGuest.setId(1L);
        vipGuest.setFullName("VIP User");
        vipGuest.setEmail("vip@example.com");

        normalGuest = new Guest();
        normalGuest.setId(2L);
        normalGuest.setFullName("Normal User");
        normalGuest.setEmail("normal@example.com");

        vipProfile = new GuestProfile();
        vipProfile.setGuest(vipGuest);
        vipProfile.setSegment("VIP");

        vipCampaign = new Campaign();
        vipCampaign.setId(10L);
        vipCampaign.setName("Campaña VIP");
        vipCampaign.setTargetSegment("VIP");
        vipCampaign.setChannel("EMAIL");
        vipCampaign.setSubject("Hola VIP");
        vipCampaign.setBodyTemplate("Hola {{nombre}}");
        vipCampaign.setStatus("DRAFT");

        java.util.Map<String, CommunicationService> serviceMap = new java.util.HashMap<>();
        serviceMap.put("mockEmailService", communicationService);
        campaignService = new CampaignService(campaignRepository, recipientRepository, guestRepository,
                profileRepository, serviceMap);
    }

    @Test
    void executeCampaign_VipSegment_ShouldSendOnlyToVipAndSetSent() {
        when(campaignRepository.findById(10L)).thenReturn(Optional.of(vipCampaign));
        when(profileRepository.findBySegmentIgnoreCase("VIP")).thenReturn(List.of(vipProfile));
        when(recipientRepository.save(any(CampaignRecipient.class))).thenAnswer(inv -> inv.getArgument(0));
        when(campaignRepository.save(any(Campaign.class))).thenAnswer(inv -> inv.getArgument(0));
        doNothing().when(communicationService).send(any(Long.class), any(String.class), any(String.class), any(String.class));

        Campaign result = campaignService.executeCampaign(10L);

        assertEquals("SENT", result.getStatus());
        assertNotNull(result.getSentAt());
        verify(communicationService, times(1)).send(eq(1L), eq("EMAIL"), eq("Hola VIP"), eq("Hola {{nombre}}"));
        verify(communicationService, never()).send(eq(2L), any(), any(), any());
        verify(recipientRepository, times(2)).save(any(CampaignRecipient.class));
    }

    @Test
    void executeCampaign_AlreadySent_ShouldThrowIllegalArgumentException() {
        vipCampaign.setStatus("SENT");
        when(campaignRepository.findById(10L)).thenReturn(Optional.of(vipCampaign));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            campaignService.executeCampaign(10L);
        });
        assertTrue(ex.getMessage().toLowerCase().contains("draft") || ex.getMessage().toLowerCase().contains("ejecut"));
        verify(communicationService, never()).send(any(Long.class), any(String.class), any(String.class), any(String.class));
    }
}