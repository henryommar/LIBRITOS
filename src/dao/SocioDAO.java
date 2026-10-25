package dao;

import java.util.List;
import modelo.Socio;

public interface SocioDAO {

    void actualizarMorosos();

    List<Socio> listar(String texto);

    Socio buscar(String texto);

    // id == 0 inserta, id > 0 actualiza. Devuelve false si el DNI ya existe
    boolean guardar(Socio socio);
}
