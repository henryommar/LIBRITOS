-- Base de datos del sistema LIBRITOS (MySQL)
-- Ejecutar completo en MySQL Workbench / phpMyAdmin / consola

DROP DATABASE IF EXISTS libritos;
CREATE DATABASE libritos CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE libritos;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(50) NOT NULL UNIQUE,
    clave VARCHAR(64) NOT NULL
);

CREATE TABLE socios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dni CHAR(8) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(15),
    direccion VARCHAR(120),
    estado VARCHAR(10) NOT NULL DEFAULT 'Activo'
);

-- Cada fila es un ejemplar
CREATE TABLE libros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(10) NOT NULL UNIQUE,
    titulo VARCHAR(120) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    categoria VARCHAR(40) NOT NULL,
    ejemplar INT NOT NULL DEFAULT 1,
    estado VARCHAR(12) NOT NULL DEFAULT 'Disponible'
);

CREATE TABLE prestamos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    socio_id INT NOT NULL,
    libro_id INT NOT NULL,
    fecha_prestamo DATE NOT NULL,
    fecha_limite DATE NOT NULL,
    fecha_devolucion DATE NULL,
    FOREIGN KEY (socio_id) REFERENCES socios(id),
    FOREIGN KEY (libro_id) REFERENCES libros(id)
);

-- ===== Datos de prueba =====

-- Usuario: admin / Clave: admin123
INSERT INTO usuarios (usuario, clave) VALUES ('admin', SHA2('admin123', 256));

INSERT INTO socios (dni, nombre, telefono, direccion) VALUES
('45872316', 'Ana Quispe Rojas',  '964123456', 'Jr. Lima 120'),
('70123456', 'Luis Ramos Peña',   '951234567', 'Av. Junín 455'),
('41235678', 'María Soto Vega',   '987345678', 'Jr. Cusco 88'),
('73456789', 'Carlos Meza León',  '912456789', 'Psje. Los Andes 12'),
('46789012', 'Rosa Canchari',     '935567890', 'Av. Grau 300');

INSERT INTO libros (codigo, titulo, autor, categoria, ejemplar, estado) VALUES
('LB-001', 'El Principito',            'A. de Saint-Exupéry',       'Novela',    1, 'Disponible'),
('LB-002', 'El Principito',            'A. de Saint-Exupéry',       'Novela',    2, 'Prestado'),
('LB-003', 'Paco Yunque',              'C. Vallejo',                'Cuento',    1, 'Disponible'),
('LB-004', 'Los ríos profundos',       'J. M. Arguedas',            'Novela',    1, 'Disponible'),
('LB-005', 'Cien años de soledad',     'G. García Márquez',         'Novela',    1, 'Prestado'),
('LB-006', 'La ciudad y los perros',   'M. Vargas Llosa',           'Novela',    1, 'Disponible'),
('LB-007', 'Aves sin nido',            'Clorinda Matto de Turner',  'Novela',    1, 'Disponible'),
('LB-008', 'Don Quijote de la Mancha', 'M. de Cervantes',           'Clásico',   1, 'Prestado'),
('LB-009', 'Tradiciones peruanas',     'Ricardo Palma',             'Tradición', 1, 'Disponible'),
('LB-010', 'Matemática básica',        'Varios autores',            'Educativo', 1, 'Disponible');

-- Préstamos sin devolver (el de Luis está vencido => "Moroso")
INSERT INTO prestamos (socio_id, libro_id, fecha_prestamo, fecha_limite, fecha_devolucion) VALUES
(2, 2, CURDATE() - INTERVAL 10 DAY, CURDATE() - INTERVAL 3 DAY, NULL),
(1, 5, CURDATE() - INTERVAL 3 DAY,  CURDATE() + INTERVAL 4 DAY, NULL),
(3, 8, CURDATE() - INTERVAL 5 DAY,  CURDATE() + INTERVAL 2 DAY, NULL);

-- Préstamos ya devueltos (para el historial y los reportes)
INSERT INTO prestamos (socio_id, libro_id, fecha_prestamo, fecha_limite, fecha_devolucion) VALUES
(1, 1, CURDATE() - INTERVAL 20 DAY, CURDATE() - INTERVAL 13 DAY, CURDATE() - INTERVAL 14 DAY),
(4, 1, CURDATE() - INTERVAL 8 DAY,  CURDATE() - INTERVAL 1 DAY,  CURDATE() - INTERVAL 2 DAY),
(5, 3, CURDATE() - INTERVAL 9 DAY,  CURDATE() - INTERVAL 2 DAY,  CURDATE() - INTERVAL 3 DAY),
(1, 3, CURDATE() - INTERVAL 6 DAY,  CURDATE() + INTERVAL 1 DAY,  CURDATE() - INTERVAL 5 DAY),
(4, 4, CURDATE() - INTERVAL 7 DAY,  CURDATE(),                   CURDATE() - INTERVAL 1 DAY),
(3, 1, CURDATE() - INTERVAL 15 DAY, CURDATE() - INTERVAL 8 DAY,  CURDATE() - INTERVAL 9 DAY),
(5, 1, CURDATE() - INTERVAL 4 DAY,  CURDATE() + INTERVAL 3 DAY,  CURDATE() - INTERVAL 2 DAY),
(2, 3, CURDATE() - INTERVAL 25 DAY, CURDATE() - INTERVAL 18 DAY, CURDATE() - INTERVAL 17 DAY),
(3, 6, CURDATE() - INTERVAL 12 DAY, CURDATE() - INTERVAL 5 DAY,  CURDATE() - INTERVAL 6 DAY),
(5, 9, CURDATE() - INTERVAL 11 DAY, CURDATE() - INTERVAL 4 DAY,  CURDATE() - INTERVAL 5 DAY);
