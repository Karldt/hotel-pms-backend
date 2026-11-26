-- Migracion V15: agregar assigned_guest_id a charges (split bills)
-- Modulo: Folios / Cargos (PMS)
-- Nota: idempotente con INFORMATION_SCHEMA.

SET @col_exists = (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = 'charges' AND COLUMN_NAME = 'assigned_guest_id');
SET @sql = IF(@col_exists = 0, 'ALTER TABLE charges ADD COLUMN assigned_guest_id BIGINT NULL COMMENT ''Huésped asignado en split bill''', 'SELECT 1');
PREPARE stmt FROM @sql; EXECUTE stmt; DEALLOCATE PREPARE stmt;