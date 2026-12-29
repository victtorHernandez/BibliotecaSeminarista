/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrador.main;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import registrodeUsuarios.mvc.UseRegistro; 
import permisoParaRol.mvc.UseRol;
import reportes.mvc.UseAdministrador;


public class PanelAdminController implements ActionListener {

    public Administrador.main.PanelIzquierdoAdmin panelIzquierdo;
    private JFrame ventanaPadre;

    public PanelAdminController(Administrador.main.PanelIzquierdoAdmin vista) {
        this.panelIzquierdo = vista;
        

        this.panelIzquierdo.reportes.addActionListener(this);
        this.panelIzquierdo.roles.addActionListener(this);
        this.panelIzquierdo.usuario.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Localizza la ventana actual para cerrarla 
        ventanaPadre = (JFrame) SwingUtilities.getWindowAncestor(panelIzquierdo);

        if (ventanaPadre != null) {
            ventanaPadre.dispose();
        }

        if (e.getSource() == panelIzquierdo.usuario) {
            new UseRegistro().iniciar(); 
        } 
        else if (e.getSource() == panelIzquierdo.roles) {
            new UseRol().iniciar();
        } 
        else if (e.getSource() == panelIzquierdo.reportes) {
            new UseAdministrador().iniciar();
        }
    }
}