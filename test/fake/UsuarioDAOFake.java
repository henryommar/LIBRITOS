package fake;

import dao.UsuarioDAO;
import java.util.HashMap;
import java.util.Map;

// DAO falso: guarda usuarios en memoria (sin MySQL)
public class UsuarioDAOFake implements UsuarioDAO {

    public final Map<String, String> usuarios = new HashMap<>();
    public int llamadas = 0;

    @Override
    public boolean validar(String usuario, String clave) {
        llamadas++;
        return clave.equals(usuarios.get(usuario));
    }
}
