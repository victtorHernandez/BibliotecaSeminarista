/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrodeUsuarios.model;

/**
 *
 * @author USUARIO
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JOptionPane;

public class UsuarioDao {

    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public int setAgregar(Usuario u) {
        int r = 0;
        String nombreGenerado = GenerarCredenciales.generarUsername(u.getNombre(), u.getApellidos());
        String contrasena = GenerarCredenciales.generarContraseña();
        String sql = "INSERT INTO usuario (numero_documento, contrasena, nombre, apellidos, correo_electronico, rol_id, nombre_usuario) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            con = conectar.getConection();
            ps = con.prepareStatement(sql);
            ps.setString(1, u.getNumero_documento());
            ps.setString(2, contrasena);
            ps.setString(3, u.getNombre());
            ps.setString(4, u.getApellidos());
            ps.setString(5, u.getCorreo_electronico());
            ps.setInt(6, u.getRolId());
            ps.setString(7, nombreGenerado);
            r = ps.executeUpdate();
            return r;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.toString(), "Error en la insercion " + e.getMessage(),
                    JOptionPane.ERROR_MESSAGE);
            return 0;
        } finally {

            if (con != null) {
                try {
                    con.close();
                    ps.close();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, e.toString());
                }
            }
        }
    }

}

