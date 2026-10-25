package mvc;

import controlador.ControladorLogin;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import vista.Estilo;
import vista.VistaLogin;

public class Main {

    public static void main(String[] args) {
        // Si la base de datos falla, muestra el mensaje en una ventana
        Thread.setDefaultUncaughtExceptionHandler((hilo, error) ->
                JOptionPane.showMessageDialog(null, error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE));

        SwingUtilities.invokeLater(() -> {
            Estilo.instalar();
            new ControladorLogin(new VistaLogin(), Contexto.mysql()).iniciar();
        });
    }
}
