package dao;

import java.time.LocalDate;
import java.util.List;
import modelo.Libro;
import modelo.Prestamo;

public interface PrestamoDAO {

    void registrar(int socioId, List<Libro> libros, LocalDate fecha, LocalDate limite);

    Prestamo buscarActivo(String texto);

    void confirmarDevolucion(Prestamo prestamo, boolean danado);

    List<String> historial(int socioId);
}
