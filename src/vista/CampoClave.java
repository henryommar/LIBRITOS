package vista;

import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicPasswordFieldUI;

// Campo de contraseña redondeado
public class CampoClave extends JPasswordField {

    private final String sugerencia;

    public CampoClave(int columnas, String sugerencia) {
        super(columnas);
        this.sugerencia = sugerencia;
        setOpaque(false);
        setFont(Estilo.TEXTO);
        setForeground(Estilo.TEXTO_OSCURO);
        setCaretColor(Estilo.PRIMARIO);
        setBorder(new EmptyBorder(8, 12, 8, 12));
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                repaint();
            }
        });
    }

    @Override
    public void updateUI() {
        setUI(new BasicPasswordFieldUI());
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension d = super.getPreferredSize();
        d.height = Math.max(d.height, 40);
        return d;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Estilo.pintarFondoCampo(g, this);
        super.paintComponent(g);
        Estilo.pintarSugerencia(g, this, sugerencia);
    }
}
