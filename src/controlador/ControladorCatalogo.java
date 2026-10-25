package controlador;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Libro;
import dao.LibroDAO;
import vista.PanelCatalogo;

// PANTALLA 2: Catálogo
public class ControladorCatalogo {

    private static final int POR_PAGINA = 8;

    private final PanelCatalogo v;
    private final LibroDAO dao;
    private List<Libro> libros = new ArrayList<>();
    private int pagina = 0;
    private boolean cargando = false;

    public ControladorCatalogo(PanelCatalogo v, LibroDAO dao) {
        this.v = v;
        this.dao = dao;
        v.btnBuscar.addActionListener(e -> buscar());
        v.txtBuscar.addActionListener(e -> buscar());
        v.cmbCategoria.addActionListener(e -> {
            if (!cargando) buscar();
        });
        v.chkSoloDisponibles.addActionListener(e -> buscar());
        v.btnAnterior.addActionListener(e -> {
            if (pagina > 0) {
                pagina--;
                mostrar();
            }
        });
        v.btnSiguiente.addActionListener(e -> {
            if ((pagina + 1) * POR_PAGINA < libros.size()) {
                pagina++;
                mostrar();
            }
        });
        v.alVerDetalle = this::verDetalle;
    }

    public void cargar() {
        cargando = true;
        v.setCategorias(dao.categorias());
        cargando = false;
        buscar();
    }

    private void buscar() {
        libros = dao.listar(v.txtBuscar.getText().trim(), v.getCategoria(), v.chkSoloDisponibles.isSelected());
        pagina = 0;
        mostrar();
    }

    private void mostrar() {
        int total = Math.max(1, (int) Math.ceil(libros.size() / (double) POR_PAGINA));
        int ini = pagina * POR_PAGINA;
        int fin = Math.min(ini + POR_PAGINA, libros.size());
        v.mostrar(libros.subList(ini, fin), pagina + 1, total);
    }

    private void verDetalle(Libro l) {
        JOptionPane.showMessageDialog(v,
                "Título: " + l.titulo + "\nAutor: " + l.autor + "\nCategoría: " + l.categoria
                + "\nCódigo: " + l.codigo + "\nEjemplar: " + l.ejemplar + "\nEstado: " + l.estado,
                "Detalle del libro", JOptionPane.PLAIN_MESSAGE);
    }
}
