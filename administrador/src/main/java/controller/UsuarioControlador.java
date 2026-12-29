/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;


import javax.swing.JFrame;


import javax.swing.JFrame;
import javax.swing.JOptionPane;
import modelo.Usuario;
import modelo.UsuarioDao;
import util.Sesion;
import vistas.Vista;
import vistas.MenuPrincipalVista;

public class UsuarioControlador {

    private Vista vista;
    private UsuarioDao dao;

    public UsuarioControlador(Vista vista) {
        this.vista = vista;
        this.dao   = new UsuarioDao();

        if (vista.getBtnLogin() != null) {
            this.vista.getBtnLogin().addActionListener(e -> login());
        } else {
            System.err.println("Error: El botón Login es nulo.");
        }
    }

    private void login() {
        String doc   = vista.getDocumento().trim();
        String clave = vista.getClave().trim();

        if (doc.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Por favor complete todos los campos.");
            return;
        }

        Usuario userConsulta = new Usuario();
        userConsulta.setNumeroDocumento(doc);
        userConsulta.setClave(clave);

        Usuario usuarioLogueado = dao.validarUsuarioYObtenerDatos(userConsulta);

        if (usuarioLogueado == null) {
            JOptionPane.showMessageDialog(vista,
                    "Documento o clave incorrectos.",
                    "Error de acceso", JOptionPane.ERROR_MESSAGE);
            return;
        }

        //guardar sesion global
        Sesion.getInstancia().setUsuarioId(usuarioLogueado.getUsuarioId());
        Sesion.getInstancia().setNombre(usuarioLogueado.getNombre());
        Sesion.getInstancia().setRol(usuarioLogueado.getRol());

        String rol = usuarioLogueado.getRol();

        JOptionPane.showMessageDialog(vista,
                "Bienvenido, " + usuarioLogueado.getNombre() + "\nRol: " + rol);

        vista.dispose();

        switch (rol.toLowerCase()) {
            case "bibliotecario"  -> abrirModuloBibliotecario();
            case "seminarista"    -> abrirModuloSeminarista();
            case "administrador"  -> abrirModuloAdministrador();
            default -> JOptionPane.showMessageDialog(null,
                    "Rol '" + rol + "' no reconocido. Contacte al administrador.",
                    "Rol desconocido", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void abrirModuloBibliotecario() {
        bibliotecarioCatalogo.vista.Vista vistaCat = new bibliotecarioCatalogo.vista.Vista();
        new bibliotecarioCatalogo.controller.Controller(vistaCat);
        vistaCat.setSize(1300, 868);
        vistaCat.setLocationRelativeTo(null);
        vistaCat.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        vistaCat.setVisible(true);
    }

    private void abrirModuloSeminarista() {
    MenuPrincipalVista vista = MenuPrincipalVista.getInstancia();
    vista.setSize(1300, 868);
    vista.setLocationRelativeTo(null);
    vista.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    vista.setVisible(true);
}

    private void abrirModuloAdministrador() {
        reportes.vista.Vista vistaAdmin = new reportes.vista.Vista();
        vistaAdmin.setSize(1300, 868);
        vistaAdmin.setLocationRelativeTo(null);
        vistaAdmin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        new reportes.controller.Controller(vistaAdmin);
        vistaAdmin.setVisible(true);
    }
}