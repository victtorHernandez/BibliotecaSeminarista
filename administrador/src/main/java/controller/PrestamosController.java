package controller;


import java.util.List;
import javax.swing.table.DefaultTableModel;
import modelo.Prestamos;
import modelo.PrestamosDao;
import vistas.PrestamosVista;

public class PrestamosController {

    private PrestamosDao dao;
    private PrestamosVista vista;
    private int usuarioId;

    public PrestamosController(PrestamosVista vista, int usuarioId) {
        this.vista = vista;
        this.dao = new PrestamosDao();
        this.usuarioId = usuarioId;
    }

    public void cargarPrestamosUsuario() {

        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // solo lectura
            }
        };

        model.addColumn("ID");
        model.addColumn("Material ID");
        model.addColumn("Bibliotecario ID");
        model.addColumn("Fecha Préstamo");
        model.addColumn("Fecha Estimada");
        model.addColumn("Fecha Real");
        model.addColumn("Estado");

        List<Prestamos> lista = dao.listarPorUsuario(usuarioId);

        for (Prestamos p : lista) {
            model.addRow(new Object[]{
                p.getPrestamoId(),
                p.getMaterial_id(),
                p.getBibliotecario_id(),
                p.getFecha_prestamo(),
                p.getFecha_devolucion_estimada(),
                p.getFecha_devolucion_real() != null ? p.getFecha_devolucion_real() : "Pendiente",
                p.getEstado()
            });
        }

        vista.mostrarTabla(model);
    }
}