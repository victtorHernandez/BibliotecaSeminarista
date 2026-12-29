/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package permisoParaRol.vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

/**
 *
 * @author USUARIO
 */
public class VistaCambioRol extends JDialog {

    public JComboBox<String> comboRoles;
    public JButton bGuardar, bCancelar;
    public JLabel lNombreUsuario, lCorreo, lRolActual;

    public VistaCambioRol(JFrame padre, String nombreUsuario, String correo, String rolActual) {
        super(padre, "Asignar / Actualizar Rol", true);
        setLayout(null);
        setSize(550, 500);
        setLocationRelativeTo(padre);
        getContentPane().setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Asignar / Actualizar Rol", SwingConstants.CENTER);
        titulo.setForeground(new Color(101, 58, 30));
        titulo.setBounds(0, 20, 550, 30);
        add(titulo);

        JPanel panelUsuario = new JPanel(null);
        panelUsuario.setBounds(50, 70, 430, 80);
        panelUsuario.setBackground(Color.WHITE);
        panelUsuario.setBorder(new LineBorder(new Color(220, 220, 220), 1));

        JLabel avatar = new JLabel(nombreUsuario.substring(0, 2).toUpperCase(), SwingConstants.CENTER);
        avatar.setOpaque(true);
        avatar.setBackground(new Color(150, 40, 120));
        avatar.setForeground(Color.WHITE);
        avatar.setBounds(10, 15, 50, 50);
        panelUsuario.add(avatar);

        lNombreUsuario = new JLabel(nombreUsuario);
        lNombreUsuario.setBounds(80, 20, 200, 20);
        panelUsuario.add(lNombreUsuario);

        lCorreo = new JLabel(correo);
        lCorreo.setForeground(Color.GRAY);
        lCorreo.setBounds(80, 40, 250, 20);
        panelUsuario.add(lCorreo);

        add(panelUsuario);

        JLabel labelInfo = new JLabel("Rol actualmente asignado");
        labelInfo.setBounds(50, 170, 200, 30);
        add(labelInfo);

        lRolActual = new JLabel(rolActual, SwingConstants.CENTER);
        lRolActual.setOpaque(true);
        lRolActual.setBackground(new Color(150, 40, 120));
        lRolActual.setForeground(Color.WHITE);
        lRolActual.setBounds(50, 200, 150, 35);
        add(lRolActual);

        JLabel labelRoles = new JLabel("Roles");
        labelRoles.setFont(new Font("Arial", Font.BOLD, 13));
        labelRoles.setBounds(50, 250, 100, 30);
        add(labelRoles);

        comboRoles = new JComboBox<>(new String[]{"Seminarista", "Bibliotecario", "Administrador"});
        comboRoles.setBounds(50, 280, 200, 35);
        comboRoles.setBackground(Color.WHITE);
        add(comboRoles);

        bCancelar = new JButton("Cancelar");
        bCancelar.setBounds(120, 380, 130, 40);
        bCancelar.setBackground(new Color(225, 200, 160)); // Color arena claro
        bCancelar.setBorderPainted(false);
        add(bCancelar);

        bGuardar = new JButton("Guardar");
        bGuardar.setBounds(280, 380, 130, 40);
        bGuardar.setBackground(new Color(210, 160, 100)); // Color café/mostaza
        bGuardar.setForeground(Color.WHITE);
        bGuardar.setBorderPainted(false);
        add(bGuardar);
    }
}
