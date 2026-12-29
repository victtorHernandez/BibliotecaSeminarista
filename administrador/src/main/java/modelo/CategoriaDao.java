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
import modelo.Conexion;



public class CategoriaDao {
 
    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
 
    public List<Categoria> listar() {
        List<Categoria> listaC = new ArrayList<>();
        String sql = "SELECT * FROM categoria WHERE estado = 'activo'";
 
        try {
            con = conectar.getConexion();
            if (con == null) throw new Exception("Sin conexión");
 
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
 
            while (rs.next()) {
                Categoria c = new Categoria();
                c.setCategoria_id(rs.getInt("categoria_id")); 
                c.setNombreCategoria(rs.getString("nombre"));
                c.setEstadoCategoria(rs.getString("estado"));
                listaC.add(c);
            }
 
        } catch (Exception e) {
            System.out.println("Error CategoriaDao: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
 
        return listaC;
    }
 
    private void cerrarConexion() {
        try {
            if (rs  != null) rs.close();
            if (ps  != null) ps.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            System.out.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}