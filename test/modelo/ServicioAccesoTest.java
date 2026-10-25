package modelo;

import static org.junit.Assert.*;

import fake.UsuarioDAOFake;
import org.junit.Before;
import org.junit.Test;

public class ServicioAccesoTest {

    private UsuarioDAOFake dao;
    private ServicioAcceso servicio;

    @Before
    public void preparar() {
        dao = new UsuarioDAOFake();
        dao.usuarios.put("admin", "admin123");
        servicio = new ServicioAcceso(dao);
    }

    @Test
    public void credencialesCorrectasIniciaSesion() {
        assertTrue(servicio.autenticar("admin", "admin123"));
    }

    @Test
    public void claveIncorrectaNoIniciaSesion() {
        assertFalse(servicio.autenticar("admin", "otra"));
    }

    @Test
    public void usuarioInexistenteNoIniciaSesion() {
        assertFalse(servicio.autenticar("nadie", "admin123"));
    }

    @Test
    public void camposVaciosNoConsultanLaBaseDeDatos() {
        assertFalse(servicio.autenticar("", "admin123"));
        assertFalse(servicio.autenticar("admin", ""));
        assertFalse(servicio.autenticar(null, null));
        assertEquals(0, dao.llamadas);
    }

    @Test
    public void ignoraEspaciosAlrededorDelUsuario() {
        assertTrue(servicio.autenticar("  admin ", "admin123"));
    }
}
