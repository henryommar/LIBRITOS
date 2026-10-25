package fake;

import dao.PrestamoDAO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import modelo.Libro;
import modelo.Prestamo;

// DAO falso: solo anota lo que el servicio le pide guardar
public class PrestamoDAOFake implements PrestamoDAO {

    public int registros = 0;
    public int socioId;
    public List<Libro> libros = new ArrayList<>();
    public LocalDate fecha, limite;

    public boolean devolucionConfirmada = false;
    public boolean marcadoDanado = false;

    @Override
    public void registrar(int socioId, List<Libro> libros, LocalDate fecha, LocalDate limite) {
        registros++;
        this.socioId = socioId;
        this.libros = libros;
        this.fecha = fecha;
        this.limite = limite;
    }

    @Override
    public Prestamo buscarActivo(String texto) {
        return null;
    }

    @Override
    public void confirmarDevolucion(Prestamo prestamo, boolean danado) {
        devolucionConfirmada = true;
        marcadoDanado = danado;
    }

    @Override
    public List<String> historial(int socioId) {
        return new ArrayList<>();
    }
}
