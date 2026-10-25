package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.prefs.Preferences;
import javax.swing.JOptionPane;
import mvc.Contexto;
import vista.VistaCatalogo;
import vista.VistaLogin;
import vista.VistaPrincipal;

// PANTALLA 1: Inicio de sesión
public class ControladorLogin implements ActionListener {

    private final VistaLogin vista;
    private final Contexto ctx;
    // Guarda la opción "Recordarme" en el equipo
    private final Preferences prefs = Preferences.userNodeForPackage(ControladorLogin.class);

    public ControladorLogin(VistaLogin vista, Contexto ctx) {
        this.vista = vista;
        this.ctx = ctx;
        vista.btnIngresar.addActionListener(this);
        vista.btnVerCatalogo.addActionListener(this);
    }

    public void iniciar() {
        if (prefs.getBoolean("recordar", false)) {
            abrirPrincipal(); // sesión recordada: entra directo
        } else {
            vista.setVisible(true);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnIngresar) {
            ingresar();
        } else {
            abrirCatalogo();
        }
    }

    private void ingresar() {
        String usuario = vista.txtUsuario.getText().trim();
        String clave = new String(vista.txtContrasena.getPassword());
        if (usuario.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingrese usuario y contraseña.");
            return;
        }
        if (ctx.acceso.autenticar(usuario, clave)) {
            prefs.putBoolean("recordar", vista.chkRecordarme.isSelected());
            abrirPrincipal();
        } else {
            JOptionPane.showMessageDialog(vista, "Usuario o contraseña incorrectos.");
        }
    }

    // Pantalla 3 en adelante (panel del personal)
    private void abrirPrincipal() {
        vista.setVisible(false);
        new ControladorPrincipal(new VistaPrincipal(), ctx, this::cerrarSesion).iniciar();
    }

    private void cerrarSesion() {
        prefs.putBoolean("recordar", false);
        vista.limpiar();
        vista.setVisible(true);
    }

    // Pantalla 2: catálogo sin pedir clave
    private void abrirCatalogo() {
        final VistaCatalogo catalogo = new VistaCatalogo();
        new ControladorCatalogo(catalogo.panel, ctx.libroDAO).cargar();
        ActionListener volver = ev -> {
            catalogo.dispose();
            vista.setVisible(true);
        };
        catalogo.btnInicio.addActionListener(volver);
        catalogo.btnAcceso.addActionListener(volver);
        vista.setVisible(false);
        catalogo.setVisible(true);
    }
}
