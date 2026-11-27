-- Migracion V22: tablas base del CRM Marketing (Fase 11.6)
-- Modulo: CRM (PMS)
-- Nota: idempotente con CREATE TABLE IF NOT EXISTS. No modifica tablas existentes.

CREATE TABLE IF NOT EXISTS communication_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    guest_id BIGINT NOT NULL COMMENT 'Huésped destinatario',
    channel VARCHAR(20) NOT NULL COMMENT 'EMAIL, WHATSAPP, SMS',
    recipient VARCHAR(150) NOT NULL COMMENT 'Direccion o numero de destino',
    subject VARCHAR(255) NULL COMMENT 'Asunto del mensaje',
    body TEXT NULL COMMENT 'Cuerpo del mensaje',
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING' COMMENT 'PENDING, SENT, FAILED, SIMULATED',
    error_message VARCHAR(500) NULL COMMENT 'Mensaje de error si fallo',
    sent_at TIMESTAMP NULL COMMENT 'Fecha de envio',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_commlog_guest FOREIGN KEY (guest_id) REFERENCES guests(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS campaigns (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL COMMENT 'Nombre de la campaña',
    description TEXT NULL COMMENT 'Descripcion de la campaña',
    target_segment VARCHAR(20) NULL COMMENT 'VIP, FREQUENT, ALL, INACTIVE, etc.',
    channel VARCHAR(20) NOT NULL COMMENT 'EMAIL, WHATSAPP, SMS',
    subject VARCHAR(255) NULL COMMENT 'Asunto del mensaje',
    body_template TEXT NOT NULL COMMENT 'Plantilla con variables ({{nombre}}, {{puntos}})',
    status VARCHAR(20) NOT NULL DEFAULT 'DRAFT' COMMENT 'DRAFT, SCHEDULED, SENT, CANCELLED',
    scheduled_at TIMESTAMP NULL COMMENT 'Fecha programada de envio',
    sent_at TIMESTAMP NULL COMMENT 'Fecha de envio',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS campaign_recipients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    campaign_id BIGINT NOT NULL COMMENT 'Campaña asociada',
    guest_id BIGINT NOT NULL COMMENT 'Huésped destinatario',
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING' COMMENT 'PENDING, SENT, FAILED',
    sent_at TIMESTAMP NULL COMMENT 'Fecha de envio',
    error_message VARCHAR(500) NULL COMMENT 'Mensaje de error si fallo',
    CONSTRAINT fk_camprec_campaign FOREIGN KEY (campaign_id) REFERENCES campaigns(id),
    CONSTRAINT fk_camprec_guest FOREIGN KEY (guest_id) REFERENCES guests(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;