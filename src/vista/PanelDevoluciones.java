package vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

// PANTALLA 4: Registrar devolución
public class PanelDevoluciones extends JPanel {

    public JTextField txtBusqueda = Estilo.campo(40, "Código de ejemplar o DNI del socio");
    public JButton btnBuscar = Estilo.boton("Buscar", true);

    public JLabel lblSocio = Estilo.valor();
    public JLabel lblLibro = Estilo.valor();
    public JLabel lblEjemplar = Estilo.valor();
    public JLabel lblFechaPrestamo = Estilo.valor();
    public JLabel lblFechaLimite = Estilo.valor();
    public JLabel lblFechaHoy = Estilo.valor();
    public JRadioButton rbBueno = new JRadioButton("Bueno", true);
    public JRadioButton rbDanado = new JRadioButton("Dañado");

    // El número cambia de color solo: verde = a tiempo, rojo = con atraso
    public JLabel lblDias = new JLabel("-") {
        @Override
        public void setText(String t) {
            super.setText(t);
            if (t == null || t.equals("-")) setForeground(Estilo.GRIS);
            else setForeground(t.equals("0") ? Estilo.VERDE : Estilo.ROJO);
        }
    };
    public JLabel lblEstadoAtraso = Estilo.chip();

    public JButton btnCancelar = Estilo.boton("Cancelar", false);
    public JButton btnConfirmar = Estilo.botonAcento("CONFIRMAR DEVOLUCIÓN");

    public PanelDevoluciones() {
        setLayout(new BorderLayout(0, 16));
        setBackground(Estilo.FONDO);
        setBorder(new EmptyBorder(24, 28, 20, 28));
        lblDias.setFont(new Font("Segoe UI", Font.BOLD, 64));
        lblDias.setHorizontalAlignment(SwingConstants.CENTER);
        rbBueno.setFont(Estilo.TEXTO);
        rbDanado.setFont(Estilo.TEXTO);
        rbBueno.setOpaque(false);
        rbDanado.setOpaque(false);
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(rbBueno);
        grupo.add(rbDanado);

        Tarjeta busqueda = new Tarjeta(new BorderLayout(), 10);
        busqueda.add(Estilo.buscador(txtBusqueda, btnBuscar), BorderLayout.CENTER);

        JPanel arriba = Estilo.panel(new BorderLayout(0, 14));
        arriba.add(Estilo.encabezado("Registrar devolución", "Busca el préstamo por código de ejemplar o DNI del socio"), BorderLayout.NORTH);
        arriba.add(busqueda, BorderLayout.CENTER);

        JPanel tarjetas = Estilo.panel(new GridLayout(1, 2, 18, 0));
        tarjetas.add(tarjetaDatos());
        tarjetas.add(tarjetaResultado());

        JPanel botones = Estilo.panel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        botones.add(btnCancelar);
        botones.add(btnConfirmar);

        JPanel cuerpo = Estilo.panel(new BorderLayout(0, 16));
        cuerpo.add(tarjetas, BorderLayout.NORTH);
        cuerpo.add(botones, BorderLayout.CENTER);
        JPanel envoltorio = Estilo.panel(new BorderLayout());
        envoltorio.add(cuerpo, BorderLayout.NORTH);

        add(arriba, BorderLayout.NORTH);
        add(envoltorio, BorderLayout.CENTER);
    }

    private Tarjeta tarjetaDatos() {
        Tarjeta t = Estilo.tarjeta("Datos del préstamo");
        JPanel c = Estilo.panel(new GridLayout(0, 2, 18, 10));
        c.add(Estilo.fila("Socio", lblSocio));
        c.add(Estilo.fila("Libro", lblLibro));
        c.add(Estilo.fila("Ejemplar", lblEjemplar));
        c.add(Estilo.fila("Fecha de préstamo", lblFechaPrestamo));
        c.add(Estilo.fila("Fecha límite", lblFechaLimite));
        c.add(Estilo.fila("Devolución (hoy)", lblFechaHoy));
        JPanel estado = Estilo.panel(new FlowLayout(FlowLayout.LEFT, 16, 4));
        estado.add(Estilo.etiqueta("Estado del ejemplar:", Estilo.TEXTO, Estilo.GRIS));
        estado.add(rbBueno);
        estado.add(rbDanado);
        JPanel envoltorio = Estilo.panel(new BorderLayout(0, 8));
        envoltorio.add(c, BorderLayout.CENTER);
        envoltorio.add(estado, BorderLayout.SOUTH);
        t.add(envoltorio, BorderLayout.CENTER);
        return t;
    }

    private Tarjeta tarjetaResultado() {
        Tarjeta t = Estilo.tarjeta("Resultado");
        JLabel dias = Estilo.etiqueta("días de atraso", Estilo.SUBTITULO, Estilo.TEXTO_OSCURO);
        dias.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel nota = Estilo.etiqueta("Cálculo automático según la fecha límite", Estilo.PEQUENO, Estilo.GRIS);
        nota.setHorizontalAlignment(SwingConstants.CENTER);
        JPanel chip = Estilo.panel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        chip.add(lblEstadoAtraso);

        JPanel c = Estilo.panel(new GridLayout(0, 1, 0, 6));
        c.add(lblDias);
        c.add(dias);
        c.add(chip);
        c.add(nota);
        t.add(c, BorderLayout.CENTER);
        return t;
    }
}
