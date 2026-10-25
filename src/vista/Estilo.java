package vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.table.*;
import javax.swing.text.JTextComponent;

// Tema visual del sistema (colores, fuentes y constructores de componentes).
// Para cambiar los colores de TODO el programa basta con editar las constantes de abajo.
public class Estilo {

    // ===== Colores =====
    public static final Color PRIMARIO = new Color(0x1E3A5F);        // azul marino
    public static final Color PRIMARIO_OSCURO = new Color(0x13294A); // azul más oscuro
    public static final Color ACENTO = new Color(0xF2A33A);          // ámbar
    public static final Color FONDO = new Color(0xF3F5F9);
    public static final Color BLANCO = Color.WHITE;
    public static final Color TEXTO_OSCURO = new Color(0x1F2937);
    public static final Color NEGRO = TEXTO_OSCURO;
    public static final Color GRIS = new Color(0x6B7280);
    public static final Color LINEA = new Color(0xE1E5EC);
    public static final Color FILA_ALT = new Color(0xF7F9FC);
    public static final Color SELECCION = new Color(0xDCE6F5);
    public static final Color VERDE = new Color(0x15803D);
    public static final Color VERDE_FONDO = new Color(0xDCF5E6);
    public static final Color ROJO = new Color(0xC53030);
    public static final Color ROJO_FONDO = new Color(0xFCE4E4);
    public static final Color AMBAR = new Color(0x9A6200);
    public static final Color AMBAR_FONDO = new Color(0xFDEFD2);

    // ===== Fuentes =====
    private static final String FUENTE = "Segoe UI";
    public static final Font TITULO = new Font(FUENTE, Font.BOLD, 26);
    public static final Font SUBTITULO = new Font(FUENTE, Font.BOLD, 16);
    public static final Font TEXTO = new Font(FUENTE, Font.PLAIN, 14);
    public static final Font NEGRITA = new Font(FUENTE, Font.BOLD, 14);
    public static final Font PEQUENO = new Font(FUENTE, Font.PLAIN, 12);
    public static final Font PEQUENO_NEGRITA = new Font(FUENTE, Font.BOLD, 12);

    private static final Color[] PALETA_PORTADAS = {
        new Color(0x1E3A5F), new Color(0x0F766E), new Color(0x9F1239),
        new Color(0x4338CA), new Color(0xB45309), new Color(0x475569)
    };

