CREATE DATABASE IF NOT EXISTS biblioteca;
USE biblioteca;

DROP TABLE IF EXISTS prestamos;
DROP TABLE IF EXISTS libros;
DROP TABLE IF EXISTS usuarios;

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    email VARCHAR(50) UNIQUE
);

CREATE TABLE IF NOT EXISTS libros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    autor VARCHAR(50),
    disponible BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS prestamos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT,
    id_libro INT,
    fecha_prestamo DATE DEFAULT (CURRENT_DATE),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id),
    FOREIGN KEY (id_libro) REFERENCES libros(id)
);

-- Insertar usuarios
INSERT INTO usuarios (nombre, email) VALUES
('Ana Torres', 'ana.torres@example.com'),
('Carlos Díaz', 'carlos.díaz@example.com'),
('Lucía Gómez', 'lucía.gómez@example.com'),
('Miguel López', 'miguel.lópez@example.com'),
('Sara Pérez', 'sara.pérez@example.com'),
('Javier Martín', 'javier.martín@example.com'),
('Laura Romero', 'laura.romero@example.com'),
('Pablo Sánchez', 'pablo.sánchez@example.com'),
('María Fernández', 'maría.fernández@example.com'),
('David Ruiz', 'david.ruiz@example.com');

-- Insertar libros
INSERT INTO libros (titulo, autor) VALUES
('Libro 1', 'Agatha Christie'),
('Libro 2', 'J.K. Rowling'),
('Libro 3', 'Gabriel García Márquez'),
('Libro 4', 'Mark Twain'),
('Libro 5', 'Agatha Christie'),
('Libro 6', 'George Orwell'),
('Libro 7', 'Isabel Allende'),
('Libro 8', 'J.K. Rowling'),
('Libro 9', 'Haruki Murakami'),
('Libro 10', 'Jane Austen'),
('Libro 11', 'Gabriel García Márquez'),
('Libro 12', 'Ernest Hemingway'),
('Libro 13', 'Stephen King'),
('Libro 14', 'Agatha Christie'),
('Libro 15', 'Isabel Allende'),
('Libro 16', 'Ernest Hemingway'),
('Libro 17', 'J.K. Rowling'),
('Libro 18', 'Agatha Christie'),
('Libro 19', 'J.K. Rowling'),
('Libro 20', 'Ernest Hemingway'),
('Libro 21', 'Mark Twain'),
('Libro 22', 'George Orwell'),
('Libro 23', 'Haruki Murakami'),
('Libro 24', 'George Orwell'),
('Libro 25', 'Isabel Allende'),
('Libro 26', 'Isabel Allende'),
('Libro 27', 'Mark Twain'),
('Libro 28', 'J.K. Rowling'),
('Libro 29', 'George Orwell'),
('Libro 30', 'Gabriel García Márquez'),
('Libro 31', 'J.K. Rowling'),
('Libro 32', 'Ernest Hemingway'),
('Libro 33', 'Agatha Christie'),
('Libro 34', 'Stephen King'),
('Libro 35', 'Stephen King'),
('Libro 36', 'Ernest Hemingway'),
('Libro 37', 'Stephen King'),
('Libro 38', 'George Orwell'),
('Libro 39', 'Mark Twain'),
('Libro 40', 'Agatha Christie'),
('Libro 41', 'Ernest Hemingway'),
('Libro 42', 'Agatha Christie'),
('Libro 43', 'Ernest Hemingway'),
('Libro 44', 'Ernest Hemingway'),
('Libro 45', 'Mark Twain'),
('Libro 46', 'Gabriel García Márquez'),
('Libro 47', 'Isabel Allende'),
('Libro 48', 'J.K. Rowling'),
('Libro 49', 'Mark Twain'),
('Libro 50', 'Stephen King');

-- Insertar préstamos
INSERT INTO prestamos (id_usuario, id_libro, fecha_prestamo) VALUES
(4, 8, '2025-09-26'),
(8, 2, '2025-10-13'),
(4, 22, '2025-09-02'),
(7, 14, '2025-09-21'),
(8, 35, '2025-10-05'),
(3, 3, '2025-10-03'),
(6, 10, '2025-09-04'),
(5, 6, '2025-09-08'),
(7, 33, '2025-10-12'),
(4, 17, '2025-08-24'),
(4, 24, '2025-09-14'),
(7, 26, '2025-10-06'),
(10, 17, '2025-09-16'),
(9, 41, '2025-10-16'),
(6, 3, '2025-08-27'),
(8, 24, '2025-09-07'),
(9, 15, '2025-10-01'),
(5, 10, '2025-09-13'),
(2, 1, '2025-09-12'),
(3, 32, '2025-09-15');
