package dao;

import java.time.LocalDate;
import java.util.List;

// Cada reporte devuelve filas; la primera columna es la etiqueta y la última el valor numérico
public interface ReporteDAO {

    List<Object[]> masSolicitados(LocalDate desde, LocalDate hasta);

    List<Object[]> rotacion(LocalDate desde, LocalDate hasta);

    List<Object[]> vencidos();
}
