-- Insertar usuarios
INSERT INTO usuario (nombre, correo, password) VALUES ('Ana Torres', 'ana@mail.com', '1234');
INSERT INTO usuario (nombre, correo, password) VALUES ('Carlos Pérez', 'carlos@mail.com', 'abcd');

-- Insertar productos
INSERT INTO producto (nombre, precio, stock) VALUES ('Laptop Lenovo', 2500.00, 10);
INSERT INTO producto (nombre, precio, stock) VALUES ('Mouse Logitech', 120.50, 50);
INSERT INTO producto (nombre, precio, stock) VALUES ('Teclado Mecánico', 320.00, 20);

COMMIT;
