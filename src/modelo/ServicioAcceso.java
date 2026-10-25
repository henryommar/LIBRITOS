
package modelo;

import dao.UsuarioDAO;
import org.apache.commons.lang3.StringUtils;

// PANTALLA 1: reglas del inicio de sesión
public class ServicioAcceso {

    private final UsuarioDAO dao;

    public ServicioAcceso(UsuarioDAO dao) {
        this.dao = dao;
    }

    public boolean autenticar(String usuario, String clave) {
        if (StringUtils.isBlank(usuario) || clave == null || clave.isEmpty()) {
            return false;
        }

        return dao.validar(usuario.trim(), clave);
    }
}
