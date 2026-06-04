package com.dam.jdbc.app;

import com.dam.jdbc.dao.ConexionBD;
import com.dam.jdbc.dao.LibroDAO;
import com.dam.jdbc.dao.PrestamoDAO;
import com.dam.jdbc.modelo.Libro;
import com.dam.jdbc.modelo.Usuario;
import com.dam.jdbc.dao.UsuarioDAO;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibroDAO libroDAO = new LibroDAO();
        PrestamoDAO prestamoDAO = new PrestamoDAO();
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        int opcion = -1;

        try {

            if (ConexionBD.getInstancia().getConnection() != null) {
                System.out.println("Conexión a la base de datos establecida correctamente.");
            }

            while (opcion != 10) {
                System.out.println("==== MENU BIBLIOTECA ====");
                System.out.println("1. Listar libros");
                System.out.println("2. Insertar libro");
                System.out.println("3. Actualizar disponibilidad");
                System.out.println("4. Eliminar libro");
                System.out.println("5. Ver préstamos (usuario, libro, fecha)");
                System.out.println("6. Listar usuarios");
                System.out.println("7. Insertar préstamo");
                System.out.println("8. Insertar usuario");
                System.out.println("9. Eliminar usuario");
                System.out.println("10. Salir");
                System.out.print("Opcion: ");
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1:
                        List<Libro> libros = libroDAO.obtenerTodos();
                        for (Libro l : libros) {
                            System.out.println(l);
                        }
                        break;
                    case 2:
                        System.out.print("Titulo: ");
                        String titulo = sc.nextLine();
                        System.out.print("Autor: ");
                        String autor = sc.nextLine();
                        System.out.print("Disponible (true/false): ");
                        boolean disp = Boolean.parseBoolean(sc.nextLine());
                        Libro nuevo = new Libro(titulo, autor, disp);
                        libroDAO.insertar(nuevo);
                        System.out.println("Libro insertado.");
                        break;
                    case 3:
                        System.out.print("ID del libro: ");
                        int idAct = Integer.parseInt(sc.nextLine());
                        System.out.print("Disponible (true/false): ");
                        boolean nuevaDisp = Boolean.parseBoolean(sc.nextLine());
                        libroDAO.actualizarDisponibilidad(idAct, nuevaDisp);
                        System.out.println("Disponibilidad actualizada.");
                        break;
                    case 4:
                        System.out.print("ID del libro a eliminar: ");
                        int idDel = Integer.parseInt(sc.nextLine());
                        libroDAO.eliminar(idDel);
                        System.out.println("Libro eliminado.");
                        break;
                    case 5:
                        prestamoDAO.listarPrestamos();
                        break;
                    case 6:
                        List<Usuario> usuarios = usuarioDAO.obtenerTodos();
                        for (Usuario u : usuarios) {
                            System.out.println(u);
                        }
                        break;
                    case 7:
                        System.out.print("ID usuario: ");
                        int idUsuario = Integer.parseInt(sc.nextLine());
                        System.out.print("ID libro: ");
                        int idLibro = Integer.parseInt(sc.nextLine());
                        java.sql.Date fecha = new java.sql.Date(System.currentTimeMillis());
                        prestamoDAO.insertarPrestamo(idUsuario, idLibro, fecha);
                        break;
                    case 8:
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine().trim();
                        System.out.print("Email: ");
                        String email = sc.nextLine().trim();

                        if (nombre.isEmpty() || email.isEmpty()) {
                            System.out.println("El nombre y el email no pueden estar vacíos.");
                        } else {
                            Usuario nuevoUsuario = new Usuario(0, nombre, email);
                            usuarioDAO.insertar(nuevoUsuario);
                            System.out.println("Usuario insertado.");
                        }
                        break;
                    case 9:
                        System.out.print("ID del usuario a eliminar: ");
                        int idUsuarioDel = Integer.parseInt(sc.nextLine());
                        usuarioDAO.eliminar(idUsuarioDel);
                        System.out.println("Usuario eliminado.");
                        break;
                    case 10:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opcion no valida.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error de BD: " + e.getMessage());
        } finally {
            try {
                ConexionBD.getInstancia().getConnection().close();
            } catch (SQLException e) {
                System.out.println("Excepcion lanzada al cerrar la conexion de la App");
            }
        }
    }
}