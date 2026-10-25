package controlador;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import dao.ReporteDAO;
import vista.PanelReportes;

// PANTALLA 6: Reportes de gestión
public class ControladorReportes {

    private static final DateTimeFormatter F = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final PanelReportes v;
    private final ReporteDAO dao;
    private int tipo = 1; // 0 = rotación, 1 = más solicitados, 2 = vencidos

    public ControladorReportes(PanelReportes v, ReporteDAO dao) {
        this.v = v;
        this.dao = dao;
        LocalDate hoy = LocalDate.now();
        v.txtDesde.setText(hoy.withDayOfMonth(1).format(F));
        v.txtHasta.setText(hoy.format(F));

        v.btnRotacion.addActionListener(e -> {
            tipo = 0;
            generar();
        });
        v.btnMasSolicitados.addActionListener(e -> {
            tipo = 1;
            generar();
        });
        v.btnVencidos.addActionListener(e -> {
            tipo = 2;
            generar();
        });
        v.btnGenerar.addActionListener(e -> generar());
        v.btnExportarPdf.addActionListener(e ->
                JOptionPane.showMessageDialog(v, "Exportar a PDF: pendiente para la siguiente etapa."));
    }

    public void generar() {
        LocalDate desde, hasta;
        try {
            desde = LocalDate.parse(v.txtDesde.getText().trim(), F);
            hasta = LocalDate.parse(v.txtHasta.getText().trim(), F);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(v, "Fechas inválidas. Use el formato dd/MM/aaaa.");
            return;
        }

        List<Object[]> filas;
        String titulo;
        String[] columnas;
        if (tipo == 0) {
            filas = dao.rotacion(desde, hasta);
            titulo = "Rotación de inventario";
            columnas = new String[]{"N.º", "Categoría", "Ejemplares", "Préstamos"};
            v.marcarTab(v.btnRotacion);
        } else if (tipo == 1) {
            filas = dao.masSolicitados(desde, hasta);
            titulo = "Libros más solicitados";
            columnas = new String[]{"N.º", "Título", "Autor", "Préstamos"};
            v.marcarTab(v.btnMasSolicitados);
        } else {
            filas = dao.vencidos();
            titulo = "Préstamos vencidos (días de atraso)";
            columnas = new String[]{"N.º", "Socio", "Libro", "Fecha límite", "Días de atraso"};
            v.marcarTab(v.btnVencidos);
        }

        // Tabla (agrega la columna N.º) y datos del gráfico (primera columna = etiqueta, última = valor)
        Object[][] datos = new Object[filas.size()][];
        List<String> etiquetas = new ArrayList<>();
        List<Integer> valores = new ArrayList<>();
        for (int i = 0; i < filas.size(); i++) {
            Object[] f = filas.get(i);
            Object[] fila = new Object[f.length + 1];
            fila[0] = i + 1;
            System.arraycopy(f, 0, fila, 1, f.length);
            datos[i] = fila;
            etiquetas.add(String.valueOf(f[0]));
            valores.add(((Number) f[f.length - 1]).intValue());
        }
        v.mostrar(titulo, columnas, datos, etiquetas, valores);
    }
}
