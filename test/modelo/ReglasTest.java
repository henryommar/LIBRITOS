package modelo;

import static org.junit.Assert.*;

import java.time.LocalDate;
import org.junit.Test;

/*
 * TDD (rojo -> verde -> refactor):
 * 1) Se escribe la prueba y falla (rojo).
 * 2) Se programa lo mínimo en Reglas.java para que pase (verde).
 * 3) Se mejora el código sin romper las pruebas (refactor).
 */
public class ReglasTest {

    private Socio socio(String estado) {
        return new Socio(1, "45872316", "Ana Quispe Rojas", "964123456", "Jr. Lima 120", estado);
    }

    private Libro libro(String estado) {
        return new Libro(1, "LB-001", "El Principito", "A. de Saint-Exupéry", "Novela", 1, estado);
    }

    // ---- Fecha límite (+7 días) ----
    @Test
    public void fechaLimiteEsFechaDePrestamoMasSieteDias() {
        // Ejemplo del prototipo: 28/09/2026 -> 05/10/2026
        assertEquals(LocalDate.of(2026, 10, 5), Reglas.calcularFechaLimite(LocalDate.of(2026, 9, 28)));
    }

    @Test
    public void fechaLimiteCruzaDeAnio() {
        assertEquals(LocalDate.of(2027, 1, 3), Reglas.calcularFechaLimite(LocalDate.of(2026, 12, 27)));
    }

    // ---- Días de atraso ----
    @Test
    public void diasDeAtrasoEsHoyMenosFechaLimite() {
        // Ejemplo del prototipo: límite 25/09, hoy 28/09 -> 3 días
        assertEquals(3, Reglas.diasAtraso(LocalDate.of(2026, 9, 25), LocalDate.of(2026, 9, 28)));
    }

    @Test
    public void sinAtrasoElMismoDiaDeLaFechaLimite() {
        assertEquals(0, Reglas.diasAtraso(LocalDate.of(2026, 9, 25), LocalDate.of(2026, 9, 25)));
    }

    @Test
    public void sinAtrasoSiSeDevuelveAntesDeLaFechaLimite() {
        assertEquals(0, Reglas.diasAtraso(LocalDate.of(2026, 9, 25), LocalDate.of(2026, 9, 20)));
    }

    // ---- DNI ----
    @Test
    public void dniValidoTieneOchoDigitos() {
        assertTrue(Reglas.dniValido("45872316"));
    }

    @Test
    public void dniInvalidoSiTieneMenosOMasDigitos() {
        assertFalse(Reglas.dniValido("1234567"));
        assertFalse(Reglas.dniValido("123456789"));
    }

    @Test
    public void dniInvalidoSiTieneLetrasOEsNulo() {
        assertFalse(Reglas.dniValido("4587231A"));
        assertFalse(Reglas.dniValido(null));
    }

    // ---- Socio habilitado ----
    @Test
    public void socioActivoPuedePedirPrestamos() {
        assertTrue(Reglas.socioHabilitado(socio("Activo")));
    }

    @Test
    public void socioMorosoQuedaBloqueado() {
        assertFalse(Reglas.socioHabilitado(socio("Moroso")));
    }

    @Test
    public void socioNuloNoEstaHabilitado() {
        assertFalse(Reglas.socioHabilitado(null));
    }

    // ---- Ejemplar disponible ----
    @Test
    public void soloEjemplarDisponibleSePuedePrestar() {
        assertTrue(Reglas.ejemplarDisponible(libro("Disponible")));
        assertFalse(Reglas.ejemplarDisponible(libro("Prestado")));
        assertFalse(Reglas.ejemplarDisponible(libro("Dañado")));
        assertFalse(Reglas.ejemplarDisponible(null));
    }
}
