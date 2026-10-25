package modelo;

import static org.junit.Assert.*;

import fake.SocioDAOFake;
import org.junit.Before;
import org.junit.Test;

public class ServicioSociosTest {

    private SocioDAOFake dao;
    private ServicioSocios servicio;

    @Before
    public void preparar() {
        dao = new SocioDAOFake();
        servicio = new ServicioSocios(dao);
    }

    private Socio socio(String dni, String nombre) {
        return new Socio(0, dni, nombre, "964123456", "Jr. Lima 120", "Activo");
    }

    @Test
    public void rechazaDniInvalido() {
        assertEquals("El DNI debe tener 8 dígitos.", servicio.guardar(socio("123", "Ana Quispe")));
        assertEquals(0, dao.socios.size());
    }

    @Test
    public void rechazaNombreVacio() {
        assertEquals("Ingrese el nombre del socio.", servicio.guardar(socio("45872316", "   ")));
        assertEquals(0, dao.socios.size());
    }

    @Test
    public void guardaSocioValido() {
        assertNull(servicio.guardar(socio("45872316", "Ana Quispe Rojas")));
        assertEquals(1, dao.socios.size());
    }

    @Test
    public void rechazaDniRepetido() {
        servicio.guardar(socio("45872316", "Ana Quispe Rojas"));
        assertEquals("Ya existe un socio con ese DNI.", servicio.guardar(socio("45872316", "Otra Persona")));
        assertEquals(1, dao.socios.size());
    }
}
