/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bibliotecarioCatalogo.mvc;

/**
 *
 * @author USUARIO
 */
import javax.swing.JFrame;
import bibliotecarioCatalogo.vista.Vista;
import bibliotecarioCatalogo.controller.Controller;

public class UseCatalogo {

    public void iniciar() { 
        Vista v = new Vista();
        Controller c = new Controller(v); 
        v.setVisible(true);
        v.setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new UseCatalogo().iniciar();

    }
}
