-- Migracion V14: reglas de negocio de reservas (early departure, no-show, cancelacion)
-- Modulo: Reservas (PMS)
-- Nota: idempotente con INFORMATION_SCHEMA (MySQL no soporta ADD COLUMN IF NOT EXISTS).

-- rate_type
SET @col_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'reservations' AND COLUMN_NAME = 'rate_type');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE reservations ADD COLUMN rate_type VARCHAR(20) NOT NULL DEFAULT ''FLEXIBLE'' COMMENT ''Tipo de tarifa: FLEXIBLE o PREPAID''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- actual_check_out_date
SET @col_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'reservations' AND COLUMN_NAME = 'actual_check_out_date');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE reservations ADD COLUMN actual_check_out_date DATE NULL COMMENT ''Fecha real de salida (early departure)''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- cancelled_at
SET @col_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'reservations' AND COLUMN_NAME = 'cancelled_at');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE reservations ADD COLUMN cancelled_at TIMESTAMP NULL COMMENT ''Fecha/hora de cancelacion''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- early_departure_notified
SET @col_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'reservations' AND COLUMN_NAME = 'early_departure_notified');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE reservations ADD COLUMN early_departure_notified TINYINT(1) NOT NULL DEFAULT 0 COMMENT ''Aviso de salida anticipada con 24h''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- penalty_amount
SET @col_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'reservations' AND COLUMN_NAME = 'penalty_amount');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE reservations ADD COLUMN penalty_amount DECIMAL(12,2) NULL COMMENT ''Penalidad calculada (early departure/no-show/cancelacion)''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;