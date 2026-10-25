package dao;

import java.util.List;
import modelo.Libro;

public interface LibroDAO {

    List<Libro> listar(String texto, String categoria, boolean soloDisponibles);

    List<String> categorias();

    Libro buscar(String texto);
}
