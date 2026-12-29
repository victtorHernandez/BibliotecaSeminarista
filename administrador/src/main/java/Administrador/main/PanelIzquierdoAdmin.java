/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrador.main;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author USUARIO
 */
public class PanelIzquierdoAdmin extends JPanel {

    private JLabel jtitulo, jsubtitulo, nombrePanel;
    public JButton reportes, roles, usuario; 

    public PanelIzquierdoAdmin() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBackground(new java.awt.Color(101, 58, 30));
        this.setPreferredSize(new java.awt.Dimension(250, 600));
        this.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        inicializarComponentes();
    }

    public void inicializarComponentes() {
        jtitulo = new JLabel("Biblioteca Seminarista");
        jtitulo.setForeground(Color.WHITE);
        jtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        jsubtitulo = new JLabel("Descubrir");
        jsubtitulo.setForeground(Color.WHITE);
        jsubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        reportes = new JButton("Reportes");
        roles = new JButton("Administrar cuentas");
        usuario = new JButton("Registrar usuario");

        //ActionCommand para que el switch del controlador funcione
        reportes.setActionCommand("NAV_REPORTES");
        roles.setActionCommand("NAV_CUENTAS");
        usuario.setActionCommand("NAV_REGISTRO");

        estiloBoton(reportes);
        estiloBoton(roles);
        estiloBoton(usuario);

        nombrePanel = new JLabel("Panel Administrador");
        nombrePanel.setForeground(Color.WHITE);
        nombrePanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        this.add(jtitulo);
        this.add(Box.createVerticalStrut(30));
        this.add(jsubtitulo);
        this.add(Box.createVerticalStrut(10));
        this.add(reportes);
        this.add(Box.createVerticalStrut(10));
        this.add(roles);
        this.add(Box.createVerticalStrut(10));
        this.add(usuario);
        this.add(Box.createVerticalGlue());
        this.add(nombrePanel);
    }

    private void estiloBoton(JButton btn) {
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(60, 30, 10));
        btn.setMaximumSize(new Dimension(200, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}