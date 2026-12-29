/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;



public class DeweyDao {
     Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    
    
    public List<Dewey> listar(){
        List<Dewey> listaD = new ArrayList<>();
            String sql = "SELECT * FROM dewey";
            
            
            try{
                con = conectar.getConexion();

                if (con == null) {
                    throw new Exception("Sin conexión");
                }

                ps = con.prepareStatement(sql);
                rs = ps.executeQuery();
                
                while (rs.next()) {

                    Dewey d = new Dewey();

                    d.setCodigo_general(rs.getString("codigo_general"));
                    d.setNombreDewey(rs.getString("nombre"));
                    

                    listaD.add(d);
                }
                
                
            }catch(Exception e){
                System.out.println("Error: " + e.getMessage());
            }finally {
                cerrarConexion();
            }
            
            return listaD;
    }
    
    
    private void cerrarConexion() {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            System.out.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
    
}
