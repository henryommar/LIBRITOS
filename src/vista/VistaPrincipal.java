package vista;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

// Panel del personal: menú lateral + pantallas 2, 3, 4, 5 y 6
public class VistaPrincipal extends JFrame {

    private final List<Boton> botones = new ArrayList<>();

    public JButton btnPrestamos = menu("Préstamos");
    public JButton btnDevoluciones = menu("Devoluciones");
    public JButton btnCatalogo = menu("Catálogo");
    public JButton btnSocios = menu("Socios");
    public JButton btnReportes = menu("Reportes");
    public JButton btnCerrarSesion = Estilo.enlace("Cerrar sesión", new Color(0xC9D4E5));

    public PanelPrestamos panelPrestamos = new PanelPrestamos();
    public PanelDevoluciones panelDevoluciones = new PanelDevoluciones();
    public PanelCatalogo panelCatalogo = new PanelCatalogo();
    public PanelSocios panelSocios = new PanelSocios();
    public PanelReportes panelReportes = new PanelReportes();

    private final CardLayout cartas = new CardLayout();
    private final JPanel contenido = Estilo.fondo(Estilo.FONDO, cartas);

    public VistaPrincipal() {
        setTitle("Libritos - Panel de gestión");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        contenido.add(panelPrestamos, "prestamos");
        contenido.add(panelDevoluciones, "devoluciones");
        contenido.add(panelCatalogo, "catalogo");
        contenido.add(panelSocios, "socios");
        contenido.add(panelReportes, "reportes");

        JPanel textos = Estilo.panel(new GridLayout(0, 1, 0, 0));
        textos.add(Estilo.etiqueta("LIBRITOS", new Font("Segoe UI", Font.BOLD, 19), Estilo.BLANCO));
        textos.add(Estilo.etiqueta("Biblioteca Municipal", Estilo.PEQUENO, new Color(0x8FA3C0)));
        JPanel cabecera = Estilo.panel(new BorderLayout(12, 0));
        cabecera.add(Estilo.logo(42, Estilo.ACENTO, Estilo.PRIMARIO_OSCURO), BorderLayout.WEST);
        cabecera.add(textos, BorderLayout.CENTER);

        JPanel lista = Estilo.panel(new GridLayout(0, 1, 0, 6));
        for (Boton b : botones) lista.add(b);
        JPanel centro = Estilo.panel(new BorderLayout(0, 12));
        centro.add(Estilo.etiqueta("  MENÚ PRINCIPAL", Estilo.PEQUENO_NEGRITA, new Color(0x8FA3C0)), BorderLayout.NORTH);
        centro.add(lista, BorderLayout.CENTER);
        JPanel envoltorio = Estilo.panel(new BorderLayout());
        envoltorio.add(centro, BorderLayout.NORTH);

        JPanel salir = Estilo.panel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        salir.setBorder(new MatteBorder(1, 0, 0, 0, new Color(255, 255, 255, 40)));
        salir.add(btnCerrarSesion);

        JPanel lateral = Estilo.fondo(Estilo.PRIMARIO_OSCURO, new BorderLayout(0, 26));
        lateral.setPreferredSize(new Dimension(240, 0));
        lateral.setBorder(new EmptyBorder(24, 16, 14, 16));
        lateral.add(cabecera, BorderLayout.NORTH);
        lateral.add(envoltorio, BorderLayout.CENTER);
        lateral.add(salir, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(lateral, BorderLayout.WEST);
        add(contenido, BorderLayout.CENTER);
        setMinimumSize(new Dimension(1100, 700));
        setSize(1300, 800);
        setLocationRelativeTo(null);
    }

    // Muestra una pantalla y resalta su botón del menú
    public void mostrar(String pantalla, JButton activo) {
        cartas.show(contenido, pantalla);
        for (Boton b : botones) {
            b.putClientProperty("activo", b == activo);
            b.repaint();
        }
    }

    private Boton menu(String texto) {
        Boton b = new Boton(texto, Boton.MENU);
        botones.add(b);
        return b;
    }
}
