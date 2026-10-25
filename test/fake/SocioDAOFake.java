package fake;

import dao.SocioDAO;
import java.util.ArrayList;
import java.util.List;
import modelo.Socio;

public class SocioDAOFake implements SocioDAO {

    public final List<Socio> socios = new ArrayList<>();

    @Override
    public void actualizarMorosos() {
    }

    @Override
    public List<Socio> listar(String texto) {
        return socios;
    }

    @Override
    public Socio buscar(String texto) {
        for (Socio s : socios) {
            if (s.dni.equals(texto)) return s;
        }
        return null;
    }

    @Override
    public boolean guardar(Socio socio) {
        if (buscar(socio.dni) != null) return false; // DNI repetido
        socios.add(socio);
        return true;
    }
}
