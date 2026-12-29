/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioDevoluciones.mvc;




import bibliotecarioDevoluciones.controller.Controller;
import bibliotecarioDevoluciones.vista.Vista;
import javax.swing.JFrame;

public class UseDevolucion {

    public void iniciar() {
        Vista v = new Vista();
        Controller c = new Controller(v);
        v.setVisible(true);
        v.setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new UseDevolucion().iniciar();
    }
}
