package vista;

import java.awt.*;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import modelo.Libro;

// PANTALLA 2: Catálogo (se usa en la ventana pública y dentro del panel del personal)
public class PanelCatalogo extends JPanel {

    public JTextField txtBuscar = Estilo.campo(30, "Buscar por título, autor o categoría");
    public JButton btnBuscar = Estilo.boton("Buscar", true);
    public JComboBox<String> cmbCategoria = Estilo.combo();
    public JCheckBox chkSoloDisponibles = new JCheckBox("Solo disponibles");
    public JButton btnAnterior = Estilo.boton("‹ Anterior", false);
    public JButton btnSiguiente = Estilo.boton("Siguiente ›", false);
    public JLabel lblPagina = Estilo.etiqueta("1 / 1", Estilo.NEGRITA, Estilo.PRIMARIO);
    public Consumer<Libro> alVerDetalle; // lo asigna el controlador

    // El ancho se ajusta al de la ventana (evita la barra horizontal)
    private final JPanel rejilla = new JPanel(new GridLayout(0, 4, 18, 18)) {
        {
            setOpaque(false);
        }

        @Override
        public Dimension getPreferredSize() {
            Dimension d = super.getPreferredSize();
            d.width = 100;
            return d;
        }
    };

    public PanelCatalogo() {
        setLayout(new BorderLayout(0, 14));
        setBackground(Estilo.FONDO);
        setBorder(new EmptyBorder(24, 28, 14, 28));
        chkSoloDisponibles.setFont(Estilo.TEXTO);
        chkSoloDisponibles.setOpaque(false);
        chkSoloDisponibles.setPreferredSize(new Dimension(160, 40));
        cmbCategoria.setFont(Estilo.TEXTO);
        cmbCategoria.setPreferredSize(new Dimension(210, 40));

        JPanel der = Estilo.panel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        der.add(cmbCategoria);
        der.add(chkSoloDisponibles);
        der.add(btnBuscar);
        Tarjeta filtros = new Tarjeta(new BorderLayout(14, 0), 10);
        filtros.add(txtBuscar, BorderLayout.CENTER);
        filtros.add(der, BorderLayout.EAST);

        JPanel arriba = Estilo.panel(new BorderLayout(0, 14));
        arriba.add(Estilo.encabezado("Catálogo de libros", "Consulta la disponibilidad de los ejemplares al instante"), BorderLayout.NORTH);
        arriba.add(filtros, BorderLayout.CENTER);

        JPanel contenedor = Estilo.fondo(Estilo.FONDO, new BorderLayout());
        contenedor.add(rejilla, BorderLayout.NORTH);
        JScrollPane sp = new JScrollPane(contenedor);
        sp.setBorder(null);
        sp.getViewport().setBackground(Estilo.FONDO);
        sp.getVerticalScrollBar().setUnitIncrement(16);

        JPanel pie = Estilo.panel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        pie.add(btnAnterior);
        pie.add(lblPagina);
        pie.add(btnSiguiente);

        add(arriba, BorderLayout.NORTH);
        add(sp, BorderLayout.CENTER);
        add(pie, BorderLayout.SOUTH);
    }

    public void setCategorias(List<String> categorias) {
        cmbCategoria.removeAllItems();
        cmbCategoria.addItem("Todas las categorías");
        for (String c : categorias) cmbCategoria.addItem(c);
    }

    // null = todas
    public String getCategoria() {
        return cmbCategoria.getSelectedIndex() <= 0 ? null : (String) cmbCategoria.getSelectedItem();
    }

    public void mostrar(List<Libro> libros, int pagina, int totalPaginas) {
        rejilla.removeAll();
        for (Libro l : libros) rejilla.add(tarjeta(l));
        while (rejilla.getComponentCount() < 8) {
            rejilla.add(Estilo.panel(new BorderLayout()));
        }
        lblPagina.setText(pagina + " / " + totalPaginas);
        btnAnterior.setEnabled(pagina > 1);
        btnSiguiente.setEnabled(pagina < totalPaginas);
        rejilla.revalidate();
        rejilla.repaint();
    }

    private Tarjeta tarjeta(final Libro l) {
        JLabel titulo = Estilo.etiqueta(recortar(l.titulo, 17), Estilo.NEGRITA, Estilo.PRIMARIO);
        titulo.setToolTipText(l.titulo);
        Chip estado = Estilo.chip();
        estado.setText(l.estado);

        JPanel datos = Estilo.panel(new GridLayout(0, 1, 0, 2));
        datos.add(titulo);
        datos.add(Estilo.etiqueta(recortar(l.autor, 20), Estilo.PEQUENO, Estilo.GRIS));
        datos.add(Estilo.izquierda(estado));

        JPanel centro = Estilo.panel(new BorderLayout(12, 0));
        centro.add(Estilo.portada(72, 104, Estilo.colorPortada(l.titulo)), BorderLayout.WEST);
        centro.add(datos, BorderLayout.CENTER);

        Boton ver = Estilo.boton("Ver detalle", false);
        ver.addActionListener(e -> {
            if (alVerDetalle != null) alVerDetalle.accept(l);
        });
        JPanel abajo = Estilo.panel(new GridLayout(0, 1, 0, 8));
        abajo.add(ver);
        abajo.add(Estilo.etiqueta("Código: " + l.codigo + "  ·  " + l.categoria, Estilo.PEQUENO, Estilo.GRIS));

        Tarjeta t = new Tarjeta(new BorderLayout(0, 12), 10);
        t.add(centro, BorderLayout.CENTER);
        t.add(abajo, BorderLayout.SOUTH);
        return t;
    }

    private String recortar(String s, int max) {
        return s.length() > max ? s.substring(0, max - 1) + "…" : s;
    }
}
