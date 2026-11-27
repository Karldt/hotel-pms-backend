package com.hotel.pms.service;

/**
 * Interfaz para el envío de comunicaciones a huéspedes.
 * Implementaciones: MockEmailService (simulado, default en local/test),
 * y en el futuro SmtpEmailService (real, activo con app.mail.enabled=true).
 */
public interface CommunicationService {

    void send(Long guestId, String channel, String subject, String body);
}