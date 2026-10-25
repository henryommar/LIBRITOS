package vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

// PANTALLA 2: Catálogo público (sin iniciar sesión)
public class VistaCatalogo extends JFrame {

    public JButton btnInicio = Estilo.enlace("Inicio", new Color(0xC9D4E5));
    public JButton btnAcceso = Estilo.botonAcento("Acceso personal");
    public PanelCatalogo panel = new PanelCatalogo();

    public VistaCatalogo() {
        setTitle("Libritos - Catálogo público");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel marca = Estilo.panel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        marca.add(Estilo.logo(38, Estilo.ACENTO, Estilo.PRIMARIO_OSCURO));
        marca.add(Estilo.etiqueta("LIBRITOS", new Font("Segoe UI", Font.BOLD, 20), Estilo.BLANCO));

        JPanel enlaces = Estilo.panel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        enlaces.add(btnInicio);
        enlaces.add(Estilo.etiqueta("Catálogo", Estilo.NEGRITA, Estilo.ACENTO));
        enlaces.add(btnAcceso);

        JPanel barra = Estilo.fondo(Estilo.PRIMARIO_OSCURO, new BorderLayout());
        barra.setBorder(new EmptyBorder(12, 28, 12, 28));
        barra.add(marca, BorderLayout.WEST);
        barra.add(enlaces, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(barra, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
        setSize(1200, 780);
        setLocationRelativeTo(null);
    }
}
