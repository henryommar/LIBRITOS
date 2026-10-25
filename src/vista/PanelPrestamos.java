package vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

// PANTALLA 3: Registrar préstamo
public class PanelPrestamos extends JPanel {

    // 1. Datos del socio
    public JTextField txtSocio = Estilo.campo(15, "DNI o N.º de socio");
    public JButton btnBuscarSocio = Estilo.boton("Buscar", true);
    public JLabel lblNombreSocio = Estilo.valor();
    public JLabel lblEstadoSocio = Estilo.chip();

    // 2. Datos del libro
    public JTextField txtLibro = Estilo.campo(15, "Código o título");
    public JButton btnBuscarLibro = Estilo.boton("Buscar", true);
    public JLabel lblTituloLibro = Estilo.valor();
    public JLabel lblEjemplar = Estilo.valor();
    public JLabel lblEstadoLibro = Estilo.chip();
    public JButton btnAgregar = Estilo.boton("+ Agregar al préstamo", false);

    // 3. Detalle del préstamo
    public DefaultTableModel modeloDetalle = Estilo.modelo("Código", "Título", "Ejemplar", "Fecha límite");
    public JTable tblDetalle = new JTable(modeloDetalle);

    public JTextField txtFechaPrestamo = Estilo.campo(9, "dd/MM/aaaa");
    public JTextField txtFechaLimite = Estilo.campo(9, "");
    public JButton btnCancelar = Estilo.boton("Cancelar", false);
    public JButton btnRegistrar = Estilo.botonAcento("REGISTRAR");

    public PanelPrestamos() {
        setLayout(new BorderLayout(0, 16));
        setBackground(Estilo.FONDO);
        setBorder(new EmptyBorder(24, 28, 20, 28));
        txtFechaLimite.setEditable(false);

        JPanel tarjetas = Estilo.panel(new GridLayout(1, 2, 18, 0));
        tarjetas.add(tarjetaSocio());
        tarjetas.add(tarjetaLibro());

        Tarjeta detalle = Estilo.tarjeta("3. Detalle del préstamo");
        detalle.add(Estilo.tabla(tblDetalle), BorderLayout.CENTER);

        JPanel centro = Estilo.panel(new BorderLayout(0, 16));
        centro.add(tarjetas, BorderLayout.NORTH);
        centro.add(detalle, BorderLayout.CENTER);

        add(Estilo.encabezado("Nuevo préstamo", "Registra la salida de libros a un socio habilitado"), BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(pie(), BorderLayout.SOUTH);
    }

    private Tarjeta tarjetaSocio() {
        Tarjeta t = Estilo.tarjeta("1. Datos del socio");
        JPanel c = Estilo.panel(new GridLayout(0, 1, 0, 12));
        c.add(Estilo.conEtiqueta("DNI o N.º de socio", Estilo.buscador(txtSocio, btnBuscarSocio)));
        c.add(Estilo.fila("Nombre del socio", lblNombreSocio));
        c.add(Estilo.izquierda(lblEstadoSocio));
        t.add(c, BorderLayout.CENTER);
        return t;
    }

    private Tarjeta tarjetaLibro() {
        Tarjeta t = Estilo.tarjeta("2. Datos del libro");
        JPanel datos = Estilo.panel(new GridLayout(0, 1, 0, 8));
        datos.add(Estilo.fila("Título", lblTituloLibro));
        datos.add(Estilo.fila("Ejemplar", lblEjemplar));
        datos.add(Estilo.izquierda(lblEstadoLibro));
        JPanel info = Estilo.panel(new BorderLayout(14, 0));
        info.add(Estilo.portada(70, 96, Estilo.PRIMARIO), BorderLayout.WEST);
        info.add(datos, BorderLayout.CENTER);

        JPanel c = Estilo.panel(new BorderLayout(0, 10));
        c.add(Estilo.conEtiqueta("Código o título", Estilo.buscador(txtLibro, btnBuscarLibro)), BorderLayout.NORTH);
        c.add(info, BorderLayout.CENTER);
        c.add(btnAgregar, BorderLayout.SOUTH);
        t.add(c, BorderLayout.CENTER);
        return t;
    }

    private JPanel pie() {
        JPanel izq = Estilo.panel(new FlowLayout(FlowLayout.LEFT, 18, 0));
        izq.add(Estilo.conEtiqueta("Fecha de préstamo", txtFechaPrestamo));
        izq.add(Estilo.conEtiqueta("Fecha límite (automática)", txtFechaLimite));
        JPanel der = Estilo.panel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        der.add(btnCancelar);
        der.add(btnRegistrar);
        JPanel p = Estilo.panel(new BorderLayout());
        p.add(izq, BorderLayout.WEST);
        p.add(der, BorderLayout.EAST);
        return p;
    }
}
