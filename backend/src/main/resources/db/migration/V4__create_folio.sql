-- Migración V4: creación de la tabla folios (cuenta corriente del huésped)
-- Módulo: Folios y Cargos (PMS)

CREATE TABLE folios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    reservation_id BIGINT NOT NULL COMMENT 'Reserva asociada al folio',
    total_amount DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Monto total acumulado del folio',
    status VARCHAR(20) NOT NULL DEFAULT 'ABIERTO' COMMENT 'Estado: ABIERTO, CERRADO',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_folio_reservation FOREIGN KEY (reservation_id) REFERENCES reservations(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;