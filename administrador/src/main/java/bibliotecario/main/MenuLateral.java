/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecario.main;

import java.awt.Component;
import java.awt.Cursor;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author USUARIO
 */
public class MenuLateral extends JPanel {

    public JLabel jtitulo, jsubtitulo, nombrePanel;
    public JButton catalogo, reservas, devoluciones, actualizar, agregarEjemplar, actualizarEjemplar;

    public MenuLateral() {

        // Configuracion del contenedor 
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBackground(new java.awt.Color(101, 58, 30));
        this.setPreferredSize(new java.awt.Dimension(250, 600));

        // Etiquetas
        jtitulo = new JLabel("Biblioteca Seminalista");
        jtitulo.setForeground(new java.awt.Color(0xD9C7B8));
        jsubtitulo = new JLabel("Descubrir");
        jsubtitulo.setForeground(new java.awt.Color(0xD9C7B8));
        nombrePanel = new JLabel("Panel Bibliotecario");
        nombrePanel.setForeground(new java.awt.Color(0xD9C7B8));

        // Botones
        catalogo = new JButton("Catálogo");
        reservas = new JButton("Reservas y prestamos");
        devoluciones = new JButton(" Devoluciones");
        actualizar = new JButton("Actualizacion de estado fisico de materiales");
        actualizarEjemplar = new JButton("Actualización y Eliminación de Registros");
        agregarEjemplar = new JButton("Nuevo Ejemplar");

        // Aplicar diseño a todos los botones
        JButton[] todosLosBotones = {catalogo, reservas, devoluciones, actualizar, agregarEjemplar, actualizarEjemplar};
        for (JButton btn : todosLosBotones) {
            estilizarBoton(btn);
        }

        // Alineacion
        jtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        jsubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        nombrePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.add(jtitulo);
        this.add(Box.createVerticalStrut(20));
        this.add(jsubtitulo);
        this.add(Box.createVerticalStrut(5));
        this.add(catalogo);
        this.add(Box.createVerticalStrut(5));
        this.add(reservas);
        this.add(Box.createVerticalStrut(5));
        this.add(devoluciones);
        this.add(Box.createVerticalStrut(5));
        this.add(actualizar);
        this.add(Box.createVerticalStrut(5));
        this.add(agregarEjemplar);
        this.add(Box.createVerticalStrut(5));
        this.add(actualizarEjemplar);
        this.add(Box.createVerticalGlue());
        this.add(nombrePanel);
    }

    private void estilizarBoton(JButton btn) {
        btn.setBackground(java.awt.Color.WHITE);
        btn.setForeground(new java.awt.Color(0x401F13));
        btn.setMaximumSize(new java.awt.Dimension(180, 35));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
