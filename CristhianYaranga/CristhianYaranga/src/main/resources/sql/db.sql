-- Crear tabla customer
CREATE TABLE IF NOT EXISTS customer (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    dni VARCHAR(20) NOT NULL,
    cellphone VARCHAR(20) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    state VARCHAR(1) NOT NULL DEFAULT 'A',
    created_at DATETIME,
    updated_at DATETIME,
    deleted_at DATETIME,
    restored_at DATETIME
);

-- Insertar datos de ejemplo
INSERT INTO customer (dni, cellphone, first_name, last_name, state, created_at) VALUES 
('74564578', '987654321', 'Luis', 'Lopez', 'A', NOW()),
('87654321', '912345678', 'María', 'Garcia', 'A', NOW()),
('45678912', '999888777', 'Carlos', 'Ramirez', 'A', NOW());

-- Ver datos
SELECT * FROM customer;