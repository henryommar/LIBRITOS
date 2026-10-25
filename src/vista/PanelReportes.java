
package vista;

import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

// PANTALLA 6: Reportes de gestión
public class PanelReportes extends JPanel {

    public Boton btnRotacion =
            Estilo.boton("Rotación de inventario", false);
    public Boton btnMasSolicitados =
            Estilo.boton("Libros más solicitados", true);
    public Boton btnVencidos =
            Estilo.boton("Préstamos vencidos", false);

    public JButton btnExportarPdf =
            Estilo.boton("Exportar PDF", false);
    public JButton btnExportarExcel =
            Estilo.boton("Exportar Excel", false);

    public JTextField txtDesde = Estilo.campo(8, "dd/MM/aaaa");
    public JTextField txtHasta = Estilo.campo(8, "dd/MM/aaaa");
    public JButton btnGenerar = Estilo.botonAcento("GENERAR");

    public JLabel lblTituloReporte = Estilo.etiqueta(
            "Libros más solicitados",
            Estilo.SUBTITULO,
            Estilo.PRIMARIO
    );

    public GraficoBarras grafico = new GraficoBarras();
    public DefaultTableModel modeloReporte = Estilo.modelo("N.º");
    public JTable tblReporte = new JTable(modeloReporte);

    public PanelReportes() {
        setLayout(new BorderLayout(0, 16));
        setBackground(Estilo.FONDO);
        setBorder(new EmptyBorder(24, 28, 20, 28));

        txtDesde.setPreferredSize(new Dimension(130, 40));
        txtHasta.setPreferredSize(new Dimension(130, 40));

        JPanel tabs = Estilo.panel(
                new FlowLayout(FlowLayout.LEFT, 10, 0)
        );
        tabs.add(btnRotacion);
        tabs.add(btnMasSolicitados);
        tabs.add(btnVencidos);

        JPanel fechas = Estilo.panel(
                new FlowLayout(FlowLayout.LEFT, 10, 0)
        );
        fechas.add(Estilo.etiqueta(
                "Desde", Estilo.TEXTO, Estilo.GRIS
        ));
        fechas.add(txtDesde);
        fechas.add(Estilo.etiqueta(
                "Hasta", Estilo.TEXTO, Estilo.GRIS
        ));
        fechas.add(txtHasta);
        fechas.add(btnGenerar);

        // Botones de exportación
        JPanel exportaciones = Estilo.panel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        exportaciones.add(btnExportarPdf);
        exportaciones.add(btnExportarExcel);

        JPanel filaFechas = Estilo.panel(new BorderLayout());
        filaFechas.add(fechas, BorderLayout.WEST);
        filaFechas.add(exportaciones, BorderLayout.EAST);

        Tarjeta filtros = new Tarjeta(
                new GridLayout(0, 1, 0, 12), 10
        );
        filtros.add(tabs);
        filtros.add(filaFechas);

        JPanel arriba = Estilo.panel(new BorderLayout(0, 14));
        arriba.add(
                Estilo.encabezado(
                        "Reportes de gestión",
                        "Analiza el movimiento de la biblioteca por periodo"
                ),
                BorderLayout.NORTH
        );
        arriba.add(filtros, BorderLayout.CENTER);

        Tarjeta tarjetaGrafico =
                new Tarjeta(new BorderLayout(0, 8), 12);
        tarjetaGrafico.add(
                lblTituloReporte, BorderLayout.NORTH
        );
        tarjetaGrafico.add(grafico, BorderLayout.CENTER);

        Tarjeta tarjetaTabla =
                new Tarjeta(new BorderLayout(), 8);
        tarjetaTabla.add(
                Estilo.tabla(tblReporte), BorderLayout.CENTER
        );

        JPanel centro = Estilo.panel(
                new GridLayout(2, 1, 0, 16)
        );
        centro.add(tarjetaGrafico);
        centro.add(tarjetaTabla);

        add(arriba, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);

        // Conectar el botón de exportación a Excel
        btnExportarExcel.addActionListener(
                e -> exportarReporteExcel()
        );
    }

    // Resalta la pestaña activa
    public void marcarTab(JButton activo) {
        for (Boton b : new Boton[]{
                btnRotacion, btnMasSolicitados, btnVencidos
        }) {
            b.setEstilo(
                    b == activo ? Boton.PRIMARIO : Boton.OUTLINE
            );
        }
    }

    // Actualiza la tabla y el gráfico del reporte
    public void mostrar(
            String titulo,
            String[] columnas,
            Object[][] filas,
            List<String> etiquetas,
            List<Integer> valores
    ) {
        lblTituloReporte.setText(titulo);
        modeloReporte.setDataVector(filas, columnas);
        grafico.setDatos(etiquetas, valores);
    }

    // Exporta la tabla visible a un archivo Excel
    public void exportarReporteExcel() {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Guardar reporte Excel");
        selector.setSelectedFile(
                new File("Reporte_Libritos.xlsx")
        );

        int opcion = selector.showSaveDialog(this);

        if (opcion != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File archivo = selector.getSelectedFile();

        if (!archivo.getName().toLowerCase().endsWith(".xlsx")) {
            archivo = new File(
                    archivo.getAbsolutePath() + ".xlsx"
            );
        }

        try (Workbook libro = new XSSFWorkbook()) {
            Sheet hoja = libro.createSheet("Reporte");

            // Estilo de los encabezados
            CellStyle estiloEncabezado =
                    libro.createCellStyle();

            org.apache.poi.ss.usermodel.Font fuente =
                    libro.createFont();
            fuente.setBold(true);
            estiloEncabezado.setFont(fuente);

            // Encabezados de las columnas
            Row encabezado = hoja.createRow(0);

            for (int columna = 0;
                 columna < modeloReporte.getColumnCount();
                 columna++) {

                Cell celda = encabezado.createCell(columna);
                celda.setCellValue(
                        modeloReporte.getColumnName(columna)
                );
                celda.setCellStyle(estiloEncabezado);
            }

            // Filas de datos
            for (int fila = 0;
                 fila < modeloReporte.getRowCount();
                 fila++) {

                Row filaExcel = hoja.createRow(fila + 1);

                for (int columna = 0;
                     columna < modeloReporte.getColumnCount();
                     columna++) {

                    Cell celda = filaExcel.createCell(columna);
                    Object valor = modeloReporte.getValueAt(
                            fila, columna
                    );

                    celda.setCellValue(
                            valor == null ? "" : valor.toString()
                    );
                }
            }

            // Ajustar ancho de las columnas
            for (int columna = 0;
                 columna < modeloReporte.getColumnCount();
                 columna++) {
                hoja.autoSizeColumn(columna);
            }

            // Guardar el archivo Excel
            try (FileOutputStream salida =
                         new FileOutputStream(archivo)) {
                libro.write(salida);
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Reporte Excel exportado correctamente.",
                    "Exportación completada",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error al exportar Excel: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
