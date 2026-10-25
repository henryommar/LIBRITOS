package vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

// PANTALLA 5: Gestión de socios
public class PanelSocios extends JPanel {

    public JTextField txtBuscar = Estilo.campo(30, "Buscar por DNI o nombre");
    public JButton btnBuscar = Estilo.boton("Buscar", true);
    public JButton btnNuevo = Estilo.botonAcento("+ Nuevo socio");

    public DefaultTableModel modeloSocios = Estilo.modelo("DNI", "Nombre completo", "Teléfono", "Estado");
    public JTable tblSocios = new JTable(modeloSocios);
    public JButton btnEditar = Estilo.boton("Editar", false);
    public JButton btnHistorial = Estilo.boton("Historial", false);

    public JTextField txtDni = Estilo.campo(15, "8 dígitos");
    public JTextField txtNombre = Estilo.campo(15, "Nombres y apellidos");
    public JTextField txtTelefono = Estilo.campo(15, "Teléfono");
    public JTextField txtDireccion = Estilo.campo(15, "Dirección");
    public JButton btnGuardar = Estilo.botonAcento("GUARDAR");

    public PanelSocios() {
        setLayout(new BorderLayout(0, 16));
        setBackground(Estilo.FONDO);
        setBorder(new EmptyBorder(24, 28, 20, 28));
        tblSocios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel botonesBusqueda = Estilo.panel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        botonesBusqueda.add(btnBuscar);
        botonesBusqueda.add(btnNuevo);
        Tarjeta busqueda = new Tarjeta(new BorderLayout(12, 0), 10);
        busqueda.add(txtBuscar, BorderLayout.CENTER);
        busqueda.add(botonesBusqueda, BorderLayout.EAST);

        JPanel arriba = Estilo.panel(new BorderLayout(0, 14));
        arriba.add(Estilo.encabezado("Gestión de socios", "Registra, edita y consulta el historial de los socios"), BorderLayout.NORTH);
        arriba.add(busqueda, BorderLayout.CENTER);

        JPanel acciones = Estilo.panel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        acciones.add(btnEditar);
        acciones.add(btnHistorial);
        Tarjeta listado = new Tarjeta(new BorderLayout(0, 10), 8);
        listado.add(Estilo.tabla(tblSocios), BorderLayout.CENTER);
        listado.add(acciones, BorderLayout.SOUTH);

        add(arriba, BorderLayout.NORTH);
        add(listado, BorderLayout.CENTER);
        add(formulario(), BorderLayout.SOUTH);
    }

    private Tarjeta formulario() {
        Tarjeta t = Estilo.tarjeta("Nuevo / editar socio");
        JPanel campos = Estilo.panel(new GridLayout(2, 2, 14, 10));
        campos.add(Estilo.conEtiqueta("DNI", txtDni));
        campos.add(Estilo.conEtiqueta("Nombres y apellidos", txtNombre));
        campos.add(Estilo.conEtiqueta("Teléfono", txtTelefono));
        campos.add(Estilo.conEtiqueta("Dirección", txtDireccion));
        JPanel guardar = Estilo.panel(new BorderLayout());
        guardar.add(btnGuardar, BorderLayout.SOUTH);
        JPanel c = Estilo.panel(new BorderLayout(16, 0));
        c.add(campos, BorderLayout.CENTER);
        c.add(guardar, BorderLayout.EAST);
        t.add(c, BorderLayout.CENTER);
        return t;
    }
}
