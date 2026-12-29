/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioCatalogo.controller;

/**
 *
 * @author USUARIO
 */
import bibliotecario.main.NavigationController;
import bibliotecarioCatalogo.model.Catalogo;
import bibliotecarioCatalogo.model.CatalogoDao;
import bibliotecarioCatalogo.vista.Vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;   
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Box;

public class Controller implements ActionListener {

    private Vista vista;
    private CatalogoDao dao;

    public Controller(Vista vista) {
        this.vista = vista;
        this.dao = new CatalogoDao();

        cargarFiltros();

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

        this.vista.bregistrar.addActionListener(this);
        this.vista.bcancelar.addActionListener(this);

        cargarCatalogo();
    }

    private void cargarFiltros() {
        List<String> deweys = dao.getDewey();
        vista.comboDewey.removeAllItems();
        vista.comboDewey.addItem("Todos");
        for (String d : deweys) {
            vista.comboDewey.addItem(d);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.bregistrar) {
            cargarCatalogo();
        } else if (e.getSource() == vista.bcancelar) {
            vista.comboDewey.setSelectedIndex(0);
            cargarCatalogo();
        }
    }

    public void cargarCatalogo() {
        String dewey = (String) vista.comboDewey.getSelectedItem();
        if ("Todos".equals(dewey)) {
            dewey = null;
        }

        List<Catalogo> libros = dao.listarCatalogo(dewey, null, null);

        JPanel panelCentral = (JPanel) vista.miscroll.getViewport().getView();
        JPanel gridLibros = null;

        for (Component c : panelCentral.getComponents()) {
            if (c instanceof JPanel && "gridLibros".equals(c.getName())) {
                gridLibros = (JPanel) c;
                break;
            }
        }

        if (gridLibros == null && panelCentral.getComponentCount() > 1) {
            gridLibros = (JPanel) panelCentral.getComponent(1);
        }

        if (gridLibros != null) {
            gridLibros.removeAll();
            for (Catalogo libro : libros) {
                gridLibros.add(crearTarjetaLibro(libro));
            }
            gridLibros.revalidate();
            gridLibros.repaint();
        }
    }

    private JPanel crearTarjetaLibro(Catalogo libro) {
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createLineBorder(new Color(0xD9C7B8), 1));
        tarjeta.setPreferredSize(new Dimension(180, 280));

        JLabel lblImagen = new JLabel();
        lblImagen.setAlignmentX(Component.CENTER_ALIGNMENT);

        String rutaLibro = libro.getImagenUrl();
        String rutaLogoDefault = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\logo.png";
        ImageIcon finalIcon = null;
        int ancho = 110, alto = 140;

        if (rutaLibro != null && !rutaLibro.isEmpty()) {
            File fileLibro = new File(rutaLibro);
            if (fileLibro.exists()) {
                finalIcon = new ImageIcon(rutaLibro);
            }
        }

        if (finalIcon == null) {
            File fileLogo = new File(rutaLogoDefault);
            if (fileLogo.exists()) {
                finalIcon = new ImageIcon(rutaLogoDefault);
                ancho = 120;
                alto = 120;
            }
        }

        if (finalIcon != null) {
            Image img = finalIcon.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
            lblImagen.setIcon(new ImageIcon(img));
        } else {
            lblImagen.setText("Sin Imagen");
        }

        JLabel lblEstado = new JLabel(libro.getEstado().toUpperCase());
        lblEstado.setOpaque(true);
        lblEstado.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblEstado.setFont(new Font("SansSerif", Font.BOLD, 11));
        lblEstado.setForeground(Color.WHITE);
        lblEstado.setBorder(BorderFactory.createEmptyBorder(2, 10, 2, 10));

        switch (libro.getEstado().toLowerCase()) {
            case "disponible":
                lblEstado.setBackground(new Color(0x5CB85C));
                break;
            case "prestado":
                lblEstado.setBackground(new Color(0xF0AD4E));
                break;
            case "reservado":
                lblEstado.setBackground(new Color(0xD9534F));
                break;
            default:
                lblEstado.setBackground(Color.GRAY);
                break;
        }

        JLabel lblTitulo = new JLabel("<html><center>" + libro.getTitulo() + "</center></html>");
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);


        tarjeta.add(Box.createVerticalStrut(10));
        tarjeta.add(lblImagen);
        tarjeta.add(Box.createVerticalStrut(10));
        tarjeta.add(lblEstado);
        tarjeta.add(Box.createVerticalStrut(5));
        tarjeta.add(lblTitulo);
        tarjeta.add(Box.createVerticalGlue());

        return tarjeta;
    }
}
