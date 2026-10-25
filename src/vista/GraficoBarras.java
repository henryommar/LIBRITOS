package vista;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

// Gráfico de barras sencillo (sin librerías)
public class GraficoBarras extends JPanel {

    private List<String> etiquetas = new ArrayList<>();
    private List<Integer> valores = new ArrayList<>();

    public GraficoBarras() {
        setOpaque(false);
        setPreferredSize(new Dimension(400, 200));
    }

    public void setDatos(List<String> etiquetas, List<Integer> valores) {
        this.etiquetas = etiquetas;
        this.valores = valores;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        int n = valores.size();
        int izq = 44, abajo = 30, arriba = 22, der = 12;
        int w = getWidth() - izq - der, h = getHeight() - abajo - arriba;
        int base = arriba + h;

        int max = 1;
        for (int v : valores) max = Math.max(max, v);
        int paso = (int) Math.ceil(max / 4.0);
        int tope = paso * 4;

        // líneas guía
        g2.setFont(Estilo.PEQUENO);
        FontMetrics fm = g2.getFontMetrics();
        for (int k = 0; k <= 4; k++) {
            int y = base - h * k / 4;
            g2.setColor(Estilo.LINEA);
            g2.drawLine(izq, y, izq + w, y);
            String t = String.valueOf(paso * k);
            g2.setColor(Estilo.GRIS);
            g2.drawString(t, izq - 8 - fm.stringWidth(t), y + fm.getAscent() / 2 - 1);
        }
        if (n == 0) {
            g2.setColor(Estilo.GRIS);
            g2.setFont(Estilo.TEXTO);
            g2.drawString("Sin datos para mostrar", izq + 20, arriba + h / 2);
            g2.dispose();
            return;
        }

        int cupo = w / n, ancho = Math.min((int) (cupo * 0.55), 90);
        for (int i = 0; i < n; i++) {
            int alto = (int) (h * (valores.get(i) / (double) tope));
            int x = izq + i * cupo + (cupo - ancho) / 2;
            int y = base - alto;
            Color c1 = i == 0 ? Estilo.ACENTO : new Color(0x3B6FB6);
            Color c2 = i == 0 ? new Color(0xD98B1E) : Estilo.PRIMARIO;
            g2.setPaint(new GradientPaint(0, y, c1, 0, base, c2));
            Shape anterior = g2.getClip();
            g2.setClip(0, 0, getWidth(), base);
            g2.fillRoundRect(x, y, ancho, alto + 10, 10, 10);
            g2.setClip(anterior);

            g2.setFont(Estilo.NEGRITA);
            fm = g2.getFontMetrics();
            String v = String.valueOf(valores.get(i));
            g2.setColor(Estilo.PRIMARIO);
            g2.drawString(v, x + (ancho - fm.stringWidth(v)) / 2, y - 6);

            g2.setFont(Estilo.PEQUENO);
            fm = g2.getFontMetrics();
            String e = etiquetas.get(i);
            while (e.length() > 3 && fm.stringWidth(e) > cupo - 6) e = e.substring(0, e.length() - 2) + "…";
            g2.setColor(Estilo.TEXTO_OSCURO);
            g2.drawString(e, x + (ancho - fm.stringWidth(e)) / 2, base + 18);
        }
        g2.dispose();
    }
}
