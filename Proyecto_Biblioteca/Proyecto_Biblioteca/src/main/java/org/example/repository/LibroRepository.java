package org.example.repository;

import org.example.conexion.Conexion;
import org.example.model.Libro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroRepository implements ILibroRepository {

    @Override
    public boolean save(Libro libro) {
        String sql = "INSERT INTO libros(isbn, titulo, autor, editorial, anio, ejemplares, disponibles) VALUES(?,?,?,?,?,?,?)";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, libro.getIsbn());
            stmt.setString(2, libro.getTitulo());
            stmt.setString(3, libro.getAutor());
            stmt.setString(4, libro.getEditorial());
            stmt.setInt(5, libro.getAnio());
            stmt.setInt(6, libro.getEjemplares());
            stmt.setInt(7, libro.getDisponibles());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar libro: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Libro> findAll() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearLibro(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar libros: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Libro findById(String isbn) {
        String sql = "SELECT * FROM libros WHERE isbn = ?";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, isbn);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearLibro(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar libro por ISBN: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Libro libro) {
        String sql = "UPDATE libros SET titulo=?, autor=?, editorial=?, anio=?, ejemplares=?, disponibles=? WHERE isbn=?";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, libro.getTitulo());
            stmt.setString(2, libro.getAutor());
            stmt.setString(3, libro.getEditorial());
            stmt.setInt(4, libro.getAnio());
            stmt.setInt(5, libro.getEjemplares());
            stmt.setInt(6, libro.getDisponibles());
            stmt.setString(7, libro.getIsbn());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar libro: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(String isbn) {
        String sql = "DELETE FROM libros WHERE isbn = ?";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, isbn);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar libro: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Libro> findByTitulo(String titulo) {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros WHERE titulo LIKE ?";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + titulo + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearLibro(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar libros por título: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public List<Libro> findByAutor(String autor) {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros WHERE autor LIKE ?";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + autor + "%");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearLibro(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar libros por autor: " + e.getMessage());
        }

        return lista;
    }

    private Libro mapearLibro(ResultSet rs) throws SQLException {
        Libro libro = new Libro();
        libro.setIsbn(rs.getString("isbn"));
        libro.setTitulo(rs.getString("titulo"));
        libro.setAutor(rs.getString("autor"));
        libro.setEditorial(rs.getString("editorial"));
        libro.setAnio(rs.getInt("anio"));
        libro.setEjemplares(rs.getInt("ejemplares"));
        libro.setDisponibles(rs.getInt("disponibles"));
        return libro;
    }
}