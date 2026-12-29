/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexion {
    Connection con;
    String url = "jdbc:mysql://localhost:3306/bibliotecaseminarista";
    String pass = "";
    String user = "root";
    
//        String pass = "Hsusmeucr";
//    String user = "yugenDemon";


    public Connection getConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString(), " BD apagada " + e.getMessage(),
                    JOptionPane.ERROR_MESSAGE);
        }
        return con;
    }
}