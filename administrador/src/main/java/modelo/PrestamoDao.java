/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author USUARIO
 */
public class PrestamoDao {
    Conexion conectar = new Conexion();

   public boolean registrarPrestamo(int idMaterial, int idUsuario, int idBibliotecario) {
    // Consulta para insertar el prestamo
    String sqlPrestamo = "INSERT INTO prestamo (material_id, usuario_id, bibliotecario_id, fecha_prestamo, fecha_devolucion_estimada, estado) "
                       + "VALUES (?, ?, ?, NOW(), DATE_ADD(NOW(), INTERVAL 7 DAY), 'activo')";
    
    String sqlActualizarMaterial = "UPDATE material_bibliografico SET estado = 'prestado' WHERE material_id = ?";

    Connection con = null;
    try {
        con = conectar.getConexion();
        con.setAutoCommit(false);

        // registrar el prestamo
        PreparedStatement ps1 = con.prepareStatement(sqlPrestamo);
        ps1.setInt(1, idMaterial);
        ps1.setInt(2, idUsuario);
        ps1.setInt(3, idBibliotecario);
        ps1.executeUpdate();


        PreparedStatement ps2 = con.prepareStatement(sqlActualizarMaterial);
        ps2.setInt(1, idMaterial);
        ps2.executeUpdate();

        con.commit(); // Confirmamos los cambios en la base
        return true;
    } catch (Exception e) {
        if (con != null) {
            try { con.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
        }
        e.printStackTrace();
        return false;
    }
}
}


