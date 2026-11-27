-- Migracion V20: tablas base para Restaurante y Bar
-- Modulo: Restaurante / Bar (PMS)
-- Nota: idempotente con CREATE TABLE IF NOT EXISTS.

CREATE TABLE IF NOT EXISTS restaurant_products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL COMMENT 'Nombre del producto/plato',
    category VARCHAR(20) NOT NULL COMMENT 'FOOD o DRINK',
    price DECIMAL(12,2) NOT NULL COMMENT 'Precio unitario',
    tax_rate DECIMAL(5,2) NOT NULL DEFAULT 19.00 COMMENT 'Tasa de impuesto % (IVA)',
    outlet VARCHAR(20) NOT NULL COMMENT 'RESTAURANT o BAR',
    active TINYINT(1) NOT NULL DEFAULT 1 COMMENT 'Activo en el menu',
    description VARCHAR(500) NULL COMMENT 'Descripcion del producto',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS restaurant_tables (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    table_number VARCHAR(20) NOT NULL UNIQUE COMMENT 'Numero de mesa',
    capacity INT NOT NULL COMMENT 'Capacidad de personas',
    status VARCHAR(20) NOT NULL DEFAULT 'LIBRE' COMMENT 'LIBRE, OCUPADA, RESERVADA',
    location VARCHAR(100) NULL COMMENT 'Zona/ubicacion de la mesa',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS restaurant_orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    table_id BIGINT NULL COMMENT 'Mesa asociada (null si es para llevar)',
    guest_id BIGINT NULL COMMENT 'Huesped para charge to room',
    folio_id BIGINT NULL COMMENT 'Folio asociado',
    waiter_name VARCHAR(150) NULL COMMENT 'Mesero que atiende',
    status VARCHAR(20) NOT NULL DEFAULT 'ABIERTA' COMMENT 'ABIERTA, CERRADA, CANCELADA',
    subtotal DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Subtotal sin impuestos',
    tax_amount DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Total de impuestos',
    total_amount DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Total de la orden',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_restorder_table FOREIGN KEY (table_id) REFERENCES restaurant_tables(id),
    CONSTRAINT fk_restorder_guest FOREIGN KEY (guest_id) REFERENCES guests(id),
    CONSTRAINT fk_restorder_folio FOREIGN KEY (folio_id) REFERENCES folios(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS order_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL COMMENT 'Orden a la que pertenece',
    product_id BIGINT NOT NULL COMMENT 'Producto del item',
    quantity INT NOT NULL COMMENT 'Cantidad',
    unit_price DECIMAL(12,2) NOT NULL COMMENT 'Precio unitario al momento del pedido',
    tax_amount DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Impuesto del item',
    line_total DECIMAL(12,2) NOT NULL DEFAULT 0.00 COMMENT 'Total de la linea',
    notes VARCHAR(255) NULL COMMENT 'Notas (ej: sin cebolla)',
    assigned_guest_id BIGINT NULL COMMENT 'Huesped asignado (split bill)',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_orderitem_order FOREIGN KEY (order_id) REFERENCES restaurant_orders(id),
    CONSTRAINT fk_orderitem_product FOREIGN KEY (product_id) REFERENCES restaurant_products(id),
    CONSTRAINT fk_orderitem_guest FOREIGN KEY (assigned_guest_id) REFERENCES guests(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;