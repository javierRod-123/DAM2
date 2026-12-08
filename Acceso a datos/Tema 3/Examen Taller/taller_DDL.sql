CREATE USER IF NOT EXISTS 'taller_user'@'%' IDENTIFIED BY 'taller_pass';
ALTER USER 'taller_user'@'%' IDENTIFIED BY 'empresa';

CREATE DATABASE IF NOT EXISTS `taller`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE `taller`;

GRANT ALL PRIVILEGES ON `taller`.* TO 'taller_user'@'%';
FLUSH PRIVILEGES;


-- Creación de las tablas
CREATE TABLE cliente (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(15),
    correo VARCHAR(100)
);

CREATE TABLE vehiculo (
    id_vehiculo INT AUTO_INCREMENT PRIMARY KEY,
    placa VARCHAR(10) UNIQUE NOT NULL,
    marca VARCHAR(50),
    modelo VARCHAR(50),
    id_cliente INT NOT NULL,
    FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente)
);

CREATE TABLE reparacion (
    id_reparacion INT AUTO_INCREMENT PRIMARY KEY,
    tipo VARCHAR(100) NOT NULL,
    descripcion TEXT,
    estado VARCHAR(20) DEFAULT 'Pendiente',
    fecha DATE NOT NULL,
    id_vehiculo INT NOT NULL,
    FOREIGN KEY (id_vehiculo) REFERENCES vehiculo(id_vehiculo)
);