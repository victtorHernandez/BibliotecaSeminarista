/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bibliotecarioInventario.mvc;

/**
 *
 * @author USUARIO
 */
import javax.swing.JFrame;
import bibliotecarioInventario.vista.VistaGestion;
import bibliotecarioInventario.controller.ControllerGestion;

public class UseGestion {

    public void iniciar() {
        VistaGestion v = new VistaGestion();
        ControllerGestion c = new ControllerGestion(v);
        v.setVisible(true);
        v.setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new UseGestion().iniciar();
    }

}
