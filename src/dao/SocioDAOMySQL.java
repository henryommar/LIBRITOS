package dao;

import modelo.Socio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

public class SocioDAOMySQL implements SocioDAO {

    private Socio mapear(ResultSet rs) throws SQLException {
        return new Socio(rs.getInt("id"), rs.getString("dni"), rs.getString("nombre"),
                rs.getString("telefono"), rs.getString("direccion"), rs.getString("estado"));
    }

    // Marca como "Moroso" al socio con préstamos vencidos y "Activo" al resto
    @Override
    public void actualizarMorosos() {
        String sql = "UPDATE socios s SET s.estado = IF(EXISTS(SELECT 1 FROM prestamos p "
                + "WHERE p.socio_id = s.id AND p.fecha_devolucion IS NULL AND p.fecha_limite < CURDATE()), "
                + "'Moroso', 'Activo')";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Socio> listar(String texto) {
        actualizarMorosos();
        List<Socio> lista = new ArrayList<>();
        String sql = "SELECT * FROM socios WHERE dni LIKE ? OR nombre LIKE ? ORDER BY nombre";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
        return lista;
    }

    // Busca por DNI o N.º de socio
    @Override
    public Socio buscar(String texto) {
        actualizarMorosos();
        String sql = "SELECT * FROM socios WHERE dni = ? OR CAST(id AS CHAR) = ? LIMIT 1";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, texto);
            ps.setString(2, texto);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
    }

    // id == 0 inserta, id > 0 actualiza. Devuelve false si el DNI ya existe
    @Override
    public boolean guardar(Socio s) {
        String sql = s.id == 0
                ? "INSERT INTO socios (dni, nombre, telefono, direccion, estado) VALUES (?, ?, ?, ?, 'Activo')"
                : "UPDATE socios SET dni = ?, nombre = ?, telefono = ?, direccion = ? WHERE id = ?";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, s.dni);
            ps.setString(2, s.nombre);
            ps.setString(3, s.telefono);
            ps.setString(4, s.direccion);
            if (s.id != 0) ps.setInt(5, s.id);
            ps.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
    }
}
