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
import modelo.Conexion;

/**
 *
 * @author yugen
 */
public class PrestamosDao {
    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    
    
     public List<Prestamos> listarPorUsuario(int usuarioId) {

    List<Prestamos> lista = new ArrayList<>();

    String sql = "SELECT * FROM prestamo WHERE usuario_id = ?";

    try {

        con = conectar.getConexion();
        ps = con.prepareStatement(sql);
        ps.setInt(1, usuarioId);

        rs = ps.executeQuery();

        while (rs.next()) {

            Prestamos p = new Prestamos();

            p.setPrestamoId(rs.getInt("prestamo_id"));
            p.setMaterial_id(rs.getInt("material_id"));
            p.setUsuario_id(rs.getInt("usuario_id"));
            p.setBibliotecario_id(rs.getInt("bibliotecario_id"));
            p.setFecha_prestamo(rs.getString("fecha_prestamo"));
            p.setFecha_devolucion_estimada(rs.getString("fecha_devolucion_estimada"));
            p.setFecha_devolucion_real(rs.getString("fecha_devolucion_real"));
            p.setEstado(rs.getString("estado"));

            lista.add(p);
        }

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    } finally {
        cerrarConexion();
    }

    return lista;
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

     
 