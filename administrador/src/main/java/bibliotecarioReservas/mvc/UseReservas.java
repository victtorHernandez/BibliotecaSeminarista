/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bibliotecarioReservas.mvc;
import bibliotecarioReservas.controller.Controller;
import bibliotecarioReservas.vista.Vista;
import javax.swing.JFrame;

/**
 *
 * @author USUARIO
 */
public class UseReservas {

    public void iniciar() { 
        Vista v = new Vista();
        Controller c = new Controller(v); 
        v.setVisible(true);
        v.setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new UseReservas().iniciar();
    }
}
