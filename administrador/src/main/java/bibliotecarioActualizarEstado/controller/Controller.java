/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioActualizarEstado.controller;


/**
 *
 * @author USUARIO
 */
import bibliotecario.main.NavigationController;
import bibliotecarioActualizarEstado.vista.Vista;
import bibliotecarioActualizarEstado.model.ActualizarEstado;
import bibliotecarioActualizarEstado.model.ActualizarEstadoDao; 
import java.awt.Color;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import java.awt.Image;
import javax.swing.ImageIcon;

public class Controller implements ActionListener {

    public Vista vista;
    public ActualizarEstadoDao dao = new ActualizarEstadoDao();
    private String materialId = "";
    private String estadoSeleccionado = "";

    public Controller(Vista v) {
        this.vista = v;

        this.vista.bbuscar.addActionListener(this);
        this.vista.bActualizar.addActionListener(this);
        this.vista.bDisponible.addActionListener(this);
        this.vista.bPrestado.addActionListener(this);
        this.vista.bReservado.addActionListener(this);
        this.vista.bMantenimiento.addActionListener(this);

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
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // busacr
        if (e.getSource() == vista.bbuscar) {
            ejecutarBusqueda();
        }

        if (e.getSource() == vista.bDisponible) {
            seleccionarEstado("disponible", vista.bDisponible);
        } else if (e.getSource() == vista.bPrestado) {
            seleccionarEstado("prestado", vista.bPrestado);
        } else if (e.getSource() == vista.bReservado) {
            seleccionarEstado("reservado", vista.bReservado);
        } else if (e.getSource() == vista.bMantenimiento) {
            seleccionarEstado("mantenimiento", vista.bMantenimiento);
        }

        if (e.getSource() == vista.bActualizar) {
            ejecutarActualizacion();
        }
    }

    private void ejecutarBusqueda() {
        String busqueda = vista.tbusqueda.getText().trim();
        if (busqueda.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese un ID o título");
            return;
        }

        String[] datos = dao.buscarMaterial(busqueda);
        if (datos == null) {
            JOptionPane.showMessageDialog(null, "Material no encontrado");
            return;
        }

        materialId = datos[0];
        vista.lTitulo.setText("<html><b>" + datos[1] + "</b></html>");
        vista.lId.setText("ID: " + String.format("%05d", Integer.parseInt(datos[0])));
        vista.lAutor.setText(datos[2]);
        vista.lEditorial.setText(datos[3]);
        vista.lDewey.setText(datos[6]);
        vista.lEstadoActual.setText(datos[4]);

        // imagen
        if (datos[5] != null && !datos[5].isEmpty()) {
            try {
                Image img = new ImageIcon(datos[5]).getImage()
                        .getScaledInstance(100, 140, Image.SCALE_SMOOTH);
                vista.limagen.setIcon(new ImageIcon(img));
            } catch (Exception ex) {
                vista.limagen.setIcon(null);
            }
        } else {
            vista.limagen.setIcon(null);
        }

        resetBotones();
        resaltarEstado(datos[4]);
        vista.panelResultado.setVisible(true);
        vista.revalidate();
        vista.repaint();
    }

    private void ejecutarActualizacion() {
        if (materialId.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Primero busque un material");
            return;
        }
        if (estadoSeleccionado.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Seleccione un nuevo estado");
            return;
        }
        if (vista.taMotivo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El motivo es obligatorio");
            return;
        }

        ActualizarEstado a = new ActualizarEstado(materialId, estadoSeleccionado, vista.taMotivo.getText().trim(), "1");

        if (dao.actualizarEstado(a) > 0) {
            JOptionPane.showMessageDialog(null, "Estado actualizado con éxito");
            vista.lEstadoActual.setText(estadoSeleccionado);
            vista.taMotivo.setText("");
            estadoSeleccionado = "";
            resetBotones();
        }
    }

    private void seleccionarEstado(String estado, javax.swing.JButton boton) {
        this.estadoSeleccionado = estado;
        resetBotones();
        resaltarBoton(boton);
    }

    private void resaltarBoton(javax.swing.JButton b) {
        b.setBackground(new Color(0xC4882A));
        b.setForeground(Color.WHITE);
    }

    private void resetBotones() {
        for (javax.swing.JButton b : new javax.swing.JButton[]{
            vista.bDisponible, vista.bPrestado, vista.bReservado, vista.bMantenimiento}) {
            b.setBackground(Color.WHITE);
            b.setForeground(new Color(0x401F13));
        }
    }

    private void resaltarEstado(String estado) {
        switch (estado.toLowerCase()) {
            case "disponible" ->
                resaltarBoton(vista.bDisponible);
            case "prestado" ->
                resaltarBoton(vista.bPrestado);
            case "reservado" ->
                resaltarBoton(vista.bReservado);
            case "mantenimiento" ->
                resaltarBoton(vista.bMantenimiento);
        }
    }
}
