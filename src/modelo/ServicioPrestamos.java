package modelo;

import dao.PrestamoDAO;
import java.time.LocalDate;
import java.util.List;

// PANTALLAS 3 y 4: reglas de préstamos y devoluciones
public class ServicioPrestamos {

    private final PrestamoDAO dao;

    public ServicioPrestamos(PrestamoDAO dao) {
        this.dao = dao;
    }

    // Devuelve null si se puede agregar al detalle; si no, el motivo
    public String validarAgregar(Libro libro, List<Libro> detalle) {
        if (libro == null) return "Primero busque un libro.";
        if (!Reglas.ejemplarDisponible(libro)) return "Solo se pueden agregar ejemplares disponibles.";
        for (Libro l : detalle) {
            if (l.id == libro.id) return "Ese ejemplar ya está en el detalle.";
        }
        return null;
    }

    // Devuelve null si se registró; si no, el motivo del rechazo
    public String registrar(Socio socio, List<Libro> libros, LocalDate fechaPrestamo) {
        if (socio == null) return "Busque primero al socio.";
        if (!Reglas.socioHabilitado(socio)) return "El socio tiene préstamos vencidos. No se puede registrar.";
        if (libros == null || libros.isEmpty()) return "Agregue al menos un libro al detalle.";
        for (Libro l : libros) {
            if (!Reglas.ejemplarDisponible(l)) return "El ejemplar " + l.codigo + " no está disponible.";
        }
        if (fechaPrestamo == null) return "Fecha de préstamo inválida.";
        dao.registrar(socio.id, libros, fechaPrestamo, Reglas.calcularFechaLimite(fechaPrestamo));
        return null;
    }

    // Cierra el préstamo y devuelve los días de atraso
    public long devolver(Prestamo prestamo, boolean danado, LocalDate hoy) {
        if (prestamo == null) throw new IllegalArgumentException("No hay préstamo para devolver");
        dao.confirmarDevolucion(prestamo, danado);
        return Reglas.diasAtraso(prestamo.fechaLimite, hoy);
    }
}
