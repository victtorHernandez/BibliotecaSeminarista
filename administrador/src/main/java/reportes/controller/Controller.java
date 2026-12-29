/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reportes.controller;

import Administrador.main.PanelAdminController;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.Box;
import reportes.model.ReportesDao;
import reportes.vista.Vista;
import reportes.vista.VistaReporteDetalle;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Font;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;

public class Controller implements ActionListener {

    private final Vista vista;
    private final ReportesDao dao;

    public Controller(Vista vista) {
        this.vista = vista;
        this.dao = new ReportesDao();

        if (this.vista.panelIz != null) {
            new PanelAdminController(this.vista.panelIz);
        }

        this.vista.reporte1.addActionListener(this);
        this.vista.reporte3.addActionListener(this);
        this.vista.reporte4.addActionListener(this);
        this.vista.reporte5.addActionListener(this);

        vincularMenuLateral(this.vista.panelIz);
    }

    private void vincularMenuLateral(Administrador.main.PanelIzquierdoAdmin panel) {
        panel.reportes.addActionListener(this);
        panel.roles.addActionListener(this);
        panel.usuario.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.reporte1) {
            abrirDetalleReporte("Reporte de Préstamos Activos", 1);
        }

        if (e.getSource() == vista.reporte5) {
            abrirDetalleReporte("Estado de Inventario", 5);
        }

    }

    private void abrirDetalleReporte(String titulo, int tipoReporte) {
        VistaReporteDetalle vDetalle = new VistaReporteDetalle();
        vDetalle.tituloDetalle.setText(titulo);

        vDetalle.panelIz.reportes.addActionListener(ev -> {
            vDetalle.dispose();
            vista.setVisible(true);
        });

        // Filtros
        vDetalle.bAplicarFiltros.addActionListener(ev -> {
            String fInicio = vDetalle.tFechaInicio.getText();
            String fFin = vDetalle.tFechaFin.getText();

            if (tipoReporte == 1) {
                vDetalle.modeloTabla.setRowCount(0);
                List<Object[]> datosFiltrados = dao.obtenerPrestamosPorFecha(fInicio, fFin);

                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                for (Object[] fila : datosFiltrados) {
                    String fechaP = (fila[4] != null) ? sdf.format(fila[4]) : "N/A";
                    String fechaD = (fila[5] != null) ? sdf.format(fila[5]) : "N/A";

                    vDetalle.modeloTabla.addRow(new Object[]{
                        fila[0], "LIB-" + fila[1], fila[2], fila[3],
                        fechaP, fechaD, fila[6], "Pendiente"
                    });
                }
            }
        });

        vDetalle.bGenerarPDF.addActionListener(ev -> {
            generarPDFDesdeTabla(vDetalle, titulo);
        });

        // Carga inicial de datos 
        if (tipoReporte == 1) {
            cargarDatosPrestamos(vDetalle);
        } else if (tipoReporte == 5) {
            cargarDatosInventario(vDetalle);
        }

        vDetalle.setVisible(true);
        vista.setVisible(false);
    }

    private void generarPDFDesdeTabla(VistaReporteDetalle vDetalle, String titulo) {
        com.itextpdf.text.Document documento = new com.itextpdf.text.Document();

        javax.swing.JFileChooser selector = new javax.swing.JFileChooser();
        selector.setDialogTitle("Guardar Reporte");
        selector.setSelectedFile(new java.io.File(titulo.replace(" ", "_") + ".pdf"));

        int seleccion = selector.showSaveDialog(vDetalle);

        if (seleccion == javax.swing.JFileChooser.APPROVE_OPTION) {
            try {
                java.io.File archivoElegido = selector.getSelectedFile();
                String ruta = archivoElegido.getAbsolutePath();

                if (!ruta.toLowerCase().endsWith(".pdf")) {
                    ruta += ".pdf";
                }

                PdfWriter.getInstance(documento, new FileOutputStream(ruta));
                documento.open();

                // Estilo del Titulo
                com.itextpdf.text.Font fuenteTitulo = new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.HELVETICA, 18, com.itextpdf.text.Font.BOLD);
                documento.add(new Paragraph(titulo, fuenteTitulo));
                documento.add(new Paragraph("Rango: " + vDetalle.tFechaInicio.getText() + " a " + vDetalle.tFechaFin.getText()));
                documento.add(new Chunk(" "));

                // Crear Tabla en PDF
                PdfPTable tablaPDF = new PdfPTable(vDetalle.modeloTabla.getColumnCount());
                tablaPDF.setWidthPercentage(100);

                // Encabezados de la tabla
                for (int i = 0; i < vDetalle.modeloTabla.getColumnCount(); i++) {
                    tablaPDF.addCell(vDetalle.modeloTabla.getColumnName(i));
                }

                // Datos de la tabla
                for (int i = 0; i < vDetalle.modeloTabla.getRowCount(); i++) {
                    for (int j = 0; j < vDetalle.modeloTabla.getColumnCount(); j++) {
                        Object valor = vDetalle.modeloTabla.getValueAt(i, j);
                        tablaPDF.addCell(valor != null ? valor.toString() : "");
                    }
                }

                documento.add(tablaPDF);
                documento.close();

                JOptionPane.showMessageDialog(vDetalle, "PDF guardado correctamente");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(vDetalle, "Error al crear el archivo: " + e.getMessage());
            }
        }
    }

    private void cargarDatosPrestamos(VistaReporteDetalle vDetalle) {
        vDetalle.modeloTabla.setRowCount(0);
        // Columnas 
        String[] colPrestamos = {"ID", "Cód. Libro", "Libro", "Usuario", "F. Préstamo", "F. Devolución", "Estado", "Observación"};
        vDetalle.modeloTabla.setColumnIdentifiers(colPrestamos);

        List<Object[]> datos = dao.obtenerPrestamosActivos();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        for (Object[] fila : datos) {
            String fechaPrestamo = (fila[4] != null) ? sdf.format(fila[4]) : "N/A";
            String fechaDevolucion = (fila[5] != null) ? sdf.format(fila[5]) : "N/A";

            vDetalle.modeloTabla.addRow(new Object[]{
                fila[0], "LIB-" + fila[1], fila[2], fila[3],
                fechaPrestamo, fechaDevolucion, fila[6], "Pendiente"
            });
        }
    }

    private void cargarDatosInventario(VistaReporteDetalle vDetalle) {
        vDetalle.modeloTabla.setRowCount(0);
        String[] colInventario = {"Título", "Autor", "ISBN", "Estado", "Ubicación"};
        vDetalle.modeloTabla.setColumnIdentifiers(colInventario);

        List<String[]> datos = dao.obtenerEstadoInventario();
        for (String[] fila : datos) {
            vDetalle.modeloTabla.addRow(fila);
        }
    }
}
