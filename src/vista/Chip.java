package vista;

import java.awt.*;
import javax.swing.JLabel;

// Etiqueta tipo "píldora" que se colorea sola según el texto:
// verde = Disponible / Activo / A tiempo, ámbar = Prestado, rojo = Moroso / Con atraso / Dañado
public class Chip extends JLabel {

    public Chip() {
        super(" ");
        setFont(Estilo.PEQUENO_NEGRITA);
        setOpaque(false);
    }

    private Color[] colores() {
        String t = getText() == null ? "" : getText().toLowerCase();
        if (t.contains("sin pr") || t.contains("disponible") || t.contains("a tiempo") || t.contains("activo")) {
            return new Color[]{Estilo.VERDE_FONDO, Estilo.VERDE};
        }
        if (t.contains("prestado")) {
            return new Color[]{Estilo.AMBAR_FONDO, Estilo.AMBAR};
        }
        if (t.contains("vencid") || t.contains("moroso") || t.contains("atraso") || t.contains("dañado")) {
            return new Color[]{Estilo.ROJO_FONDO, Estilo.ROJO};
        }
        return new Color[]{new Color(0xE8ECF3), Estilo.GRIS};
    }

    @Override
    public Dimension getPreferredSize() {
        String t = getText() == null ? "" : getText().trim();
        if (t.isEmpty()) return new Dimension(0, 28);
        return new Dimension(getFontMetrics(getFont()).stringWidth(t) + 26, 28);
    }

    @Override
    protected void paintComponent(Graphics g) {
        String t = getText() == null ? "" : getText().trim();
        if (t.isEmpty()) return;
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        Color[] c = colores();
        int w = getWidth(), h = getHeight();
        g2.setColor(c[0]);
        g2.fillRoundRect(0, 0, w - 1, h - 1, h, h);
        g2.setColor(c[1]);
        g2.setFont(getFont());
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(t, (w - fm.stringWidth(t)) / 2, (h - fm.getHeight()) / 2 + fm.getAscent());
        g2.dispose();
    }
}
