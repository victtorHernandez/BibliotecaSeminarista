/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioInventario.mvc;

/**
 *
 * @author USUARIO
 */

import javax.swing.JFrame;
import bibliotecarioInventario.vista.Vista;
import bibliotecarioInventario.controller.Controller;

/**
 *
 * @author USUARIO
 */
public class UseInventario {

    /**
     * @param args the command line arguments
     */
    public void iniciar() { 
        Vista v = new Vista();
        Controller c = new Controller(v); 
        v.setVisible(true);
        v.setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new UseInventario().iniciar();
    }
    
}
