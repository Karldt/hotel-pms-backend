-- Migración V6: creación de la tabla payments (pagos a folios)
-- Módulo: Pagos (PMS)

CREATE TABLE payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    folio_id BIGINT NOT NULL COMMENT 'Folio al que se aplica el pago',
    amount DECIMAL(12,2) NOT NULL COMMENT 'Monto del pago',
    payment_method VARCHAR(50) NOT NULL COMMENT 'Medio de pago: EFECTIVO, TARJETA, PSE, NEQUI, DAVIPLATA, etc.',
    payment_date TIMESTAMP NOT NULL COMMENT 'Fecha y hora del pago',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_payment_folio FOREIGN KEY (folio_id) REFERENCES folios(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;