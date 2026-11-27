-- Migracion V23: log de ejecucion del Night Audit (Cierre de Dia)
-- Modulo: Night Audit (PMS)
-- Nota: idempotente con CREATE TABLE IF NOT EXISTS.

CREATE TABLE IF NOT EXISTS night_audit_log (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    audit_date DATE NOT NULL UNIQUE COMMENT 'Fecha auditada',
    executed_at TIMESTAMP NOT NULL COMMENT 'Cuando se ejecuto',
    status VARCHAR(20) NOT NULL COMMENT 'SUCCESS, FAILED, SKIPPED',
    in_house_count INT NOT NULL DEFAULT 0 COMMENT 'Huéspedes in-house',
    no_show_count INT NOT NULL DEFAULT 0 COMMENT 'No-shows procesados',
    arrivals_count INT NOT NULL DEFAULT 0 COMMENT 'Llegadas del dia',
    departures_count INT NOT NULL DEFAULT 0 COMMENT 'Salidas del dia',
    room_charges_posted DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Cargos de habitacion posteados',
    no_show_penalties_posted DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Penalidades de no-show posteadas',
    rooms_reset INT NOT NULL DEFAULT 0 COMMENT 'Habitaciones reseteadas (LIMPIEZA -> DISPONIBLE)',
    summary TEXT NULL COMMENT 'Resumen legible del cierre',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;