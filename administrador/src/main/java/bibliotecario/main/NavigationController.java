/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecario.main;

/**
 *
 * @author USUARIO
 */

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import bibliotecarioReservas.mvc.UseReservas;
import bibliotecarioCatalogo.mvc.UseCatalogo;
import bibliotecarioDevoluciones.mvc.UseDevolucion;
import bibliotecarioInventario.mvc.UseInventario;
import bibliotecarioInventario.mvc.UseGestion;
import bibliotecarioActualizarEstado.mvc.UseActu;

public class NavigationController implements ActionListener {
    private JFrame currentView;
    
    public NavigationController(JFrame currentView) {
        this.currentView = currentView;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (currentView != null) {
            currentView.dispose();
        }

        switch (command) {
            case "NAV_RESERVAS":
                new UseReservas().iniciar();
                break;
            case "NAV_CATALOGO":
                new UseCatalogo().iniciar();
                break;
            case "NAV_INVENTARIO":
                new UseGestion().iniciar();
                break;
            case "NAV_GESTION":
                new UseInventario().iniciar();
                break;
            case "NAV_DEVOLUCIONES":
                new UseDevolucion().iniciar();
                break;
            case "NAV_ACTUALIZAR":
                new UseActu().iniciar();
                break;
        }
    }
}
