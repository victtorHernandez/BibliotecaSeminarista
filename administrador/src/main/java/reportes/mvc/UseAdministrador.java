/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package reportes.mvc;

/**
 *
 * @author USUARIO
 */
import reportes.vista.Vista;
import reportes.controller.Controller;
import javax.swing.JFrame;

/**
 *
 * @author USUARIO
 */
public class UseAdministrador {

    public void iniciar() {
        Vista view = new Vista();
        Controller c = new Controller(view);
        view.setSize(1366, 868); 
        view.setLocationRelativeTo(null); 
        view.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
        view.setVisible(true);
    }

    public static void main(String[] args) {
        new UseAdministrador().iniciar();
    }
}