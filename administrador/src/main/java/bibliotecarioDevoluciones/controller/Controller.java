/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioDevoluciones.controller;

/**
 *
 * @author USUARIO
 */
import bibliotecario.main.NavigationController;
import bibliotecarioDevoluciones.model.Devoluciones;
import bibliotecarioDevoluciones.model.DevolucionesDao;
import bibliotecarioDevoluciones.vista.Vista;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Controller implements ActionListener {

    public DevolucionesDao dao = new DevolucionesDao();
    public Devoluciones d = new Devoluciones();
    public Vista vista;

    private String estadoFisico = "Buen estado";

    public Controller(Vista v) {
        this.vista = v;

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
        vista.panelIz.agregarEjemplar.addActionListener(nav);;

        vista.bBuscarDev.addActionListener(this);
        vista.bConfirmarDev.addActionListener(this);
        vista.bBuenEstado.addActionListener(this);
        vista.bDanosMenores.addActionListener(this);

        cargarImagenDefault();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.bBuscarDev) {
            ejecutarBusqueda();
        }

        if (e.getSource() == vista.bBuenEstado) {
            actualizarInterfazEstado("Buen estado", new Color(0xA8E6A3), Color.WHITE);
        }

        if (e.getSource() == vista.bDanosMenores) {
            actualizarInterfazEstado("Daños menores", new Color(0xFFC0CB), Color.WHITE);
        }

        if (e.getSource() == vista.bConfirmarDev) {
            confirmarDevolucion();
        }
    }

    private void actualizarInterfazEstado(String estado, Color colorActivo, Color colorInactivo) {
        estadoFisico = estado;
        if (estado.equals("Buen estado")) {
            vista.bBuenEstado.setBackground(colorActivo);
            vista.bDanosMenores.setBackground(colorInactivo);
        } else {
            vista.bDanosMenores.setBackground(colorActivo);
            vista.bBuenEstado.setBackground(colorInactivo);
        }
    }

    private void ejecutarBusqueda() {
        String texto = vista.tBusquedaDev.getText().trim();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingrese un título para buscar");
            return;
        }

        List<Devoluciones> lista = dao.buscarPorTitulo(texto);

        if (lista != null && !lista.isEmpty()) {
            d = lista.get(0);

            vista.jTitulo.setText("Título: " + d.getTitulo());
            vista.jautor.setText("Autor: " + d.getAutor());
            vista.subregistro.setText(d.getNombreUsuario() + " " + d.getApellidoUsuario());
            vista.lFechaPrestamo.setText(d.getFechaPrestamo());
            vista.lFechaLimite.setText(d.getFechaLimite());

            String retraso = calcularRetraso(d.getFechaLimite());
            vista.lDiasRetraso.setText(retraso);

            if (!retraso.equals("A tiempo") && !retraso.equals("-")) {
                vista.lAlertRetraso.setText("¡EL PRÉSTAMO TIENE RETRASO!");
                vista.lAlertRetraso.setForeground(Color.RED);
            } else {
                vista.lAlertRetraso.setText("");
            }

            gestionarCargaImagen(d.getImagen());

        } else {
            JOptionPane.showMessageDialog(null, "No se encontró ningún préstamo activo para: " + texto);
            limpiarFormulario();
        }
    }

    private void gestionarCargaImagen(String ruta) {
        if (ruta == null || ruta.isEmpty()) {
            cargarImagenDefault();
            return;
        }

        try {
            File file = new File(ruta);
            if (file.exists()) {
                ImageIcon icon = new ImageIcon(ruta);

                Image img = icon.getImage().getScaledInstance(120, 160, Image.SCALE_SMOOTH);
                vista.jimagen.setIcon(new ImageIcon(img));
            } else {
                cargarImagenDefault();
            }
        } catch (Exception ex) {
            cargarImagenDefault();
        }
    }

    private void confirmarDevolucion() {
        if (d == null || d.getPrestamoId() == 0) {
            JOptionPane.showMessageDialog(null, "Debe seleccionar un préstamo válido");
            return;
        }

        String observaciones = vista.tObservacionesDev.getText().trim();
        if (observaciones.equals("Observaciones...")) {
            observaciones = "";
        }

        int resultado = dao.confirmarDevolucion(d.getPrestamoId(), estadoFisico, observaciones);

        if (resultado > 0) {
            JOptionPane.showMessageDialog(null, "Devolución registrada correctamente. El libro ya está disponible.");
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(null, "Error al actualizar la base de datos");
        }
    }

    private void limpiarFormulario() {
        vista.tBusquedaDev.setText("");
        vista.tObservacionesDev.setText("Observaciones...");
        vista.jTitulo.setText("Título: -");
        vista.jautor.setText("Autor: -");
        vista.subregistro.setText("-");
        vista.lFechaPrestamo.setText("-");
        vista.lFechaLimite.setText("-");
        vista.lDiasRetraso.setText("-");
        vista.lAlertRetraso.setText("");
        vista.bBuenEstado.setBackground(Color.WHITE);
        vista.bDanosMenores.setBackground(Color.WHITE);
        estadoFisico = "Buen estado";
        cargarImagenDefault();
        d = new Devoluciones();
    }

    private void cargarImagenDefault() {
        try {

            String rutaDef = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\logo.png";
            File f = new File(rutaDef);

            if (f.exists()) {
                ImageIcon logo = new ImageIcon(rutaDef);

                Image img = logo.getImage().getScaledInstance(120, 150, Image.SCALE_SMOOTH);
                vista.jimagen.setIcon(new ImageIcon(img));
            } else {
                vista.jimagen.setIcon(null);
                vista.jimagen.setText("Logo no encontrado");
            }
        } catch (Exception e) {
            vista.jimagen.setIcon(null);
        }
    }

    public String calcularRetraso(String fechaLimite) {
        try {
            if (fechaLimite == null || fechaLimite.equals("-") || fechaLimite.isEmpty()) {
                return "-";
            }

            java.time.LocalDate hoy = java.time.LocalDate.now();
            java.time.LocalDate limite = java.time.LocalDate.parse(fechaLimite); // Formato ISO YYYY-MM-DD[cite: 1]

            long dias = java.time.temporal.ChronoUnit.DAYS.between(limite, hoy);

            return (dias > 0) ? dias + " días de retraso" : "A tiempo";
        } catch (Exception e) {
            return "-";
        }
    }
}
