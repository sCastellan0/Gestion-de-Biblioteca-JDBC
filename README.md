# 📚 Práctica JDBC: Sistema de Gestión de Biblioteca

Este proyecto consiste en una aplicación de consola interactiva desarrollada en **Java** que utiliza la API **JDBC (Java Database Connectivity)** para interactuar con un servidor de bases de datos **MySQL**. El sistema permite administrar de forma completa un flujo de biblioteca mediante la gestión de libros, usuarios y el registro transaccional de préstamos.

La aplicación implementa una arquitectura limpia basada en la separación de responsabilidades y buenas prácticas de seguridad contra vulnerabilidades.

---

## 🛠️ Tecnologías y Requisitos

* **Lenguaje:** Java JDK 8 o superior.
* **Gestor de Dependencias:** Proyecto estructurado con arquitectura Maven[cite: 1].
* **Base de Datos:** MySQL Server (Credenciales configuradas: usuario `root` y contraseña `root`).
* **Driver Conector:** `mysql-connector-j`.

---

## 🏗️ Arquitectura y Patrones de Diseño

El diseño de la aplicación está desacoplado de la interfaz de usuario utilizando estándares profesionales de persistencia:

1. **Patrón DAO (Data Access Object):** Centraliza y encapsula toda la lógica de acceso y manipulación de datos en clases controladoras dedicadas (`LibroDAO`, `UsuarioDAO`, `PrestamoDAO`).
2. **Patrón Singleton:** Implementado estrictamente en la clase `ConexionBD` para garantizar que exista una única instancia activa de la conexión a la base de datos en toda la aplicación, optimizando los recursos del sistema.
3. **Seguridad (PreparedStatement):** Mitigación de ataques de **Inyección SQL** mediante el uso exhaustivo de consultas parametrizadas al procesar argumentos variables del usuario.
4. **Manejo de Transacciones (Propiedades ACID):** En la inserción de préstamos (`PrestamoDAO`), se desactiva el *auto-commit* para agrupar operaciones de manera atómica. Ante cualquier fallo en el proceso, se ejecuta un `rollback` de seguridad para mantener la consistencia en la base de datos.

---
### Estructura de Carpetas del Proyecto
```text
jdbc-biblioteca/
└── src/
    └── com/
        └── dam/
            └── jdbc/
                ├── app/
                │   └── Main.java                 # Interfaz de consola y ciclo del menú
                ├── dao/
                │   ├── ConexionBD.java           # Singleton de conexión MySQL
                │   ├── LibroDAO.java             # Operaciones CRUD sobre la tabla 'libros'
                │   ├── UsuarioDAO.java           # Operaciones CRUD sobre la tabla 'usuarios'
                │   └── PrestamoDAO.java          # Consultas estructuradas y transaccionales
                └── modelo/
                    ├── Libro.java                # Clase POJO (Modelo de la entidad Libro)
                    └── Usuario.java              # Clase POJO (Modelo de la entidad Usuario)


 ⚙️ Estructura de la Base de Datos (SQL)

Para que el proyecto interactúe correctamente con las consultas implementadas en las clases DAO, la base de datos debe llamarse `biblioteca` y contar con el siguiente esquema relacional de tablas[cite: 1]:


CREATE DATABASE IF NOT EXISTS biblioteca;
USE biblioteca;

-- 1. Tabla de Libros
CREATE TABLE libros (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    disponible BOOLEAN NOT NULL DEFAULT TRUE
);

-- 2. Tabla de Usuarios
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);

-- 3. Tabla de Préstamos (Relación Muchos a Muchos)
CREATE TABLE prestamos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    id_libro INT NOT NULL,
    fecha_prestamo DATE NOT NULL,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (id_libro) REFERENCES libros(id) ON DELETE CASCADE
);
