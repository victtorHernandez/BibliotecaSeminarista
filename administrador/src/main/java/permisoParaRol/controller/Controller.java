/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package permisoParaRol.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import permisoParaRol.model.RolDao;
import permisoParaRol.vista.Vista;
import permisoParaRol.vista.VistaCambioRol;
import Administrador.main.PanelAdminController;
/**
 *
 * @author USUARIO
 */

public class Controller implements ActionListener {

    private final Vista vista;
    private final RolDao dao;

    public Controller(Vista vista) {
        this.vista = vista;
        this.dao = new RolDao();

        // los botones del panel izquierdo funcionen dentro de esta vista
        if (this.vista.panelIz != null) {
            new PanelAdminController(this.vista.panelIz);
        }

        cargarTabla(dao.listarUsuarios());

        this.vista.bBuscar.addActionListener(this);
        this.vista.bMostrarTodos.addActionListener(this);
        this.vista.bVolver.addActionListener(this);
        this.vista.bCambiarEstado.addActionListener(this);

        configurarSeleccionTabla();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //  el boton de Activar/Desactivar
        if (e.getSource() == vista.bCambiarEstado) {
            int fila = vista.tablaUsuarios.getSelectedRow();
            if (fila != -1) {
                String estadoActual = vista.tablaUsuarios.getValueAt(fila, 4).toString();
                String documento = vista.tablaUsuarios.getValueAt(fila, 5).toString();
                solicitarCambioEstado(documento, estadoActual);
            } else {
                JOptionPane.showMessageDialog(vista, "Por favor, seleccione un usuario de la tabla.");
            }
        }

        //  busqueda por documento o correo
        if (e.getSource() == vista.bBuscar) {
            String criterio = vista.tBusqueda.getText().trim();
            if (!criterio.isEmpty() && !criterio.equals("Ingrese número de documento o correo electrónico")) {
                cargarTabla(dao.buscarUsuario(criterio));
            } else {
                JOptionPane.showMessageDialog(vista, "Por favor ingrese un criterio de búsqueda.");
            }
        }

        // Refrescar tabla con todos los registros
        if (e.getSource() == vista.bMostrarTodos) {
            cargarTabla(dao.listarUsuarios());
            vista.tBusqueda.setText("Ingrese número de documento o correo electrónico");
            vista.bCambiarEstado.setText("Seleccione un usuario");
        }

        // Cerrar la ventana actual
        if (e.getSource() == vista.bVolver) {
            this.vista.dispose();
        }
    }

    private void cargarTabla(List<Object[]> datos) {
        DefaultTableModel modelo = (DefaultTableModel) vista.modeloTabla;
        modelo.setRowCount(0); // Limpiar tabla antes de cargar
        for (Object[] fila : datos) {
            modelo.addRow(fila);
        }
    }

    private void solicitarCambioEstado(String documento, String estadoActual) {
        String nuevoEstado = estadoActual.equalsIgnoreCase("activo") ? "inactivo" : "activo";

        int confirmar = JOptionPane.showConfirmDialog(vista,
                "¿Desea cambiar el estado del usuario " + documento + " a " + nuevoEstado + "?",
                "Confirmar Acción", JOptionPane.YES_NO_OPTION);

        if (confirmar == JOptionPane.YES_OPTION) {
            if (dao.actualizarEstado(documento, nuevoEstado)) {
                JOptionPane.showMessageDialog(vista, "¡Estado actualizado con éxito!");
                cargarTabla(dao.listarUsuarios()); // Refrescar
                vista.bCambiarEstado.setText("Seleccione un usuario");
            } else {
                JOptionPane.showMessageDialog(vista, "Error al actualizar en la base de datos.");
            }
        }
    }

    private void configurarSeleccionTabla() {
        vista.tablaUsuarios.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = vista.tablaUsuarios.getSelectedRow();
                if (fila != -1) {

                    String estado = vista.tablaUsuarios.getValueAt(fila, 4).toString();
                    vista.bCambiarEstado.setText(estado.equalsIgnoreCase("activo") ? "Desactivar Cuenta" : "Reactivar Cuenta");

                    if (e.getClickCount() == 2) {
                        String nombre = vista.tablaUsuarios.getValueAt(fila, 0).toString();
                        String correo = vista.tablaUsuarios.getValueAt(fila, 1).toString();
                        String rolActual = vista.tablaUsuarios.getValueAt(fila, 2).toString();
                        abrirDialogoCambio(nombre, correo, rolActual);
                    }
                }
            }
        });
    }

    private void abrirDialogoCambio(String nombre, String correo, String rolActual) {
        VistaCambioRol dialogo = new VistaCambioRol(vista, nombre, correo, rolActual);

        dialogo.bGuardar.addActionListener(ev -> {
            String nombreRolSeleccionado = (String) dialogo.comboRoles.getSelectedItem();

            //  ID segun el rol seleccionado
            int nuevoRolId = 3;
            if ("Administrador".equals(nombreRolSeleccionado)) {
                nuevoRolId = 1;
            } else if ("Bibliotecario".equals(nombreRolSeleccionado)) {
                nuevoRolId = 2;
            }

            if (dao.actualizarRol(correo, nuevoRolId)) {
                JOptionPane.showMessageDialog(dialogo, "¡Rol de " + nombre + " actualizado!");
                dialogo.dispose();
                cargarTabla(dao.listarUsuarios()); // Refrescar tabla principal
            } else {
                JOptionPane.showMessageDialog(dialogo, "Error al actualizar el rol.");
            }
        });

        dialogo.setVisible(true);
    }
}
