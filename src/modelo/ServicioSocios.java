package modelo;

import dao.SocioDAO;

// PANTALLA 5: reglas de la gestión de socios
public class ServicioSocios {

    private final SocioDAO dao;

    public ServicioSocios(SocioDAO dao) {
        this.dao = dao;
    }

    // Devuelve null si se guardó; si no, el motivo
    public String guardar(Socio socio) {
        if (!Reglas.dniValido(socio.dni)) return "El DNI debe tener 8 dígitos.";
        if (socio.nombre == null || socio.nombre.trim().isEmpty()) return "Ingrese el nombre del socio.";
        if (!dao.guardar(socio)) return "Ya existe un socio con ese DNI.";
        return null;
    }
}
