package com.dam.jdbc.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PrestamoDAO {
    public void listarPrestamos() throws SQLException {
        String sql = "SELECT u.nombre, l.titulo, p.fecha_prestamo " +
                "FROM prestamos p " +
                "JOIN usuarios u ON p.id_usuario = u.id " +
                "JOIN libros l ON p.id_libro = l.id";

        Connection con = ConexionBD.getInstancia().getConnection();

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String titulo = rs.getString("titulo");
                java.sql.Date fecha = rs.getDate("fecha_prestamo");
                System.out.println(nombre + " - " + titulo + " - " + fecha);
            }
        }
    }
    public void insertarPrestamo(int idUsuario, int idLibro, java.sql.Date fecha) throws SQLException {
        String sql = "INSERT INTO prestamos (id_usuario, id_libro, fecha_prestamo) VALUES (?, ?, ?)";

        Connection con = ConexionBD.getInstancia().getConnection();
        boolean autoCommitOriginal = con.getAutoCommit();

        try {
            con.setAutoCommit(false); // empezamos transacción

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, idUsuario);
                ps.setInt(2, idLibro);
                ps.setDate(3, fecha);
                ps.executeUpdate();
            }

            con.commit();
            System.out.println("Préstamo insertado correctamente.");
        } catch (SQLException e) {
            con.rollback();         // algo falla, se deshace
            System.out.println("Error al insertar préstamo, se hace rollback: " + e.getMessage());
            throw e;
        } finally {
            con.setAutoCommit(autoCommitOriginal); // restaurar estado
        }
    }

}
