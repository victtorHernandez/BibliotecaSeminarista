/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bibliotecarioActualizarEstado.mvc;

import bibliotecarioActualizarEstado.controller.Controller;
import bibliotecarioActualizarEstado.vista.Vista;

import javax.swing.JFrame;

/**
 *
 * @author USUARIO
 */
public class UseActu {
    public void iniciar() { 
        Vista v = new Vista();
        Controller c = new Controller(v); 
        v.setVisible(true);
        v.setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new UseActu().iniciar();
    }
}
