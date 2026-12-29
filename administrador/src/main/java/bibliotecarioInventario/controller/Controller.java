/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioInventario.controller;

import bibliotecario.main.NavigationController;

import bibliotecarioInventario.model.Agregar;
import bibliotecarioInventario.model.AgregarDao;
import bibliotecarioInventario.vista.Vista;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class Controller implements ActionListener {

    public AgregarDao dao = new AgregarDao();
    public Vista vista;

    String rutaPortada = "";
    String rutaContra = "";

    String carpetaDestino = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\ImagenesDePortadas\\";

    public Controller(Vista v) {
        this.vista = v;

        vista.comboDewey.addItem("Seleccione el codigo dewey...");
        for (String d : dao.getDewey()) {
            vista.comboDewey.addItem(d);
        }

        vista.comboCategorias.addItem("Seleccione una Categoria...");
        for (String c : dao.getCategorias()) {
            vista.comboCategorias.addItem(c);
        }

        vista.comboCategorias.addActionListener(e2 -> {
            String cat = (String) vista.comboCategorias.getSelectedItem();
            if (cat != null && !cat.startsWith("Seleccione")) {
                vista.tareaTematica.setText(cat);
            }
        });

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

        vista.bimagenpor.addActionListener(this);
        vista.bimagencon.addActionListener(this);
        vista.bregistrar.addActionListener(this);
        vista.bcancelar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.bimagenpor) {
            JFileChooser fc = new JFileChooser();

            if (fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File archivo = fc.getSelectedFile();

                try {
                    String nombre = archivo.getName();
                    File destino = new File(carpetaDestino + nombre);

                    Files.copy(archivo.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);

                    rutaPortada = "vista/ImagenesDePortadas/" + nombre;

                    Image img = new ImageIcon(destino.getAbsolutePath())
                            .getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH);

                    vista.labelPreviewPortada.setIcon(new ImageIcon(img));

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error al copiar imagen");
                }
            }
        }

        if (e.getSource() == vista.bimagencon) {
            JFileChooser fc = new JFileChooser();

            if (fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File archivo = fc.getSelectedFile();

                try {
                    String nombre = archivo.getName();
                    File destino = new File(carpetaDestino + nombre);

                    Files.copy(archivo.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);

                    rutaContra = "vista/ImagenesDePortadas/" + nombre;

                    Image img = new ImageIcon(destino.getAbsolutePath())
                            .getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH);

                    vista.labelPreviewContra.setIcon(new ImageIcon(img));

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error al copiar imagen");
                }
            }
        }

        if (e.getSource() == vista.bregistrar) {

            String dewey = (String) vista.comboDewey.getSelectedItem();
            String categoria = (String) vista.comboCategorias.getSelectedItem();

            if (dewey.startsWith("Seleccione") || categoria.startsWith("Seleccione")) {
                JOptionPane.showMessageDialog(null, "Seleccione Dewey y categoría");
                return;
            }

            Agregar a = new Agregar(
                    vista.ttitulu.getText(),
                    vista.tautor.getText(),
                    vista.teditoria.getText(),
                    vista.tañoPublicacion.getText(),
                    vista.tnumeroEjem.getText(),
                    dewey.split(" - ")[0],
                    vista.tisbn.getText(),
                    categoria,
                    rutaPortada,
                    vista.tareaTematica.getText(),
                    vista.tubicacionFisica.getText()
            );

            dao.setAgregar(a);
        }

        if (e.getSource() == vista.bcancelar) {
            vista.ttitulu.setText("");
            vista.tautor.setText("");
            vista.teditoria.setText("");
            vista.tañoPublicacion.setText("");
            vista.tnumeroEjem.setText("");
            vista.tisbn.setText("");
            vista.comboDewey.setSelectedIndex(0);
            vista.comboCategorias.setSelectedIndex(0);

            vista.labelPreviewPortada.setIcon(null);
            vista.labelPreviewContra.setIcon(null);

            rutaPortada = "";
            rutaContra = "";
        }
    }
}
