package controlador;

import dao.LibroDAO;
import dao.SocioDAO;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.Libro;
import modelo.Reglas;
import modelo.ServicioPrestamos;
import modelo.Socio;
import vista.PanelPrestamos;

// PANTALLA 3: Registrar préstamo (las reglas están en modelo.ServicioPrestamos y modelo.Reglas)
public class ControladorPrestamos {

    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final PanelPrestamos v;
    private final SocioDAO socioDAO;
    private final LibroDAO libroDAO;
    private final ServicioPrestamos servicio;

    private Socio socio;
    private Libro libro;
    private final List<Libro> detalle = new ArrayList<>();

    public ControladorPrestamos(PanelPrestamos v, SocioDAO socioDAO, LibroDAO libroDAO, ServicioPrestamos servicio) {
        this.v = v;
        this.socioDAO = socioDAO;
        this.libroDAO = libroDAO;
        this.servicio = servicio;

        v.btnBuscarSocio.addActionListener(e -> buscarSocio());
        v.txtSocio.addActionListener(e -> buscarSocio());
        v.btnBuscarLibro.addActionListener(e -> buscarLibro());
        v.txtLibro.addActionListener(e -> buscarLibro());
        v.btnAgregar.addActionListener(e -> agregar());
        v.txtFechaPrestamo.addActionListener(e -> calcularLimite());
        v.btnCancelar.addActionListener(e -> limpiar());
        v.btnRegistrar.addActionListener(e -> registrar());
        limpiar();
    }

    private void buscarSocio() {
        String texto = v.txtSocio.getText().trim();
        if (texto.isEmpty()) return;
        socio = socioDAO.buscar(texto);
        if (socio == null) {
            v.lblNombreSocio.setText(" ");
            v.lblEstadoSocio.setText(" ");
            JOptionPane.showMessageDialog(v, "No se encontró el socio.");
            return;
        }
        v.lblNombreSocio.setText(socio.nombre);
        if (Reglas.socioHabilitado(socio)) {
            v.lblEstadoSocio.setText("✓ Sin préstamos vencidos");
        } else {
            v.lblEstadoSocio.setText("✗ Tiene préstamos vencidos");
            JOptionPane.showMessageDialog(v, "El socio tiene préstamos vencidos. Registro bloqueado.", "Alerta",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void buscarLibro() {
        String texto = v.txtLibro.getText().trim();
        if (texto.isEmpty()) return;
        libro = libroDAO.buscar(texto);
        if (libro == null) {
            v.lblTituloLibro.setText(" ");
            v.lblEjemplar.setText(" ");
            v.lblEstadoLibro.setText(" ");
            JOptionPane.showMessageDialog(v, "No se encontró el libro.");
            return;
        }
        v.lblTituloLibro.setText(libro.titulo);
        v.lblEjemplar.setText("Ej. " + libro.ejemplar + "  (" + libro.codigo + ")");
        v.lblEstadoLibro.setText(libro.estado);
    }

    private void agregar() {
        String error = servicio.validarAgregar(libro, detalle);
        if (error != null) {
            JOptionPane.showMessageDialog(v, error);
            return;
        }
        LocalDate limite = calcularLimite();
        if (limite == null) return;
        detalle.add(libro);
        v.modeloDetalle.addRow(new Object[]{libro.codigo, libro.titulo, "Ej. " + libro.ejemplar, limite.format(F)});
    }

    // Fecha límite = fecha de préstamo + 7 días (regla en modelo.Reglas)
    private LocalDate calcularLimite() {
        try {
            LocalDate fecha = LocalDate.parse(v.txtFechaPrestamo.getText().trim(), F);
            LocalDate limite = Reglas.calcularFechaLimite(fecha);
            v.txtFechaLimite.setText(limite.format(F));
            return limite;
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(v, "Fecha inválida. Use el formato dd/MM/aaaa.");
            return null;
        }
    }

    private void registrar() {
        if (calcularLimite() == null) return;
        LocalDate fecha = LocalDate.parse(v.txtFechaPrestamo.getText().trim(), F);
        String error = servicio.registrar(socio, detalle, fecha);
        if (error != null) {
            JOptionPane.showMessageDialog(v, error);
            return;
        }
        JOptionPane.showMessageDialog(v, "Préstamo registrado correctamente.");
        limpiar();
    }

    private void limpiar() {
        socio = null;
        libro = null;
        detalle.clear();
        v.modeloDetalle.setRowCount(0);
        v.txtSocio.setText("");
        v.txtLibro.setText("");
        v.lblNombreSocio.setText(" ");
        v.lblEstadoSocio.setText(" ");
        v.lblTituloLibro.setText(" ");
        v.lblEjemplar.setText(" ");
        v.lblEstadoLibro.setText(" ");
        v.txtFechaPrestamo.setText(LocalDate.now().format(F));
        v.txtFechaLimite.setText(Reglas.calcularFechaLimite(LocalDate.now()).format(F));
    }
}
