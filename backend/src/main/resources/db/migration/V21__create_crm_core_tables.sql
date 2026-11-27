-- Migracion V21: tablas base del CRM Core (Fase 11.5)
-- Modulo: CRM (PMS)
-- Nota: idempotente con CREATE TABLE IF NOT EXISTS. No modifica la tabla guests.

CREATE TABLE IF NOT EXISTS corporate_accounts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    company_name VARCHAR(150) NOT NULL COMMENT 'Razon social de la empresa',
    tax_id VARCHAR(30) NOT NULL UNIQUE COMMENT 'NIT con digito de verificacion',
    contact_name VARCHAR(150) NULL COMMENT 'Persona de contacto',
    contact_email VARCHAR(150) NULL COMMENT 'Email de contacto',
    contact_phone VARCHAR(20) NULL COMMENT 'Telefono de contacto',
    billing_address VARCHAR(255) NULL COMMENT 'Direccion de facturacion',
    discount_rate DECIMAL(5,2) NULL COMMENT 'Porcentaje de descuento negociado',
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE' COMMENT 'ACTIVE o INACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS guest_profiles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    guest_id BIGINT NOT NULL UNIQUE COMMENT 'Huésped asociado (1 a 1)',
    corporate_account_id BIGINT NULL COMMENT 'Empresa asociada (B2B)',
    segment VARCHAR(20) NULL COMMENT 'VIP, FREQUENT, CORPORATE, LEISURE, GROUP',
    preferred_room_type VARCHAR(20) NULL COMMENT 'Tipo de habitacion preferida',
    preferred_floor INT NULL COMMENT 'Piso preferido',
    dietary_restrictions VARCHAR(255) NULL COMMENT 'Alergias o restricciones dieteticas',
    language VARCHAR(10) NULL COMMENT 'Idioma preferido (es, en, fr)',
    internal_notes TEXT NULL COMMENT 'Notas internas del staff',
    first_stay_date DATE NULL COMMENT 'Fecha de primera estancia',
    last_stay_date DATE NULL COMMENT 'Fecha de ultima estancia',
    total_stays INT NOT NULL DEFAULT 0 COMMENT 'Numero de estancias',
    total_spent DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Gasto acumulado',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_guestprofile_guest FOREIGN KEY (guest_id) REFERENCES guests(id),
    CONSTRAINT fk_guestprofile_corporate FOREIGN KEY (corporate_account_id) REFERENCES corporate_accounts(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS loyalty_tiers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(30) NOT NULL UNIQUE COMMENT 'Nombre del nivel (BRONZE, SILVER, GOLD, PLATINUM)',
    min_points INT NOT NULL COMMENT 'Puntos minimos para alcanzar el nivel',
    discount_rate DECIMAL(5,2) NULL COMMENT 'Porcentaje de descuento del nivel',
    benefits TEXT NULL COMMENT 'Descripcion de beneficios',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS loyalty_accounts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    guest_id BIGINT NOT NULL UNIQUE COMMENT 'Huésped asociado (1 a 1)',
    tier_id BIGINT NULL COMMENT 'Nivel actual de fidelizacion',
    points_balance INT NOT NULL DEFAULT 0 COMMENT 'Saldo de puntos disponible',
    lifetime_points INT NOT NULL DEFAULT 0 COMMENT 'Puntos historicos acumulados',
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE' COMMENT 'ACTIVE o SUSPENDED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_loyaltyaccount_guest FOREIGN KEY (guest_id) REFERENCES guests(id),
    CONSTRAINT fk_loyaltyaccount_tier FOREIGN KEY (tier_id) REFERENCES loyalty_tiers(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS loyalty_transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    loyalty_account_id BIGINT NOT NULL COMMENT 'Cuenta de fidelizacion',
    type VARCHAR(20) NOT NULL COMMENT 'EARN, REDEEM, EXPIRE, ADJUST',
    points INT NOT NULL COMMENT 'Puntos (positivo ganancia, negativo canje)',
    reference_type VARCHAR(30) NULL COMMENT 'RESERVATION, FOLIO, RESTAURANT_ORDER, AUDITORIUM, CAMPAIGN',
    reference_id BIGINT NULL COMMENT 'ID de la entidad referenciada',
    description VARCHAR(255) NULL COMMENT 'Descripcion del movimiento',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_loyaltytxn_account FOREIGN KEY (loyalty_account_id) REFERENCES loyalty_accounts(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;