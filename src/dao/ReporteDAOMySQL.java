package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Cada reporte devuelve filas; la primera columna es la etiqueta y la última el valor numérico
public class ReporteDAOMySQL implements ReporteDAO {

    @Override
    public List<Object[]> masSolicitados(LocalDate desde, LocalDate hasta) {
        return consultar("SELECT l.titulo, l.autor, COUNT(*) AS total FROM prestamos p "
                + "JOIN libros l ON l.id = p.libro_id WHERE p.fecha_prestamo BETWEEN ? AND ? "
                + "GROUP BY l.titulo, l.autor ORDER BY total DESC LIMIT 7",
                Date.valueOf(desde), Date.valueOf(hasta));
    }

    @Override
    public List<Object[]> rotacion(LocalDate desde, LocalDate hasta) {
        return consultar("SELECT l.categoria, COUNT(DISTINCT l.id) AS ejemplares, COUNT(p.id) AS prestamos "
                + "FROM libros l LEFT JOIN prestamos p ON p.libro_id = l.id "
                + "AND p.fecha_prestamo BETWEEN ? AND ? GROUP BY l.categoria ORDER BY prestamos DESC",
                Date.valueOf(desde), Date.valueOf(hasta));
    }

    @Override
    public List<Object[]> vencidos() {
        return consultar("SELECT s.nombre, CONCAT(l.titulo, ' (', l.codigo, ')'), p.fecha_limite, "
                + "DATEDIFF(CURDATE(), p.fecha_limite) AS atraso "
                + "FROM prestamos p JOIN socios s ON s.id = p.socio_id JOIN libros l ON l.id = p.libro_id "
                + "WHERE p.fecha_devolucion IS NULL AND p.fecha_limite < CURDATE() ORDER BY atraso DESC");
    }

    private List<Object[]> consultar(String sql, Object... params) {
        List<Object[]> filas = new ArrayList<>();
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) ps.setObject(i + 1, params[i]);
            try (ResultSet rs = ps.executeQuery()) {
                int n = rs.getMetaData().getColumnCount();
                while (rs.next()) {
                    Object[] fila = new Object[n];
                    for (int i = 0; i < n; i++) fila[i] = rs.getObject(i + 1);
                    filas.add(fila);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
        return filas;
    }
}
