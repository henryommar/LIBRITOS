package controlador;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import dao.PrestamoDAO;
import dao.SocioDAO;
import modelo.ServicioSocios;
import modelo.Socio;
import vista.PanelSocios;

// PANTALLA 5: Gestión de socios
public class ControladorSocios {

    private final PanelSocios v;
    private final SocioDAO dao;
    private final PrestamoDAO prestamoDAO;
    private final ServicioSocios servicio;
    private List<Socio> socios = new ArrayList<>();
    private Socio editando; // null = socio nuevo

    public ControladorSocios(PanelSocios v, SocioDAO dao, PrestamoDAO prestamoDAO, ServicioSocios servicio) {
        this.v = v;
        this.dao = dao;
        this.prestamoDAO = prestamoDAO;
        this.servicio = servicio;
        v.btnBuscar.addActionListener(e -> cargar());
        v.txtBuscar.addActionListener(e -> cargar());
        v.btnNuevo.addActionListener(e -> nuevo());
        v.btnEditar.addActionListener(e -> editar());
        v.btnHistorial.addActionListener(e -> historial());
        v.btnGuardar.addActionListener(e -> guardar());
    }

    public void cargar() {
        socios = dao.listar(v.txtBuscar.getText().trim());
        v.modeloSocios.setRowCount(0);
        for (Socio s : socios) {
            v.modeloSocios.addRow(new Object[]{s.dni, s.nombre, s.telefono, s.estado});
        }
    }

    private Socio seleccionado() {
        int fila = v.tblSocios.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(v, "Seleccione un socio de la tabla.");
            return null;
        }
        return socios.get(fila);
    }

    private void nuevo() {
        editando = null;
        v.txtDni.setText("");
        v.txtNombre.setText("");
        v.txtTelefono.setText("");
        v.txtDireccion.setText("");
        v.txtDni.requestFocus();
    }

    private void editar() {
        Socio s = seleccionado();
        if (s == null) return;
        editando = s;
        v.txtDni.setText(s.dni);
        v.txtNombre.setText(s.nombre);
        v.txtTelefono.setText(s.telefono == null ? "" : s.telefono);
        v.txtDireccion.setText(s.direccion == null ? "" : s.direccion);
    }

    private void historial() {
        Socio s = seleccionado();
        if (s == null) return;
        List<String> lineas = prestamoDAO.historial(s.id);
        JTextArea area = new JTextArea(lineas.isEmpty() ? "Sin préstamos registrados." : String.join("\n", lineas), 12, 60);
        area.setEditable(false);
        JOptionPane.showMessageDialog(v, new JScrollPane(area), "Historial de " + s.nombre, JOptionPane.PLAIN_MESSAGE);
    }

    private void guardar() {
        Socio s = new Socio(editando == null ? 0 : editando.id, v.txtDni.getText().trim(),
                v.txtNombre.getText().trim(), v.txtTelefono.getText().trim(), v.txtDireccion.getText().trim(),
                editando == null ? "Activo" : editando.estado);
        String error = servicio.guardar(s);
        if (error != null) {
            JOptionPane.showMessageDialog(v, error);
            return;
        }
        JOptionPane.showMessageDialog(v, "Socio guardado.");
        nuevo();
        cargar();
    }
}
