-- Migración V5: creación de la tabla charges (cargos al folio del huésped)
-- Módulo: Folios y Cargos (PMS)

CREATE TABLE charges (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    folio_id BIGINT NOT NULL COMMENT 'Folio al que se postea el cargo',
    description VARCHAR(255) NOT NULL COMMENT 'Descripción del cargo',
    amount DECIMAL(12,2) NOT NULL COMMENT 'Monto del cargo',
    tax_amount DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Monto de impuestos del cargo',
    outlet VARCHAR(30) NOT NULL COMMENT 'Origen del cargo: ROOM, RESTAURANT, BAR, AUDITORIUM, etc.',
    charge_date TIMESTAMP NOT NULL COMMENT 'Fecha y hora del cargo',
    employee_name VARCHAR(150) NULL COMMENT 'Empleado que generó el cargo',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_charge_folio FOREIGN KEY (folio_id) REFERENCES folios(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;