/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrodeUsuarios.controller;

/**
 *
 * @author USUARIO
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.mindrot.jbcrypt.BCrypt;
import registrodeUsuarios.model.Usuario;
import registrodeUsuarios.model.UsuarioDao;
import registrodeUsuarios.vista.Vista;
import registrodeUsuarios.model.GenerarCredenciales;
import Administrador.main.PanelAdminController;

public class Controller implements ActionListener {

    public UsuarioDao udao = new UsuarioDao();
    public Usuario u = new Usuario();
    public Vista vista;

    public Controller(Vista v) {
        this.vista = v;

        if (this.vista.panelIz != null) {
            new PanelAdminController(this.vista.panelIz);
        }

        this.vista.rolB.addActionListener(this);
        this.vista.rolA.addActionListener(this);
        this.vista.rolS.addActionListener(this);
        this.vista.bvistaprevia.addActionListener(this);

        if (this.vista.reportes != null) {
            this.vista.reportes.addActionListener(this);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.rolA) {
            u.setRolId(1);
            resetColoresRoles();
            vista.rolA.setBackground(new java.awt.Color(0xD9C7B8));
        } else if (e.getSource() == vista.rolB) {
            u.setRolId(2);
            resetColoresRoles();
            vista.rolB.setBackground(new java.awt.Color(0xD9C7B8));
        } else if (e.getSource() == vista.rolS) {
            u.setRolId(3);
            resetColoresRoles();
            vista.rolS.setBackground(new java.awt.Color(0xD9C7B8));
        }

        if (e.getSource() == vista.bvistaprevia) {
            if (camposVacios() || u.getRolId() == 0) {
                JOptionPane.showMessageDialog(null, "Complete todos los campos y elija un rol");
            } else {

                u.setNombre(vista.tnombre.getText().trim());
                u.setApellidos(vista.tapellido.getText().trim());
                u.setNumero_documento(vista.tnumeroIdentificacion.getText().trim());
                u.setCorreo_electronico(vista.tcorreoElectronico.getText().trim());

                String usernameG = GenerarCredenciales.generarUsername(u.getNombre(), u.getApellidos());
                String passPlana = GenerarCredenciales.generarContraseña();

                vista.tnombreGenerado.setText(usernameG);
                vista.tcontraseñaGenerada.setText(passPlana);

                // Se genera el hash para almacenar de forma segura en MySQL
                String passHash = BCrypt.hashpw(passPlana, BCrypt.gensalt());
                u.setClave(passHash);
                u.setNombre_usuario(usernameG);

                int resultado = udao.setAgregar(u);

                if (resultado > 0) {
                    JOptionPane.showMessageDialog(null, "Usuario registrado exitosamente.\n"
                            + "Clave temporal: " + passPlana);
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(null, "Error al registrar usuario en la base de datos");
                }
            }
        }
    }

    private void resetColoresRoles() {
        java.awt.Color colorBase = new java.awt.Color(220, 170, 110);
        vista.rolA.setBackground(colorBase);
        vista.rolB.setBackground(colorBase);
        vista.rolS.setBackground(colorBase);
    }

    private boolean camposVacios() {
        return vista.tnombre.getText().isBlank()
                || vista.tapellido.getText().isBlank()
                || vista.tnumeroIdentificacion.getText().isBlank()
                || vista.tcorreoElectronico.getText().isBlank();
    }

    private void limpiarCampos() {
        vista.tnombre.setText("");
        vista.tapellido.setText("");
        vista.tnumeroIdentificacion.setText("");
        vista.tcorreoElectronico.setText("");
        vista.tnombreGenerado.setText("");
        vista.tcontraseñaGenerada.setText("");
        u.setRolId(0);
        resetColoresRoles();
    }
}
