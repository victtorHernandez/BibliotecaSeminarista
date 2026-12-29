/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrodeUsuarios.mvc;

import javax.swing.JFrame;
import registrodeUsuarios.vista.Vista;
import registrodeUsuarios.controller.Controller;

/**
 *
 * @author USUARIO
 */
public class UseRegistro {

    /**
     * @param args the command line arguments
     */
   public void iniciar() {
        Vista view = new Vista();
        Controller c = new Controller(view);
        view.setSize(1300, 868);
        view.setLocationRelativeTo(null);
        view.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        view.setVisible(true);
    }

    public static void main(String[] args) {
        new UseRegistro().iniciar();
    }
    
    
}
