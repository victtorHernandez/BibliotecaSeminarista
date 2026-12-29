/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioReservas.controller;

/**
 *
 * @author USUARIO
 */


import bibliotecario.main.NavigationController;

import bibliotecarioReservas.vista.Vista;
import bibliotecarioReservas.model.Reservas;
import bibliotecarioReservas.model.ReservasDao;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Controller implements ActionListener {

    private Vista vista;
    private ReservasDao dao;

    public Controller(Vista vista) {
        this.vista = vista;
        this.dao = new ReservasDao();
        this.vista.btnRegistrarPrestamo.addActionListener(this);

        NavigationController nav = new NavigationController(vista);

        vista.panelIz.catalogo.setActionCommand("NAV_CATALOGO");
        vista.panelIz.reservas.setActionCommand("NAV_RESERVAS");
        vista.panelIz.devoluciones.setActionCommand("NAV_DEVOLUCIONES");
        vista.panelIz.actualizar.setActionCommand("NAV_ACTUALIZAR");
        vista.panelIz.actualizarEjemplar.setActionCommand("NAV_INVENTARIO");
        vista.panelIz.agregarEjemplar.setActionCommand("NAV_GESTION");

        vista.panelIz.catalogo.addActionListener(nav);
        vista.panelIz.reservas.addActionListener(nav);
        vista.panelIz.devoluciones.addActionListener(nav);
        vista.panelIz.actualizar.addActionListener(nav);
        vista.panelIz.actualizarEjemplar.addActionListener(nav);
        vista.panelIz.agregarEjemplar.addActionListener(nav);

        refrescarDashboard();
        listarReservas();
        listarPrestamos();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnRegistrarPrestamo) {
            registrarNuevoPrestamo();
        }
    }

    private void registrarNuevoPrestamo() {
        String usuario = vista.tUsuarioPrestamo.getText().trim();
        String libro = vista.tLibroPrestamo.getText().trim();

        // generar fechas automaticamente
        java.time.LocalDate hoy = java.time.LocalDate.now();
        java.time.LocalDate vencimiento = hoy.plusDays(7); // El prestamo dura una semana

        String fechaP = hoy.toString();// Formato AAAA-MM-DD
        String fechaV = vencimiento.toString();

        if (usuario.isEmpty() || usuario.equals("ID Usuario") || libro.isEmpty() || libro.equals("Código Libro")) {
            JOptionPane.showMessageDialog(vista, "Debe ingresar el ID del usuario y el código del libro.");
            return;
        }

        boolean exito = dao.guardarPrestamo(usuario, libro, fechaP, fechaV);

        if (exito) {
            JOptionPane.showMessageDialog(vista, "Préstamo registrado exitosamente");
            limpiarCampos();
            refrescarDashboard();
            listarPrestamos();
            listarReservas();
        }
    }

    private void limpiarCampos() {
        vista.tUsuarioPrestamo.setText("ID Usuario");
        vista.tLibroPrestamo.setText("Código Libro");
    }

    public void refrescarDashboard() {
        int[] conteos = dao.obtenerContadoresDashboard();

        vista.lblCantActivos.setText(String.valueOf(conteos[0]));
        vista.lblCantHoy.setText(String.valueOf(conteos[1]));
        vista.lblCantVencidos.setText(String.valueOf(conteos[2]));
        vista.lblCantPorVencer.setText(String.valueOf(conteos[3]));
    }

    public void listarPrestamos() {
        List<Object[]> lista = dao.listarPrestamosRecientes();
        DefaultTableModel modelo = (DefaultTableModel) vista.tablaPrestamosRecientes.getModel();
        modelo.setRowCount(0);
        for (Object[] fila : lista) {
            modelo.addRow(fila);
        }
    }

    public void listarReservas() {
        List<Reservas> lista = dao.listarReservasPendientes();
        DefaultTableModel modelo = (DefaultTableModel) vista.tablaReservasPendientes.getModel();
        modelo.setRowCount(0);

        for (Reservas res : lista) {
            Object[] objeto = {
                res.getCodigo(),
                res.getTituloLibro(),
                res.getNombreUsuario(),
                res.getFechaReserva(),
                res.getEstado()
            };
            modelo.addRow(objeto);
        }
    }
}
