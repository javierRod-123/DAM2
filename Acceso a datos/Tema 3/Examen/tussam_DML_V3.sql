-- ==========================================
-- SCRIPT DML: tussam_DML.sql
-- Todos los datos sin espacios para usar scanner.next()
-- ==========================================
USE tussam_db;

INSERT INTO linea (codigo, nombre, precio_billete) VALUES
('C1', 'Circular_Exterior', 1.40),
('L32', 'Poligono_Sur', 1.40),
('EA', 'Especial_Aeropuerto', 4.00),
('LN', 'Prado_Pino_Montano', 1.40);

INSERT INTO autobus (matricula, modelo, capacidad, estado) VALUES
('1234KLM', 'Mercedes_Citaro', 105, 'Activo'),
('5678MNP', 'MAN_Lions_City', 85, 'Activo'),
('9012QRS', 'Solaris_Urbino', 110, 'Activo'),
('3456TUV', 'Mercedes_Citaro', 105, 'Taller');

INSERT INTO asignacion (id_autobus, id_linea, fecha_servicio, turno) VALUES
(1, 1, '2026-12-13', 'Manana'),
(2, 1, '2026-12-13', 'Tarde'),
(3, 3, '2026-12-13', 'Manana'),
(1, 2, '2026-12-14', 'Tarde');
