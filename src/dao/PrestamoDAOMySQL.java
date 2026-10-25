package dao;

import modelo.Libro;
import modelo.Prestamo;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDAOMySQL implements PrestamoDAO {

    // Guarda un préstamo por cada libro y los marca como "Prestado"
    @Override
    public void registrar(int socioId, List<Libro> libros, LocalDate fecha, LocalDate limite) {
        try (Connection cn = Conexion.getConexion()) {
            cn.setAutoCommit(false);
            try (PreparedStatement ins = cn.prepareStatement(
                    "INSERT INTO prestamos (socio_id, libro_id, fecha_prestamo, fecha_limite) VALUES (?, ?, ?, ?)");
                 PreparedStatement upd = cn.prepareStatement(
                    "UPDATE libros SET estado = 'Prestado' WHERE id = ?")) {
                for (Libro l : libros) {
                    ins.setInt(1, socioId);
                    ins.setInt(2, l.id);
                    ins.setDate(3, Date.valueOf(fecha));
                    ins.setDate(4, Date.valueOf(limite));
                    ins.executeUpdate();
                    upd.setInt(1, l.id);
                    upd.executeUpdate();
                }
                cn.commit();
            } catch (SQLException e) {
                cn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
    }

    // Busca un préstamo sin devolver por código de ejemplar o DNI del socio
    @Override
    public Prestamo buscarActivo(String texto) {
        String sql = "SELECT p.id, p.libro_id, s.nombre, l.titulo, l.codigo, l.ejemplar, "
                + "p.fecha_prestamo, p.fecha_limite "
                + "FROM prestamos p JOIN socios s ON s.id = p.socio_id JOIN libros l ON l.id = p.libro_id "
                + "WHERE p.fecha_devolucion IS NULL AND (l.codigo = ? OR s.dni = ?) "
                + "ORDER BY p.fecha_limite LIMIT 1";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, texto);
            ps.setString(2, texto);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Prestamo p = new Prestamo();
                p.id = rs.getInt("id");
                p.libroId = rs.getInt("libro_id");
                p.socio = rs.getString("nombre");
                p.titulo = rs.getString("titulo");
                p.codigo = rs.getString("codigo");
                p.ejemplar = rs.getInt("ejemplar");
                p.fechaPrestamo = rs.getDate("fecha_prestamo").toLocalDate();
                p.fechaLimite = rs.getDate("fecha_limite").toLocalDate();
                return p;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
    }

    // Cierra el préstamo y deja el ejemplar Disponible (o Dañado)
    @Override
    public void confirmarDevolucion(Prestamo p, boolean danado) {
        try (Connection cn = Conexion.getConexion()) {
            cn.setAutoCommit(false);
            try (PreparedStatement a = cn.prepareStatement("UPDATE prestamos SET fecha_devolucion = CURDATE() WHERE id = ?");
                 PreparedStatement b = cn.prepareStatement("UPDATE libros SET estado = ? WHERE id = ?")) {
                a.setInt(1, p.id);
                a.executeUpdate();
                b.setString(1, danado ? "Dañado" : "Disponible");
                b.setInt(2, p.libroId);
                b.executeUpdate();
                cn.commit();
            } catch (SQLException e) {
                cn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
    }

    // Préstamos anteriores de un socio (texto listo para mostrar)
    @Override
    public List<String> historial(int socioId) {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        List<String> lista = new ArrayList<>();
        String sql = "SELECT l.codigo, l.titulo, p.fecha_prestamo, p.fecha_devolucion "
                + "FROM prestamos p JOIN libros l ON l.id = p.libro_id "
                + "WHERE p.socio_id = ? ORDER BY p.fecha_prestamo DESC";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, socioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Date dev = rs.getDate("fecha_devolucion");
                    lista.add(rs.getString("codigo") + " · " + rs.getString("titulo")
                            + "  |  Préstamo: " + rs.getDate("fecha_prestamo").toLocalDate().format(f)
                            + "  |  " + (dev == null ? "Pendiente" : "Devuelto " + dev.toLocalDate().format(f)));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
        return lista;
    }
}
