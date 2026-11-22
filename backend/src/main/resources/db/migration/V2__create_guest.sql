-- Migración V2: creación de la tabla guests (huéspedes del hotel)
-- Módulo: Huéspedes (PMS)
-- Normativa aplicable: Ley 2068/2020 (TRA), Ley 679/2001 y 1336/2009 (ESCNNA), Ley 1581/2012 (Protección de datos)

CREATE TABLE guests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    document_type ENUM('CEDULA_CIUDADANIA', 'TARJETA_IDENTIDAD', 'REGISTRO_CIVIL', 'CEDULA_EXTRANJERIA', 'PASAPORTE', 'PEP', 'PPT') NOT NULL COMMENT 'Tipo de documento de identidad',
    document_number VARCHAR(30) NOT NULL UNIQUE COMMENT 'Número de documento',
    full_name VARCHAR(150) NOT NULL COMMENT 'Nombre completo del huésped',
    nationality VARCHAR(100) NOT NULL DEFAULT 'COLOMBIANA' COMMENT 'Nacionalidad',
    email VARCHAR(150) NOT NULL UNIQUE COMMENT 'Email obligatorio para factura DIAN',
    phone VARCHAR(20) NULL COMMENT 'Teléfono de contacto',
    birth_date DATE NOT NULL COMMENT 'Fecha de nacimiento (para validar menor de edad)',
    is_minor TINYINT(1) NOT NULL DEFAULT 0 COMMENT '1 si es menor de 18 años, 0 si es adulto',
    adult_companion_name VARCHAR(150) NULL COMMENT 'Nombre del adulto responsable (si es menor)',
    adult_companion_document VARCHAR(30) NULL COMMENT 'Documento del adulto responsable (si es menor)',
    authorization_type ENUM('CON_AMBOS_PADRES', 'CON_UN_PADRE', 'CON_TERCERO') NULL COMMENT 'Tipo de autorización para menores',
    authorization_document_url VARCHAR(255) NULL COMMENT 'URL del PDF notariado de autorización',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
