package org.example.repository;

import org.example.conexion.Conexion;
import org.example.model.Socio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SocioRepository implements IsocioRepository{

    public boolean save(Socio socio) {
        String sql = "INSERT INTO socios(nombre, email, telefono, direccion, fecha_registro, estado) VALUES(?,?,?,?,?,?)";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, socio.getNombre());
            stmt.setString(2, socio.getEmail());
            stmt.setString(3, socio.getTelefono());
            stmt.setString(4, socio.getDireccion());
            stmt.setDate(5, Date.valueOf(socio.getFechaRegistro()));
            stmt.setString(6, socio.getEstado());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al guardar socio: " + e.getMessage());
            return false;
        }
    }

    public List<Socio> findAll() {
        List<Socio> lista = new ArrayList<>();
        String sql = "SELECT * FROM socios";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearSocio(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar socios: " + e.getMessage());
        }

        return lista;
    }

    public Socio findById(int id) {
        String sql = "SELECT * FROM socios WHERE id = ?";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearSocio(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar socio por id: " + e.getMessage());
        }

        return null;
    }

    public boolean update(Socio socio) {
        String sql = "UPDATE socios SET nombre=?, email=?, telefono=?, direccion=?, estado=? WHERE id=?";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, socio.getNombre());
            stmt.setString(2, socio.getEmail());
            stmt.setString(3, socio.getTelefono());
            stmt.setString(4, socio.getDireccion());
            stmt.setString(5, socio.getEstado());
            stmt.setInt(6, socio.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar socio: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM socios WHERE id = ?";
        Connection conn = Conexion.getConexion();

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar socio: " + e.getMessage());
            return false;
        }
    }

    private Socio mapearSocio(ResultSet rs) throws SQLException {
        Socio socio = new Socio();
        socio.setId(rs.getInt("id"));
        socio.setNombre(rs.getString("nombre"));
        socio.setEmail(rs.getString("email"));
        socio.setTelefono(rs.getString("telefono"));
        socio.setDireccion(rs.getString("direccion"));

        Date fecha = rs.getDate("fecha_registro");
        if (fecha != null) {
            socio.setFechaRegistro(fecha.toLocalDate());
        }

        socio.setEstado(rs.getString("estado"));
        return socio;
    }
}