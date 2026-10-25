package vista;

import java.awt.*;
import javax.swing.*;

// PANTALLA 1: Inicio de sesión
public class VistaLogin extends JFrame {

    public JTextField txtUsuario = Estilo.campo(20, "Ingrese su usuario");
    public JPasswordField txtContrasena = Estilo.clave(20, "Ingrese su contraseña");
    public JCheckBox chkRecordarme = new JCheckBox("Recordarme");
    public JButton btnIngresar = Estilo.botonAcento("INGRESAR");
    public JButton btnVerCatalogo = Estilo.boton("Ver catálogo sin ingresar", false);

    public VistaLogin() {
        setTitle("Libritos - Inicio de sesión");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        chkRecordarme.setFont(Estilo.TEXTO);
        chkRecordarme.setOpaque(false);

        JPanel raiz = new JPanel(new BorderLayout());
        raiz.add(panelMarca(), BorderLayout.WEST);
        raiz.add(panelFormulario(), BorderLayout.CENTER);
        setContentPane(raiz);
        getRootPane().setDefaultButton(btnIngresar);
        setMinimumSize(new Dimension(900, 560));
        setSize(1000, 620);
        setLocationRelativeTo(null);
    }

    // Lado izquierdo: marca con degradado (aquí irá la imagen/logo real)
    private JPanel panelMarca() {
        JPanel p = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, Estilo.PRIMARIO_OSCURO, getWidth(), getHeight(), new Color(0x2F6690)));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setColor(new Color(255, 255, 255, 18));
                g2.fillOval(-120, getHeight() - 260, 380, 380);
                g2.fillOval(getWidth() - 160, -140, 300, 300);
                g2.setColor(new Color(242, 163, 58, 45));
                g2.fillOval(getWidth() - 90, getHeight() - 120, 180, 180);
                g2.dispose();
            }
        };
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setPreferredSize(new Dimension(460, 0));

        JPanel logo = Estilo.logo(110, Estilo.ACENTO, Estilo.PRIMARIO_OSCURO);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPanel linea = Estilo.fondo(Estilo.ACENTO, new BorderLayout());
        linea.setPreferredSize(new Dimension(56, 4));
        linea.setMaximumSize(new Dimension(56, 4));
        linea.setAlignmentX(Component.CENTER_ALIGNMENT);

        p.add(Box.createVerticalGlue());
        p.add(logo);
        p.add(Box.createVerticalStrut(26));
        p.add(centrado("LIBRITOS", new Font("Segoe UI", Font.BOLD, 42), Estilo.BLANCO));
        p.add(centrado("Biblioteca Municipal", new Font("Segoe UI", Font.PLAIN, 18), new Color(0xC9D4E5)));
        p.add(Box.createVerticalStrut(14));
        p.add(linea);
        p.add(Box.createVerticalStrut(14));
        p.add(centrado("\"Pedro Monge Córdova\"", Estilo.SUBTITULO, Estilo.ACENTO));
        p.add(Box.createVerticalGlue());
        p.add(centrado("Sistema de gestión bibliotecaria", Estilo.PEQUENO, new Color(0x8FA3C0)));
        p.add(Box.createVerticalStrut(22));
        return p;
    }

    private JLabel centrado(String texto, Font fuente, Color color) {
        JLabel l = Estilo.etiqueta(texto, fuente, color);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    // Lado derecho: formulario
    private JPanel panelFormulario() {
        JPanel opciones = Estilo.panel(new BorderLayout());
        opciones.add(chkRecordarme, BorderLayout.WEST);
        opciones.add(Estilo.etiqueta("¿Olvidó su clave?", Estilo.PEQUENO, Estilo.GRIS), BorderLayout.EAST);

        JPanel f = Estilo.panel(new FlowLayout());
        f.setLayout(new BoxLayout(f, BoxLayout.Y_AXIS));
        f.setPreferredSize(new Dimension(380, 480));
        f.add(izq(Estilo.etiqueta("BIENVENIDO", Estilo.PEQUENO_NEGRITA, Estilo.AMBAR), 20));
        f.add(izq(Estilo.etiqueta("Iniciar sesión", Estilo.TITULO, Estilo.PRIMARIO), 40));
        f.add(izq(Estilo.etiqueta("Ingrese sus credenciales para acceder", Estilo.TEXTO, Estilo.GRIS), 24));
        f.add(Box.createVerticalStrut(24));
        f.add(izq(Estilo.etiqueta("Usuario", Estilo.NEGRITA, Estilo.TEXTO_OSCURO), 22));
        f.add(izq(txtUsuario, 42));
        f.add(Box.createVerticalStrut(14));
        f.add(izq(Estilo.etiqueta("Contraseña", Estilo.NEGRITA, Estilo.TEXTO_OSCURO), 22));
        f.add(izq(txtContrasena, 42));
        f.add(Box.createVerticalStrut(10));
        f.add(izq(opciones, 30));
        f.add(Box.createVerticalStrut(18));
        f.add(izq(btnIngresar, 46));
        f.add(Box.createVerticalStrut(8));
        f.add(izq(Estilo.separador("o"), 26));
        f.add(Box.createVerticalStrut(8));
        f.add(izq(btnVerCatalogo, 44));

        JPanel centro = Estilo.fondo(Estilo.BLANCO, new GridBagLayout());
        centro.add(f);
        return centro;
    }

    private JComponent izq(JComponent c, int alto) {
        c.setAlignmentX(Component.LEFT_ALIGNMENT);
        c.setMaximumSize(new Dimension(Integer.MAX_VALUE, alto));
        return c;
    }

    public void limpiar() {
        txtUsuario.setText("");
        txtContrasena.setText("");
    }
}
