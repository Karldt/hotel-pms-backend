-- Migracion V18: reservas de auditorio (independientes de habitaciones)
-- Modulo: Auditorio (PMS)
-- Nota: idempotente con CREATE TABLE IF NOT EXISTS.

CREATE TABLE IF NOT EXISTS auditorium_reservations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    auditorium_id BIGINT NOT NULL COMMENT 'Auditorio reservado',
    guest_id BIGINT NOT NULL COMMENT 'Cliente que contrata',
    folio_id BIGINT NULL COMMENT 'Folio asociado (opcional)',
    start_time DATETIME NOT NULL COMMENT 'Fecha/hora de inicio',
    end_time DATETIME NOT NULL COMMENT 'Fecha/hora de fin',
    event_type VARCHAR(100) NOT NULL COMMENT 'Tipo de evento',
    status VARCHAR(20) NOT NULL DEFAULT 'RESERVADA' COMMENT 'RESERVADA, EN_USO, CANCELADA, COMPLETADA',
    notes VARCHAR(500) NULL COMMENT 'Notas del evento',
    total_price DECIMAL(12,2) NULL COMMENT 'Costo calculado (precio/hora x horas)',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_audres_auditorium FOREIGN KEY (auditorium_id) REFERENCES auditoriums(id),
    CONSTRAINT fk_audres_guest FOREIGN KEY (guest_id) REFERENCES guests(id),
    CONSTRAINT fk_audres_folio FOREIGN KEY (folio_id) REFERENCES folios(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;