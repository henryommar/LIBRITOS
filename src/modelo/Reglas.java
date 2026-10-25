package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// Reglas de negocio puras (se prueban con JUnit sin base de datos)
public class Reglas {

    public static final int DIAS_PRESTAMO = 7;

    // Fecha límite = fecha de préstamo + 7 días
    public static LocalDate calcularFechaLimite(LocalDate fechaPrestamo) {
        return fechaPrestamo.plusDays(DIAS_PRESTAMO);
    }

    // Días de atraso = hoy - fecha límite (nunca negativo)
    public static long diasAtraso(LocalDate fechaLimite, LocalDate hoy) {
        return Math.max(0, ChronoUnit.DAYS.between(fechaLimite, hoy));
    }

    public static boolean dniValido(String dni) {
        return dni != null && dni.matches("\\d{8}");
    }

    // Un socio "Moroso" no puede recibir nuevos préstamos
    public static boolean socioHabilitado(Socio socio) {
        return socio != null && !"Moroso".equals(socio.estado);
    }

    public static boolean ejemplarDisponible(Libro libro) {
        return libro != null && "Disponible".equals(libro.estado);
    }
}