    // Se llama una vez al iniciar el programa
    public static void instalar() {
        UIManager.put("control", new Color(0xFAFBFD));
        UIManager.put("nimbusBase", PRIMARIO);
        UIManager.put("nimbusFocus", ACENTO);
        UIManager.put("nimbusSelectionBackground", PRIMARIO);
        UIManager.put("defaultFont", TEXTO);
        try {
            for (UIManager.LookAndFeelInfo i : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(i.getName())) {
                    UIManager.setLookAndFeel(i.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // si falla se usa el estilo por defecto
        }
    }

    // ===== Componentes básicos =====
    public static Boton boton(String texto, boolean oscuro) {
        return new Boton(texto, oscuro ? Boton.PRIMARIO : Boton.OUTLINE);
    }

    public static Boton botonAcento(String texto) {
        return new Boton(texto, Boton.ACENTO);
    }

    public static Boton enlace(String texto, Color color) {
        Boton b = new Boton(texto, Boton.ENLACE);
        b.setColorTexto(color);
        return b;
    }

    public static JLabel etiqueta(String texto, Font fuente, Color color) {
        JLabel l = new JLabel(texto);
        l.setFont(fuente);
        l.setForeground(color);
        return l;
    }

    // Etiqueta para mostrar un dato (se rellena desde el controlador)
    public static JLabel valor() {
        return etiqueta(" ", NEGRITA, TEXTO_OSCURO);
    }

    // Etiqueta de estado con color automático (Disponible, Prestado, Moroso...)
    public static Chip chip() {
        return new Chip();
    }

    public static Campo campo(int columnas, String sugerencia) {
        return new Campo(columnas, sugerencia);
    }

    public static CampoClave clave(int columnas, String sugerencia) {
        return new CampoClave(columnas, sugerencia);
    }

    // Desplegable con el estilo del sistema
    public static JComboBox<String> combo() {
        JComboBox<String> c = new JComboBox<>();
        c.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton b = new JButton() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        int cx = getWidth() / 2, cy = getHeight() / 2;
                        g2.setColor(PRIMARIO);
                        g2.fillPolygon(new int[]{cx - 5, cx + 5, cx}, new int[]{cy - 2, cy - 2, cy + 3}, 3);
                        g2.dispose();
                    }
                };
                b.setBorder(null);
                b.setContentAreaFilled(false);
                b.setFocusPainted(false);
                b.setPreferredSize(new Dimension(32, 30));
                return b;
            }
        });
        c.setBackground(BLANCO);
        c.setForeground(TEXTO_OSCURO);
        c.setFont(TEXTO);
        c.setBorder(new LineBorder(new Color(0xC9D0DB), 1, true));
        return c;
    }

    // Panel transparente
    public static JPanel panel(LayoutManager layout) {
        JPanel p = new JPanel(layout);
        p.setOpaque(false);
        return p;
    }

    // Panel con color de fondo
    public static JPanel fondo(Color color, LayoutManager layout) {
        JPanel p = new JPanel(layout);
        p.setOpaque(true);
        p.setBackground(color);
        return p;
    }

    // Alinea un componente a la izquierda (para chips y etiquetas)
    public static JPanel izquierda(JComponent c) {
        JPanel p = panel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        p.add(c);
        return p;
    }

    public static Tarjeta tarjeta(String titulo) {
        Tarjeta t = new Tarjeta(new BorderLayout(0, 12), 14);
        t.add(etiqueta(titulo, SUBTITULO, PRIMARIO), BorderLayout.NORTH);
        return t;
    }

    // Título de pantalla con subtítulo
    public static JPanel encabezado(String titulo, String subtitulo) {
        JPanel p = panel(new BorderLayout(0, 2));
        p.add(etiqueta(titulo, TITULO, PRIMARIO), BorderLayout.NORTH);
        p.add(etiqueta(subtitulo, TEXTO, GRIS), BorderLayout.CENTER);
        return p;
    }

    // Dato con su nombre pequeño arriba y una línea abajo
    public static JPanel fila(String texto, JComponent valor) {
        JPanel p = panel(new BorderLayout(0, 1));
        p.add(etiqueta(texto, PEQUENO, GRIS), BorderLayout.NORTH);
        p.add(valor, BorderLayout.CENTER);
        p.setBorder(new MatteBorder(0, 0, 1, 0, LINEA));
        return p;
    }

    public static JPanel buscador(JComponent campo, JComponent boton) {
        JPanel p = panel(new BorderLayout(10, 0));
        p.add(campo, BorderLayout.CENTER);
        p.add(boton, BorderLayout.EAST);
        return p;
    }

    public static JPanel conEtiqueta(String texto, JComponent componente) {
        JPanel p = panel(new BorderLayout(0, 5));
        p.add(etiqueta(texto, PEQUENO_NEGRITA, GRIS), BorderLayout.NORTH);
        p.add(componente, BorderLayout.CENTER);
        return p;
    }

    public static JPanel separador(final String texto) {
        JPanel p = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setFont(PEQUENO);
                FontMetrics fm = g2.getFontMetrics();
                int w = getWidth(), cy = getHeight() / 2;
                int tw = fm.stringWidth(texto);
                g2.setColor(LINEA);
                g2.drawLine(0, cy, (w - tw) / 2 - 10, cy);
                g2.drawLine((w + tw) / 2 + 10, cy, w, cy);
                g2.setColor(GRIS);
                g2.drawString(texto, (w - tw) / 2, cy + fm.getAscent() / 2 - 1);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        p.setPreferredSize(new Dimension(100, 24));
        return p;
    }

    // ===== Tablas =====
    public static DefaultTableModel modelo(String... columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    public static JScrollPane tabla(JTable t) {
        t.setFont(TEXTO);
        t.setRowHeight(36);
        t.setShowGrid(false);
        t.setShowHorizontalLines(true);
        t.setGridColor(LINEA);
        t.setIntercellSpacing(new Dimension(0, 1));
        t.setSelectionBackground(SELECCION);
        t.setSelectionForeground(TEXTO_OSCURO);
        t.setFillsViewportHeight(true);

        DefaultTableCellRenderer celda = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean foco, int fila, int col) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(tb, v, false, false, fila, col);
                l.setOpaque(true);
                l.setFont(TEXTO);
                l.setBorder(new EmptyBorder(0, 12, 0, 12));
                l.setHorizontalAlignment(SwingConstants.LEFT);
                l.setBackground(sel ? SELECCION : (fila % 2 == 0 ? BLANCO : FILA_ALT));
                l.setForeground(TEXTO_OSCURO);
                String s = v == null ? "" : v.toString();
                if (s.equals("Activo") || s.equals("Disponible") || s.equals("A tiempo")) {
                    l.setForeground(VERDE);
                    l.setFont(NEGRITA);
                } else if (s.equals("Prestado")) {
                    l.setForeground(AMBAR);
                    l.setFont(NEGRITA);
                } else if (s.equals("Moroso") || s.equals("Dañado")) {
                    l.setForeground(ROJO);
                    l.setFont(NEGRITA);
                }
                return l;
            }
        };
        t.setDefaultRenderer(Object.class, celda);
        t.setDefaultRenderer(Number.class, celda);

        DefaultTableCellRenderer cabecera = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean foco, int fila, int col) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(tb, v, false, false, fila, col);
                l.setOpaque(true);
                l.setBackground(PRIMARIO);
                l.setForeground(BLANCO);
                l.setFont(NEGRITA);
                l.setBorder(new EmptyBorder(0, 12, 0, 12));
                l.setHorizontalAlignment(SwingConstants.LEFT);
                return l;
            }
        };
        JTableHeader h = t.getTableHeader();
        h.setDefaultRenderer(cabecera);
        h.setReorderingAllowed(false);
        h.setPreferredSize(new Dimension(h.getPreferredSize().width, 38));

        JScrollPane sp = new JScrollPane(t);
        sp.setColumnHeaderView(h);
        sp.setBorder(new LineBorder(LINEA, 1));
        sp.getViewport().setBackground(BLANCO);
        return sp;
    }

    // ===== Imágenes pendientes (reemplazar luego por imágenes reales) =====
    public static Color colorPortada(String clave) {
        return PALETA_PORTADAS[Math.abs(clave.hashCode()) % PALETA_PORTADAS.length];
    }

    // Portada de libro provisional (degradado + ícono de libro)
    public static JPanel portada(final int w, final int h, final Color base) {
        JPanel p = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, base.brighter(), 0, getHeight(), base.darker()));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2.setColor(new Color(255, 255, 255, 215));
                int s = Math.min(getWidth(), getHeight()) * 6 / 10;
                dibujarLibro(g2, (getWidth() - s) / 2, (getHeight() - s) / 2, s, s);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        Dimension d = new Dimension(w, h);
        p.setPreferredSize(d);
        p.setMinimumSize(d);
        p.setMaximumSize(d);
        return p;
    }

    // Logo provisional (cuadro con libro abierto)
    public static JPanel logo(final int tam, final Color fondo, final Color trazo) {
        JPanel p = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(fondo);
                g2.fillRoundRect(0, 0, tam, tam, tam * 3 / 10, tam * 3 / 10);
                g2.setColor(trazo);
                dibujarLibro(g2, tam * 2 / 10, tam * 22 / 100, tam * 6 / 10, tam * 56 / 100);
                g2.dispose();
            }
        };
        p.setOpaque(false);
        Dimension d = new Dimension(tam, tam);
        p.setPreferredSize(d);
        p.setMinimumSize(d);
        p.setMaximumSize(d);
        return p;
    }

    static void dibujarLibro(Graphics2D g, int x, int y, int w, int h) {
        int[] xi = {x, x + (int) (w * 0.46), x + (int) (w * 0.46), x};
        int[] yi = {y + (int) (h * 0.18), y + (int) (h * 0.30), y + (int) (h * 0.90), y + (int) (h * 0.78)};
        g.fillPolygon(xi, yi, 4);
        int[] xd = {x + (int) (w * 0.54), x + w, x + w, x + (int) (w * 0.54)};
        int[] yd = {y + (int) (h * 0.30), y + (int) (h * 0.18), y + (int) (h * 0.78), y + (int) (h * 0.90)};
        g.fillPolygon(xd, yd, 4);
    }

    // ===== Pintado de campos de texto (lo usan Campo y CampoClave) =====
    static void pintarFondoCampo(Graphics g, JTextComponent c) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = c.getWidth(), h = c.getHeight();
        boolean activo = c.isEditable() && c.isEnabled();
        g2.setColor(activo ? BLANCO : new Color(0xF1F3F7));
        g2.fillRoundRect(0, 0, w - 1, h - 1, 12, 12);
        boolean foco = c.hasFocus();
        g2.setColor(foco ? PRIMARIO : new Color(0xC9D0DB));
        g2.setStroke(new BasicStroke(foco ? 2f : 1f));
        g2.drawRoundRect(1, 1, w - 3, h - 3, 12, 12);
        g2.dispose();
    }

    static void pintarSugerencia(Graphics g, JTextComponent c, String sugerencia) {
        if (sugerencia == null || sugerencia.isEmpty() || c.getDocument().getLength() > 0) return;
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setFont(c.getFont());
        g2.setColor(new Color(0x9AA3B2));
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(sugerencia, c.getInsets().left, (c.getHeight() - fm.getHeight()) / 2 + fm.getAscent());
        g2.dispose();
    }
}
