-- Creación de la base de datos para SmartProcure (XAMPP MySQL)
CREATE DATABASE IF NOT EXISTS smartprocure
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE smartprocure;

-- Tabla principal de proveedores
CREATE TABLE IF NOT EXISTS proveedor (
    id INT AUTO_INCREMENT PRIMARY KEY,
    razon_social VARCHAR(100) NOT NULL,
    nit VARCHAR(20) NOT NULL UNIQUE,
    estado VARCHAR(20) NOT NULL
);

-- Tres proveedores de ejemplo
INSERT INTO proveedor (razon_social, nit, estado) VALUES
    ('Suministros Industriales del Valle S.A.S.', '900123456-1', 'ACTIVO'),
    ('Tecnología y Redes de Colombia Ltda.', '800987654-3', 'ACTIVO'),
    ('Papelería y Logística Andina S.A.', '901456789-7', 'INACTIVO');
