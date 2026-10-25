package dao;

import modelo.Libro;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LibroDAOMySQL implements LibroDAO {

    private Libro mapear(ResultSet rs) throws SQLException {
        return new Libro(rs.getInt("id"), rs.getString("codigo"), rs.getString("titulo"),
                rs.getString("autor"), rs.getString("categoria"), rs.getInt("ejemplar"), rs.getString("estado"));
    }

    // Catálogo con buscador y filtros (categoria null = todas)
    @Override
    public List<Libro> listar(String texto, String categoria, boolean soloDisponibles) {
        StringBuilder sql = new StringBuilder(
                "SELECT * FROM libros WHERE (titulo LIKE ? OR autor LIKE ? OR categoria LIKE ?)");
        if (categoria != null) sql.append(" AND categoria = ?");
        if (soloDisponibles) sql.append(" AND estado = 'Disponible'");
        sql.append(" ORDER BY codigo");

        List<Libro> lista = new ArrayList<>();
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql.toString())) {
            String like = "%" + texto + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setString(3, like);
            if (categoria != null) ps.setString(4, categoria);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public List<String> categorias() {
        List<String> lista = new ArrayList<>();
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement("SELECT DISTINCT categoria FROM libros ORDER BY categoria");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(rs.getString(1));
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
        return lista;
    }

    // Busca por código exacto o por título (prefiere el ejemplar disponible)
    @Override
    public Libro buscar(String texto) {
        String sql = "SELECT * FROM libros WHERE codigo = ? OR titulo LIKE ? "
                + "ORDER BY (estado = 'Disponible') DESC, ejemplar LIMIT 1";
        try (Connection cn = Conexion.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, texto);
            ps.setString(2, "%" + texto + "%");
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error de base de datos: " + e.getMessage(), e);
        }
    }
}
