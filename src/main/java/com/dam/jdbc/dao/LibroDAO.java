package com.dam.jdbc.dao;

import com.dam.jdbc.modelo.Libro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {
    public List<Libro> obtenerTodos() throws SQLException {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";

        Connection con = ConexionBD.getInstancia().getConnection();
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Libro l = new Libro(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getBoolean("disponible")
                );
                lista.add(l);
            }
        }
        return lista;
    }

    public void insertar(Libro libro) throws SQLException {
        String sql = "INSERT INTO libros (titulo, autor, disponible) VALUES (?, ?, ?)";

        Connection con = ConexionBD.getInstancia().getConnection(); // No cerramos la conexión en los DAO
        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setBoolean(3, libro.isDisponible());
            ps.executeUpdate();
        }
    }
    public void actualizarDisponibilidad(int id, boolean disponible) throws SQLException {
        String sql = "UPDATE libros SET disponible = ? WHERE id = ?";
        Connection con = ConexionBD.getInstancia().getConnection();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBoolean(1, disponible);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM libros WHERE id = ?";
        Connection con = ConexionBD.getInstancia().getConnection();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

}
