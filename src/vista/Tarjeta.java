package vista;

import java.awt.*;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

// Panel blanco con esquinas redondeadas y sombra suave
public class Tarjeta extends JPanel {

    public Tarjeta(LayoutManager layout, int margen) {
        super(layout);
        setOpaque(false);
        setBorder(new EmptyBorder(margen + 4, margen + 4, margen + 6, margen + 4));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth(), h = getHeight();
        for (int i = 0; i < 4; i++) {
            g2.setColor(new Color(16, 40, 80, 9));
            g2.fillRoundRect(i, i + 1, w - 2 * i, h - 2 * i - 1, 22 - i, 22 - i);
        }
        g2.setColor(Estilo.BLANCO);
        g2.fillRoundRect(4, 3, w - 8, h - 9, 16, 16);
        g2.setColor(Estilo.LINEA);
        g2.drawRoundRect(4, 3, w - 9, h - 10, 16, 16);
        g2.dispose();
    }
}
