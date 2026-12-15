-- ==========================================
-- SCRIPT DDL: tussam_DDL.sql
-- ==========================================

CREATE USER IF NOT EXISTS 'tussam_user'@'%' IDENTIFIED BY 'tussam_pass';
ALTER USER 'tussam_user'@'%' IDENTIFIED BY 'tussam_user';

CREATE DATABASE IF NOT EXISTS `tussam_db`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

GRANT ALL PRIVILEGES ON `tussam_db`.* TO 'tussam_user'@'%';
FLUSH PRIVILEGES;

DROP TABLE IF EXISTS asignacion;
DROP TABLE IF EXISTS autobus;
DROP TABLE IF EXISTS linea;

CREATE TABLE linea (
    id_linea INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(10) UNIQUE NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    precio_billete DECIMAL(4,2) NOT NULL
);

CREATE TABLE autobus (
    id_autobus INT AUTO_INCREMENT PRIMARY KEY,
    matricula VARCHAR(10) UNIQUE NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    capacidad INT NOT NULL,
    estado VARCHAR(20) NOT NULL
);

CREATE TABLE asignacion (
    id_asignacion INT AUTO_INCREMENT PRIMARY KEY,
    id_autobus INT NOT NULL,
    id_linea INT NOT NULL,
    fecha_servicio DATE NOT NULL,
    turno VARCHAR(20) NOT NULL,
    CONSTRAINT fk_asig_bus FOREIGN KEY (id_autobus) REFERENCES autobus(id_autobus),
    CONSTRAINT fk_asig_linea FOREIGN KEY (id_linea) REFERENCES linea(id_linea)
);
