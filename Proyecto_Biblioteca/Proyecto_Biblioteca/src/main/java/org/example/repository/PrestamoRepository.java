package org.example.repository;

import org.example.conexion.Conexion;
import org.example.model.Libro;
import org.example.model.Prestamo;
import org.example.model.Socio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrestamoRepository implements IPrestamoRepository {

    @Override
    public boolean save(Prestamo prestamo) {
        String sql = "INSERT INTO prestamos(socio_id, libro_isbn, fecha_prestamo, fecha_devolucion, fecha_limite) VALUES(?,?,?,?,?)";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, prestamo.getSocio().getId());
            stmt.setString(2, prestamo.getLibro().getIsbn());
            stmt.setDate(3, Date.valueOf(prestamo.getFecha_prestamo()));

            if (prestamo.getFecha_devolucion() != null) {
                stmt.setDate(4, Date.valueOf(prestamo.getFecha_devolucion()));
            } else {
                stmt.setNull(4, Types.DATE);
            }

            stmt.setDate(5, Date.valueOf(prestamo.getFecha_limite()));

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al guardar préstamo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Prestamo> findAll() {
        List<Prestamo> lista = new ArrayList<>();
        String sql = "SELECT * FROM prestamos";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearPrestamoBasico(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar préstamos: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public Prestamo findById(int id) {
        String sql = "SELECT * FROM prestamos WHERE id = ?";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearPrestamoBasico(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar préstamo por id: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Prestamo prestamo) {
        String sql = "UPDATE prestamos SET fecha_devolucion=? WHERE id=?";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (prestamo.getFecha_devolucion() != null) {
                stmt.setDate(1, Date.valueOf(prestamo.getFecha_devolucion()));
            } else {
                stmt.setNull(1, Types.DATE);
            }

            stmt.setInt(2, prestamo.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar préstamo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM prestamos WHERE id=?";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar préstamo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Prestamo> findPrestamosActivos() {
        List<Prestamo> lista = new ArrayList<>();
        String sql = """
                SELECT *
                FROM prestamos
                WHERE fecha_devolucion IS NULL
                ORDER BY fecha_prestamo DESC
                """;
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearPrestamoBasico(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar préstamos activos: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public List<Prestamo> findHistorialBySocioId(int socioId) {
        List<Prestamo> lista = new ArrayList<>();
        String sql = """
                SELECT *
                FROM prestamos
                WHERE socio_id = ?
                ORDER BY fecha_prestamo DESC
                """;
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, socioId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearPrestamoBasico(rs));
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar historial del socio: " + e.getMessage());
        }

        return lista;
    }

    private Prestamo mapearPrestamoBasico(ResultSet rs) throws SQLException {
        Prestamo p = new Prestamo();
        p.setId(rs.getInt("id"));
        p.setFecha_prestamo(rs.getDate("fecha_prestamo").toLocalDate());
        p.setFecha_limite(rs.getDate("fecha_limite").toLocalDate());

        Date fechaDevolucion = rs.getDate("fecha_devolucion");
        if (fechaDevolucion != null) {
            p.setFecha_devolucion(fechaDevolucion.toLocalDate());
        }

        String isbn = rs.getString("libro_isbn");
        int socioId = rs.getInt("socio_id");

        Libro libro = new Libro();
        libro.setIsbn(isbn);

        Socio socio = new Socio();
        socio.setId(socioId);

        p.setLibro(libro);
        p.setSocio(socio);

        return p;
    }
}