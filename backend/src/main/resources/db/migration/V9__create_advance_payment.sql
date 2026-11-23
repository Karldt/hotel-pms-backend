-- Migración V9: creación de la tabla advance_payments (anticipos de clientes)
-- Módulo: Caja y Tesorería (PMS)

CREATE TABLE advance_payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    reservation_id BIGINT NOT NULL COMMENT 'Reserva a la que se aplica el anticipo',
    amount DECIMAL(12,2) NOT NULL COMMENT 'Monto del anticipo',
    status VARCHAR(20) NOT NULL DEFAULT 'PENDIENTE' COMMENT 'Estado: PENDIENTE, APLICADO, DEVUELTO',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_advance_payment_reservation FOREIGN KEY (reservation_id) REFERENCES reservations(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;