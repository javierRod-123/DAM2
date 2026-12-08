-- Inserción de datos iniciales

USE `taller`;

-- Datos de clientes
INSERT INTO cliente (nombre, telefono, correo)
VALUES
('Juan Pérez', '555-1234', 'juan.perez@example.com'),
('María López', '555-5678', 'maria.lopez@example.com'),
('Carlos Gómez', '555-9012', 'carlos.gomez@example.com');

-- Datos de vehículos
INSERT INTO vehiculo (placa, marca, modelo, id_cliente)
VALUES
('ABC123', 'Toyota', 'Corolla', 1),
('DEF456', 'Honda', 'Civic', 2),
('GHI789', 'Ford', 'Fiesta', 3),
('JKL012', 'Chevrolet', 'Spark', 1);

-- Datos de reparaciones
INSERT INTO reparacion (tipo, descripcion, estado, fecha, id_vehiculo)
VALUES
('Cambio de aceite', 'Cambio de aceite completo', 'Pendiente', '2025-01-20', 1),
('Revisión de frenos', 'Cambio de pastillas de freno', 'Pendiente', '2025-01-22', 2),
('Cambio de batería', 'Reemplazo de batería agotada', 'Finalizado', '2025-01-15', 3),
('Alineación y balanceo', 'Servicio completo de ruedas', 'Pendiente', '2025-01-23', 1);

-- Nuevas reparaciones para garantizar que haya tipos con más de una reparación
INSERT INTO reparacion (tipo, descripcion, estado, fecha, id_vehiculo)
VALUES
('Cambio de aceite', 'Cambio de aceite para mantenimiento', 'Pendiente', '2025-01-10', 2),
('Cambio de aceite', 'Cambio de aceite regular', 'Finalizado', '2025-01-15', 3),
('Revisión de frenos', 'Revisión completa de frenos', 'Pendiente', '2025-01-20', 1),
('Cambio de batería', 'Reemplazo por batería de mayor capacidad', 'Pendiente', '2025-01-12', 2),
('Cambio de batería', 'Revisión y reemplazo de batería', 'Finalizado', '2025-01-18', 1),
('Alineación y balanceo', 'Ajuste completo de ruedas', 'Finalizado', '2025-01-19', 3),
('Alineación y balanceo', 'Balanceo de ruedas traseras', 'Pendiente', '2025-01-21', 4),
('Cambio de pastillas de freno', 'Reemplazo de pastillas delanteras', 'Pendiente', '2025-01-22', 4),
('Cambio de pastillas de freno', 'Revisión y reemplazo de pastillas', 'Finalizado', '2025-01-23', 3);