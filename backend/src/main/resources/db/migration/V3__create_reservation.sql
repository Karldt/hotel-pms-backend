-- Migración V3: creación de la tabla reservations (reservas del hotel)
-- Módulo: Reservas (PMS)

CREATE TABLE reservations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_id BIGINT NOT NULL COMMENT 'Habitación reservada',
    guest_id BIGINT NOT NULL COMMENT 'Huésped que realiza la reserva',
    check_in_date DATE NOT NULL COMMENT 'Fecha de entrada (check-in)',
    check_out_date DATE NOT NULL COMMENT 'Fecha de salida (check-out)',
    status VARCHAR(20) NOT NULL DEFAULT 'CONFIRMADA' COMMENT 'Estado de la reserva',
    total_price DECIMAL(12,2) NOT NULL COMMENT 'Precio total de la estadía',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_reservation_room FOREIGN KEY (room_id) REFERENCES rooms(id),
    CONSTRAINT fk_reservation_guest FOREIGN KEY (guest_id) REFERENCES guests(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;