/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vistas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Window;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import util.Sesion;

/**
 *
 * @author yugen
 */
public class PanelMenu extends JPanel {

    private static final Color CAFE_OSCURO = new Color(101, 58, 30);
    private static final Color CAFE_MEDIO = new Color(222, 170, 110);
    private static final Color BEIGE_FONDO = new Color(0xD9C7B8);
    private static final Color CAFE_TEXTO = new Color(0x401F13);
    private static final Color BEIGE_HOVER = new Color(245, 228, 200);

    private JButton btnLogout;
    private JLabel nombre;
    private JPanel panelBotones;

    public PanelMenu() {

        this.setPreferredSize(new Dimension(200, 0));
        this.setBackground(BEIGE_FONDO);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JPanel view = new JPanel(new BorderLayout());
        view.setPreferredSize(new Dimension(200, 80));
        view.setMaximumSize(new Dimension(200, 80));
        view.setBackground(CAFE_OSCURO);

        //icono usuario 
        JLabel icono = new JLabel("👤", SwingConstants.CENTER);
        icono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 26));
        icono.setForeground(CAFE_MEDIO);
        icono.setPreferredSize(new Dimension(50, 80));
        view.add(icono, BorderLayout.WEST);

        //infomacion nombre con rol
        JPanel info = new JPanel(new GridBagLayout());
        info.setBackground(CAFE_OSCURO);
        info.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 6));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        //muestra el nombre real desde la sesion
        nombre = new JLabel(Sesion.getInstancia().getNombre(), SwingConstants.LEFT);
        nombre.setForeground(Color.WHITE);

        JLabel rol = new JLabel(Sesion.getInstancia().getRol(), SwingConstants.LEFT);
        rol.setForeground(CAFE_MEDIO);

        gbc.gridy = 0;
        info.add(nombre, gbc);
        gbc.gridy = 1;
        info.add(rol, gbc);

        view.add(info, BorderLayout.CENTER);
        this.add(view);

        JSeparator sep = new JSeparator();
        sep.setForeground(CAFE_MEDIO);
        sep.setMaximumSize(new Dimension(200, 1));
        this.add(sep);
        this.add(Box.createVerticalStrut(8));

        panelBotones = new JPanel();
        panelBotones.setLayout(new BoxLayout(panelBotones, BoxLayout.Y_AXIS));
        panelBotones.setBackground(BEIGE_FONDO);
        panelBotones.setOpaque(false);

        JButton btnInicio = crearBoton("Inicio");
        JButton btnPrestamos = crearBoton("Mis préstamos");
        JButton btnPublicacion = crearBoton("Ver publicaciones");

        btnInicio.addActionListener(e -> {
            Window w = SwingUtilities.getWindowAncestor(this);
            if (w != null) {
                w.dispose();
            }
            MenuPrincipalVista.getInstancia().setVisible(true);
        });

        btnPrestamos.addActionListener(e -> new PrestamosVista().setVisible(true));

        btnPublicacion.addActionListener(e
                -> JOptionPane.showMessageDialog(this,
                        "no esta :(",
                        "Publicaciones", JOptionPane.INFORMATION_MESSAGE)
        );

        panelBotones.add(btnInicio);
        panelBotones.add(Box.createVerticalStrut(4));
        panelBotones.add(btnPrestamos);
        panelBotones.add(Box.createVerticalStrut(4));
        panelBotones.add(btnPublicacion);
        panelBotones.add(Box.createVerticalStrut(4));

        this.add(panelBotones);
        this.add(Box.createVerticalGlue());

        btnLogout = crearBoton("Cerrar sesión");
        btnLogout.setForeground(new Color(180, 50, 50));

        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this, "¿Cerrar sesión?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                SwingUtilities.getWindowAncestor(this).dispose();
                new Vista();
            }
        });

        JPanel contenedorLogout = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 8));
        contenedorLogout.setBackground(BEIGE_FONDO);
        contenedorLogout.add(btnLogout);

        JSeparator sep2 = new JSeparator();
        sep2.setForeground(CAFE_MEDIO);
        sep2.setMaximumSize(new Dimension(200, 1));
        this.add(sep2);
        this.add(contenedorLogout);
    }

    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);
        boton.setMaximumSize(new Dimension(200, 38));
        boton.setPreferredSize(new Dimension(200, 38));
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        boton.setHorizontalAlignment(SwingConstants.LEFT);
        boton.setFocusPainted(false);
        boton.setFocusable(false);
        boton.setBackground(BEIGE_FONDO);
        boton.setForeground(CAFE_TEXTO);
        boton.setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 0));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return boton;
    }
}
