package modelo;

import java.time.LocalDate;

// Préstamo activo (se usa en la pantalla de devoluciones)
public class Prestamo {

    public int id, libroId, ejemplar;
    public String socio, titulo, codigo;
    public LocalDate fechaPrestamo, fechaLimite;
}
