DROP DATABASE IF EXISTS ecoprint_db;
CREATE DATABASE ecoprint_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ecoprint_db;

CREATE USER IF NOT EXISTS 'alumno_java'@'localhost' IDENTIFIED BY 'CambiarEstaClave2026!';
GRANT ALL PRIVILEGES ON ecoprint_db.* TO 'alumno_java'@'localhost';
FLUSH PRIVILEGES;

CREATE TABLE cliente (
    codigo VARCHAR(8) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(120) NOT NULL,
    CONSTRAINT chk_cliente_codigo CHECK (codigo REGEXP '^CLI-[0-9]{4}$')
);

CREATE TABLE orden_impresion (
    codigo VARCHAR(8) PRIMARY KEY,
    descripcion VARCHAR(255) NOT NULL,
    cantidad_copias INT NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'Pendiente',
    codigo_cliente VARCHAR(8) NOT NULL,
    tipo_orden VARCHAR(15) NOT NULL,
    numero_paginas INT NULL,
    modalidad VARCHAR(20) NULL,
    tamano VARCHAR(5) NULL,
    acabado VARCHAR(20) NULL,
    CONSTRAINT fk_orden_cliente FOREIGN KEY (codigo_cliente) REFERENCES cliente(codigo),
    CONSTRAINT chk_orden_codigo CHECK (codigo REGEXP '^IMP-[0-9]{4}$'),
    CONSTRAINT chk_copias CHECK (cantidad_copias BETWEEN 1 AND 100),
    CONSTRAINT chk_estado CHECK (estado IN ('Pendiente', 'En proceso', 'Finalizada')),
    CONSTRAINT chk_tipo CHECK (tipo_orden IN ('DOCUMENTO', 'AFICHE'))
);

INSERT INTO cliente (codigo, nombre, correo) VALUES
('CLI-0001', 'Camila Rojas', 'camila.rojas@correo.cl'),
('CLI-0002', 'Matías Soto', 'matias.soto@empresa.cl'),
('CLI-0003', 'Valeria Muñoz', 'valeria.munoz@estudio.cl');

INSERT INTO orden_impresion (codigo, descripcion, cantidad_copias, estado, codigo_cliente, tipo_orden, numero_paginas, modalidad, tamano, acabado) VALUES
('IMP-0001', 'Informe técnico anual', 2, 'Pendiente', 'CLI-0001', 'DOCUMENTO', 10, 'color', NULL, NULL),
('IMP-0002', 'Afiche promocional feria', 3, 'En proceso', 'CLI-0002', 'AFICHE', NULL, NULL, 'A2', 'brillante'),
('IMP-0003', 'Manual de inducción', 5, 'Finalizada', 'CLI-0003', 'DOCUMENTO', 20, 'blanco y negro', NULL, NULL);