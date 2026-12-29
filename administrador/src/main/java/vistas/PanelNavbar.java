/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vistas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import modelo.Categoria;
import modelo.Dewey;
import controller.FiltroCategoriaController;
import controller.FiltroDeweyController;
import controller.MaterialBibliograficoController;
import java.awt.Cursor;
import javax.swing.BorderFactory;
import javax.swing.JSeparator;

public class PanelNavbar extends JPanel {

    private static final Color CAFE_OSCURO = new Color(101, 58, 30);
    private static final Color CAFE_MEDIO = new Color(222, 170, 110);
    private static final Color BEIGE_FONDO = new Color(0xD9C7B8);
    private static final Color CAFE_TEXTO = new Color(0x401F13);

    private MaterialBibliograficoController materialController;
    private FiltroCategoriaController controller;
    private FiltroDeweyController deweyController;

    private JComboBox<Categoria> comboCategoria;
    private JComboBox<String> comboDewey;

    public PanelNavbar() {

        this.setPreferredSize(new Dimension(0, 75));
        this.setBackground(CAFE_OSCURO);
        this.setLayout(new BorderLayout());

        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 18));
        barra.setBackground(CAFE_OSCURO);
        JLabel nombre = new JLabel(
                "<html><div style='text-align:center;'>"
                + "Biblioteca<br>Seminarista"
                + "</div></html>"
        );
        nombre.setForeground(CAFE_MEDIO);
        nombre.setPreferredSize(new Dimension(150, 60));
        nombre.setHorizontalAlignment(SwingConstants.CENTER);
        nombre.setVerticalAlignment(SwingConstants.CENTER);
        barra.add(nombre);

        JSeparator sep = new JSeparator(JSeparator.VERTICAL);
        sep.setPreferredSize(new Dimension(1, 40));
        sep.setForeground(CAFE_MEDIO);
        barra.add(sep);

        JPanel panelBarra = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelBarra.setOpaque(false);

        JTextField barraBusqueda = new JTextField();
        barraBusqueda.setPreferredSize(new Dimension(380, 36));
        barraBusqueda.setBackground(new Color(245, 238, 228));
        barraBusqueda.setForeground(CAFE_TEXTO);
        barraBusqueda.setCaretColor(CAFE_OSCURO);
        panelBarra.add(barraBusqueda);

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setFocusable(false);
        btnBuscar.setPreferredSize(new Dimension(46, 36));
        btnBuscar.setBackground(CAFE_MEDIO);
        btnBuscar.setForeground(CAFE_OSCURO);
        btnBuscar.setBorderPainted(false);
        btnBuscar.setFocusPainted(false);

        btnBuscar.addActionListener(e -> {
            if (materialController == null) {
                return;
            }
            String texto = barraBusqueda.getText().trim();
            if (texto.isEmpty()) {
                materialController.mostrarLibros();
            } else {
                materialController.buscar(texto);
            }
        });

        panelBarra.add(btnBuscar);
        barra.add(panelBarra);

        comboCategoria = new JComboBox<>();
        estilizarCombo(comboCategoria, 165);

        comboCategoria.addActionListener(e -> {
            if (controller == null) {
                return;
            }
            Categoria c = (Categoria) comboCategoria.getSelectedItem();
            if (c == null) {
                controller.cargarLibros();
            } else {
                controller.filtrarCategoria(c.getNombreCategoria());
            }
        });

        barra.add(comboCategoria);

        comboDewey = new JComboBox<>();
        estilizarCombo(comboDewey, 120);

        comboDewey.addActionListener(e -> {
            if (deweyController == null) {
                return;
            }
            String dewey = comboDewey.getSelectedItem().toString();
            if (dewey.equals("DEWEY")) {
                deweyController.cargarLibros();
            } else {
                deweyController.filtrarDewey(dewey);
            }
        });

        barra.add(comboDewey);
        this.add(barra, BorderLayout.CENTER);
    }

    private void estilizarCombo(JComboBox<?> combo, int ancho) {
        combo.setPreferredSize(new Dimension(ancho, 36));
        combo.setBackground(new Color(245, 238, 228));
        combo.setForeground(CAFE_TEXTO);
        combo.setFocusable(false);
        combo.setBorder(BorderFactory.createLineBorder(CAFE_MEDIO, 1));
    }

    public void setController(FiltroCategoriaController controller) {
        this.controller = controller;
    }

    public void setDeweyController(FiltroDeweyController controller) {
        this.deweyController = controller;
    }

    public void setMaterialController(MaterialBibliograficoController controller) {
        this.materialController = controller;
    }

    public void mostrarCategorias(List<Categoria> lista) {
        comboCategoria.removeAllItems();
        comboCategoria.addItem(null);
        for (Categoria c : lista) {
            comboCategoria.addItem(c);
        }
    }

    public void mostrarDewey(List<Dewey> lista) {
        comboDewey.removeAllItems();
        comboDewey.addItem("DEWEY");
        for (Dewey d : lista) {
            comboDewey.addItem(d.getCodigo_general());
        }
    }
}
