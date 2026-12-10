CREATE DATABASE IF NOT EXISTS centro_deportivo;
USE centro_deportivo;

CREATE TABLE socio (
    id_socio INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE
);

CREATE TABLE actividad (
    id_actividad INT AUTO_INCREMENT PRIMARY KEY,
    nombre_actividad VARCHAR(50) NOT NULL,
    sala VARCHAR(20),
    monitor VARCHAR(100)
);

CREATE TABLE inscripcion (
    id_inscripcion INT AUTO_INCREMENT PRIMARY KEY,
    id_socio INT,
    id_actividad INT,
    fecha_inscripcion DATE,
    cuota_mensual DECIMAL(5,2),
    FOREIGN KEY (id_socio) REFERENCES socio(id_socio),
    FOREIGN KEY (id_actividad) REFERENCES actividad(id_actividad)
);