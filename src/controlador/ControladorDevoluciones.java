package controlador;

import dao.PrestamoDAO;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import modelo.Prestamo;
import modelo.Reglas;
import modelo.ServicioPrestamos;
import vista.PanelDevoluciones;

// PANTALLA 4: Registrar devolución
public class ControladorDevoluciones {

    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final PanelDevoluciones v;
    private final PrestamoDAO dao;
    private final ServicioPrestamos servicio;
    private Prestamo prestamo;

    public ControladorDevoluciones(PanelDevoluciones v, PrestamoDAO dao, ServicioPrestamos servicio) {
        this.v = v;
        this.dao = dao;
        this.servicio = servicio;
        v.btnBuscar.addActionListener(e -> buscar());
        v.txtBusqueda.addActionListener(e -> buscar());
        v.btnCancelar.addActionListener(e -> limpiar());
        v.btnConfirmar.addActionListener(e -> confirmar());
        limpiar();
    }

    private void buscar() {
        String texto = v.txtBusqueda.getText().trim();
        if (texto.isEmpty()) return;
        prestamo = dao.buscarActivo(texto);
        if (prestamo == null) {
            JOptionPane.showMessageDialog(v, "No hay un préstamo pendiente para ese código o DNI.");
            limpiar();
            return;
        }
        LocalDate hoy = LocalDate.now();
        long atraso = Reglas.diasAtraso(prestamo.fechaLimite, hoy);

        v.lblSocio.setText(prestamo.socio);
        v.lblLibro.setText(prestamo.titulo);
        v.lblEjemplar.setText(prestamo.codigo + " · Ej. " + prestamo.ejemplar);
        v.lblFechaPrestamo.setText(prestamo.fechaPrestamo.format(F));
        v.lblFechaLimite.setText(prestamo.fechaLimite.format(F));
        v.lblFechaHoy.setText(hoy.format(F));
        v.lblDias.setText(String.valueOf(atraso));
        v.lblEstadoAtraso.setText(atraso > 0 ? "Con atraso" : "A tiempo");
    }

    private void confirmar() {
        if (prestamo == null) {
            JOptionPane.showMessageDialog(v, "Busque primero el préstamo.");
            return;
        }
        servicio.devolver(prestamo, v.rbDanado.isSelected(), LocalDate.now());
        JOptionPane.showMessageDialog(v, "Devolución registrada.");
        limpiar();
    }

    private void limpiar() {
        prestamo = null;
        v.txtBusqueda.setText("");
        v.lblSocio.setText(" ");
        v.lblLibro.setText(" ");
        v.lblEjemplar.setText(" ");
        v.lblFechaPrestamo.setText(" ");
        v.lblFechaLimite.setText(" ");
        v.lblFechaHoy.setText(LocalDate.now().format(F));
        v.lblDias.setText("-");
        v.lblEstadoAtraso.setText(" ");
        v.rbBueno.setSelected(true);
    }
}
