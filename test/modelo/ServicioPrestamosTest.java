package modelo;

import static org.junit.Assert.*;

import fake.PrestamoDAOFake;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

public class ServicioPrestamosTest {

    private PrestamoDAOFake dao;
    private ServicioPrestamos servicio;
    private final LocalDate fecha = LocalDate.of(2026, 9, 28);

    @Before
    public void preparar() {
        dao = new PrestamoDAOFake();
        servicio = new ServicioPrestamos(dao);
    }

    private Socio socio(String estado) {
        return new Socio(7, "45872316", "Ana Quispe Rojas", "964123456", "Jr. Lima 120", estado);
    }

    private Libro libro(int id, String estado) {
        return new Libro(id, "LB-00" + id, "Libro " + id, "Autor", "Novela", 1, estado);
    }

    private List<Libro> libros(Libro... l) {
        List<Libro> lista = new ArrayList<>();
        for (Libro x : l) lista.add(x);
        return lista;
    }

    // ---- registrar ----
    @Test
    public void noRegistraSinSocio() {
        String error = servicio.registrar(null, libros(libro(1, "Disponible")), fecha);
        assertEquals("Busque primero al socio.", error);
        assertEquals(0, dao.registros);
    }

    @Test
    public void rechazaSocioMoroso() {
        String error = servicio.registrar(socio("Moroso"), libros(libro(1, "Disponible")), fecha);
        assertNotNull(error);
        assertEquals(0, dao.registros);
    }

    @Test
    public void rechazaPrestamoSinLibros() {
        String error = servicio.registrar(socio("Activo"), libros(), fecha);
        assertEquals("Agregue al menos un libro al detalle.", error);
        assertEquals(0, dao.registros);
    }

    @Test
    public void rechazaLibroQueNoEstaDisponible() {
        String error = servicio.registrar(socio("Activo"), libros(libro(1, "Prestado")), fecha);
        assertNotNull(error);
        assertEquals(0, dao.registros);
    }

    @Test
    public void registraPrestamoValidoConFechaLimiteDeSieteDias() {
        String error = servicio.registrar(socio("Activo"), libros(libro(1, "Disponible"), libro(2, "Disponible")), fecha);
        assertNull(error);
        assertEquals(1, dao.registros);
        assertEquals(7, dao.socioId);
        assertEquals(2, dao.libros.size());
        assertEquals(fecha, dao.fecha);
        assertEquals(LocalDate.of(2026, 10, 5), dao.limite);
    }

    // ---- validarAgregar ----
    @Test
    public void noAgregaLibroNulo() {
        assertEquals("Primero busque un libro.", servicio.validarAgregar(null, libros()));
    }

    @Test
    public void noAgregaLibroPrestado() {
        assertNotNull(servicio.validarAgregar(libro(1, "Prestado"), libros()));
    }

    @Test
    public void noAgregaDosVecesElMismoEjemplar() {
        Libro l = libro(1, "Disponible");
        assertEquals("Ese ejemplar ya está en el detalle.", servicio.validarAgregar(l, libros(l)));
    }

    @Test
    public void agregaLibroDisponibleNuevo() {
        assertNull(servicio.validarAgregar(libro(2, "Disponible"), libros(libro(1, "Disponible"))));
    }

    // ---- devolver ----
    private Prestamo prestamo() {
        Prestamo p = new Prestamo();
        p.id = 1;
        p.libroId = 1;
        p.fechaPrestamo = LocalDate.of(2026, 9, 18);
        p.fechaLimite = LocalDate.of(2026, 9, 25);
        return p;
    }

    @Test
    public void devolucionConfirmaYCalculaDiasDeAtraso() {
        long atraso = servicio.devolver(prestamo(), false, LocalDate.of(2026, 9, 28));
        assertEquals(3, atraso);
        assertTrue(dao.devolucionConfirmada);
        assertFalse(dao.marcadoDanado);
    }

    @Test
    public void devolucionPuedeMarcarElEjemplarComoDanado() {
        servicio.devolver(prestamo(), true, LocalDate.of(2026, 9, 25));
        assertTrue(dao.marcadoDanado);
    }

    @Test(expected = IllegalArgumentException.class)
    public void devolverSinPrestamoLanzaExcepcion() {
        servicio.devolver(null, false, fecha);
    }
}
