-- Migracion V17: tabla tra_records (Tarjeta de Registro de Alojamiento - Ley 2068/2020)
-- Modulo: Huéspedes / Reservas (PMS)
-- Nota: idempotente con CREATE TABLE IF NOT EXISTS.

CREATE TABLE IF NOT EXISTS tra_records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    reservation_id BIGINT NOT NULL COMMENT 'Reserva asociada',
    folio_id BIGINT NULL COMMENT 'Folio asociado (opcional)',
    guest_id BIGINT NOT NULL COMMENT 'Huésped registrado',
    document_type VARCHAR(30) NOT NULL COMMENT 'Tipo de documento',
    document_number VARCHAR(30) NOT NULL COMMENT 'Numero de documento',
    full_name VARCHAR(150) NOT NULL COMMENT 'Nombre completo',
    nationality VARCHAR(100) NOT NULL COMMENT 'Nacionalidad',
    is_foreign TINYINT(1) NOT NULL DEFAULT 0 COMMENT 'Es extranjero',
    country_of_origin VARCHAR(100) NULL COMMENT 'Pais de origen (extranjeros)',
    entry_date_to_country DATE NULL COMMENT 'Fecha de entrada al pais (extranjeros)',
    check_in_date DATE NOT NULL COMMENT 'Fecha de entrada al hotel',
    check_out_date DATE NOT NULL COMMENT 'Fecha de salida programada',
    is_minor TINYINT(1) NOT NULL DEFAULT 0 COMMENT 'Es menor de edad',
    travels_with_adult TINYINT(1) NOT NULL DEFAULT 0 COMMENT 'Viaja con adulto (ESCNNA)',
    adult_companion_name VARCHAR(150) NULL COMMENT 'Nombre del acompañante adulto',
    adult_companion_document VARCHAR(30) NULL COMMENT 'Documento del acompañante adulto',
    status VARCHAR(20) NOT NULL DEFAULT 'PENDIENTE' COMMENT 'PENDIENTE/ENVIADO (simulacion MinCIT)',
    generated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT 'Fecha de generacion del registro',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_tra_reservation FOREIGN KEY (reservation_id) REFERENCES reservations(id),
    CONSTRAINT fk_tra_guest FOREIGN KEY (guest_id) REFERENCES guests(id),
    CONSTRAINT fk_tra_folio FOREIGN KEY (folio_id) REFERENCES folios(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;