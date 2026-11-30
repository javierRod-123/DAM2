SET NAMES utf8mb4;
SET time_zone = '+00:00';
SET FOREIGN_KEY_CHECKS = 0;

CREATE DATABASE IF NOT EXISTS `empresa`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE `empresa`;

DROP TABLE IF EXISTS `empleados`;
DROP TABLE IF EXISTS `departamentos`;

CREATE TABLE `departamentos` (
  `dept_no` TINYINT(2) NOT NULL PRIMARY KEY,
  `dnombre` VARCHAR(15) DEFAULT NULL,
  `loc`     VARCHAR(15) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `departamentos` (`dept_no`, `dnombre`, `loc`) VALUES
  (10, 'CONTABILIDAD', 'SEVILLA'),
  (20, 'INVESTIGACIÓN', 'MADRID'),
  (30, 'VENTAS', 'BARCELONA'),
  (40, 'PRODUCCIÓN', 'BILBAO');

CREATE TABLE `empleados` (
  `emp_no`    SMALLINT(4) NOT NULL PRIMARY KEY,
  `apellido`  VARCHAR(10) DEFAULT NULL,
  `oficio`    VARCHAR(10) DEFAULT NULL,
  `dir`       SMALLINT(4) DEFAULT NULL,
  `fecha_alt` DATE DEFAULT NULL,
  `salario`   FLOAT(6,2) DEFAULT NULL,
  `comision`  FLOAT(6,2) DEFAULT NULL,
  `dept_no`   TINYINT(2) NOT NULL,
  CONSTRAINT `FK_DEP` FOREIGN KEY (`dept_no`) REFERENCES `departamentos` (`dept_no`),
  CONSTRAINT `FK_DIR` FOREIGN KEY (`dir`) REFERENCES `empleados` (`emp_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `empleados` (`emp_no`, `apellido`, `oficio`, `dir`, `fecha_alt`, `salario`, `comision`, `dept_no`) VALUES
  (7839, 'REY',       'PRESIDENTE', NULL, '1991-11-17', 4100, NULL, 10),
  (7566, 'JIMÉNEZ',   'DIRECTOR',   7839, '1991-04-02', 2900, NULL, 20),
  (7698, 'NEGRO',     'DIRECTOR',   7839, '1991-05-01', 3005, NULL, 30),
  (7782, 'CEREZO',    'DIRECTOR',   7839, '1991-06-09', 2885, NULL, 10),
  (7934, 'MUÑOZ',     'EMPLEADO',   7782, '1992-01-23', 1690, NULL, 10),
  (7902, 'FERNÁNDEZ', 'ANALISTA',   7566, '1991-12-03', 3000, NULL, 20),
  (7788, 'GIL',       'ANALISTA',   7566, '1991-11-09', 3000, NULL, 20),
  (7369, 'SÁNCHEZ',   'EMPLEADO',   7902, '1990-12-17', 1040, NULL, 20),
  (7499, 'ARROYO',    'VENDEDOR',   7698, '1990-02-20', 1500, 390,  30),
  (7521, 'SALA',      'VENDEDOR',   7698, '1991-02-22', 1625, 650,  30),
  (7654, 'MARTÍN',    'VENDEDOR',   7698, '1991-09-29', 1600, 1020, 30),
  (7844, 'TOVAR',     'VENDEDOR',   7698, '1991-09-08', 1350, 0,    30),
  (7876, 'ALONSO',    'EMPLEADO',   7788, '1991-09-23', 1430, NULL, 20),
  (7900, 'JIMENO',    'EMPLEADO',   7698, '1991-12-03', 1335, NULL, 30);

SET FOREIGN_KEY_CHECKS = 1;
COMMIT;