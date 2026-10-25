package vista;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;

// Botón redondeado con efecto al pasar el mouse
public class Boton extends JButton {

    public static final int PRIMARIO = 0;  // azul relleno
    public static final int OUTLINE = 1;   // blanco con borde azul
    public static final int ACENTO = 2;    // ámbar (acción principal)
    public static final int ENLACE = 3;    // solo texto
    public static final int MENU = 4;      // botón del menú lateral

    private int estilo;
    private boolean encima, presionado;
    private Color colorTexto = Estilo.PRIMARIO;

    public Boton(String texto, int estilo) {
        super(texto);
        this.estilo = estilo;
        setFont(estilo == MENU ? Estilo.TEXTO : Estilo.NEGRITA);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                encima = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                encima = false;
                presionado = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                presionado = true;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                presionado = false;
                repaint();
            }
        });
    }

    public void setEstilo(int estilo) {
        this.estilo = estilo;
        repaint();
    }

    public void setColorTexto(Color c) {
        this.colorTexto = c;
        repaint();
    }

    @Override
    public Dimension getPreferredSize() {
        if (estilo == MENU) return new Dimension(200, 44);
        FontMetrics fm = getFontMetrics(getFont());
        if (estilo == ENLACE) return new Dimension(fm.stringWidth(getText()) + 16, 32);
        return new Dimension(fm.stringWidth(getText()) + 36, 40);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        int w = getWidth(), h = getHeight();
        Color texto = Estilo.BLANCO;
        boolean activo = Boolean.TRUE.equals(getClientProperty("activo"));
        Font fuente = getFont();

        if (!isEnabled()) {
            if (estilo != ENLACE && estilo != MENU) {
                g2.setColor(new Color(0xE5E7EB));
                g2.fillRoundRect(0, 0, w - 1, h - 1, 12, 12);
            }
            texto = new Color(0x9CA3AF);
        } else if (estilo == PRIMARIO) {
            g2.setColor(presionado ? Estilo.PRIMARIO_OSCURO : encima ? new Color(0x2B5088) : Estilo.PRIMARIO);
            g2.fillRoundRect(0, 0, w - 1, h - 1, 12, 12);
            texto = Estilo.BLANCO;
        } else if (estilo == ACENTO) {
            g2.setColor(presionado ? new Color(0xD98B1E) : encima ? new Color(0xF7B658) : Estilo.ACENTO);
            g2.fillRoundRect(0, 0, w - 1, h - 1, 12, 12);
            texto = Estilo.PRIMARIO_OSCURO;
        } else if (estilo == OUTLINE) {
            g2.setColor(encima ? new Color(0xEAF0F8) : Estilo.BLANCO);
            g2.fillRoundRect(0, 0, w - 1, h - 1, 12, 12);
            g2.setColor(Estilo.PRIMARIO);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(1, 1, w - 3, h - 3, 12, 12);
            texto = Estilo.PRIMARIO;
        } else if (estilo == ENLACE) {
            texto = colorTexto;
        } else { // MENU
            if (activo) {
                g2.setColor(new Color(255, 255, 255, 36));
                g2.fillRoundRect(0, 0, w - 1, h - 1, 12, 12);
                g2.setColor(Estilo.ACENTO);
                g2.fillRoundRect(0, 8, 5, h - 16, 5, 5);
                fuente = Estilo.NEGRITA;
                texto = Estilo.BLANCO;
            } else {
                if (encima) {
                    g2.setColor(new Color(255, 255, 255, 16));
                    g2.fillRoundRect(0, 0, w - 1, h - 1, 12, 12);
                }
                texto = new Color(0xC9D4E5);
            }
        }

        g2.setFont(fuente);
        g2.setColor(texto);
        FontMetrics fm = g2.getFontMetrics();
        int tx = estilo == MENU ? 22 : (w - fm.stringWidth(getText())) / 2;
        int ty = (h - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(getText(), tx, ty);
        if (estilo == ENLACE && encima) {
            g2.drawLine(tx, ty + 2, tx + fm.stringWidth(getText()), ty + 2);
        }
        g2.dispose();
    }
}
