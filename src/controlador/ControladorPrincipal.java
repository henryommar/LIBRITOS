package controlador;

import mvc.Contexto;
import vista.VistaPrincipal;

// Menú lateral: cambia de pantalla y crea el controlador de cada una
public class ControladorPrincipal {

    private final VistaPrincipal v;

    public ControladorPrincipal(VistaPrincipal v, Contexto ctx, Runnable alCerrarSesion) {
        this.v = v;

        new ControladorPrestamos(v.panelPrestamos, ctx.socioDAO, ctx.libroDAO, ctx.prestamos);
        new ControladorDevoluciones(v.panelDevoluciones, ctx.prestamoDAO, ctx.prestamos);
        final ControladorCatalogo catalogo = new ControladorCatalogo(v.panelCatalogo, ctx.libroDAO);
        final ControladorSocios socios = new ControladorSocios(v.panelSocios, ctx.socioDAO, ctx.prestamoDAO, ctx.socios);
        final ControladorReportes reportes = new ControladorReportes(v.panelReportes, ctx.reporteDAO);

        v.btnPrestamos.addActionListener(e -> v.mostrar("prestamos", v.btnPrestamos));
        v.btnDevoluciones.addActionListener(e -> v.mostrar("devoluciones", v.btnDevoluciones));
        v.btnCatalogo.addActionListener(e -> {
            v.mostrar("catalogo", v.btnCatalogo);
            catalogo.cargar();
        });
        v.btnSocios.addActionListener(e -> {
            v.mostrar("socios", v.btnSocios);
            socios.cargar();
        });
        v.btnReportes.addActionListener(e -> {
            v.mostrar("reportes", v.btnReportes);
            reportes.generar();
        });
        v.btnCerrarSesion.addActionListener(e -> {
            v.dispose();
            alCerrarSesion.run();
        });
    }

    public void iniciar() {
        v.mostrar("prestamos", v.btnPrestamos);
        v.setVisible(true);
    }
}
