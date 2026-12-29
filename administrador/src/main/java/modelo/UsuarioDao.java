/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

 
public class UsuarioDao implements Crud<Usuario> {

    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    
    public Usuario validarUsuarioYObtenerDatos(Usuario user) {

    String sql = """
        SELECT u.usuario_id,
               u.numero_documento,
               u.nombre,
               u.apellidos,
               r.nombre AS rol
        FROM usuario u
        JOIN rol r ON u.rol_id = r.rol_id
        WHERE u.numero_documento = ?
          AND u.contrasena   = ?
          AND u.estado = 'activo'
        """;

    Usuario usuarioEncontrado = null;

    try {
        con = conectar.getConexion();
        if (con == null) throw new Exception("Sin conexión");

        ps = con.prepareStatement(sql);
        ps.setString(1, user.getNumeroDocumento());
        ps.setString(2, user.getClave());
        rs = ps.executeQuery();

        if (rs.next()) {
            usuarioEncontrado = new Usuario();
            usuarioEncontrado.setUsuarioId(rs.getInt("usuario_id")); // ← nuevo
            usuarioEncontrado.setNumeroDocumento(rs.getString("numero_documento"));
            usuarioEncontrado.setNombre(rs.getString("nombre"));
            usuarioEncontrado.setApellidos(rs.getString("apellidos"));
            usuarioEncontrado.setRol(rs.getString("rol"));
        }

    } catch (Exception e) {
        System.out.println("Error en UsuarioDao: " + e.getMessage()); 
    } finally {
        cerrarConexion();
    }

    return usuarioEncontrado;
}

    @Override
    public List<Usuario> listar() {
        return new ArrayList<>();
    }

    @Override
    public int setAgregar(Usuario tr) {
        return 0;
    }

    @Override
    public int setActualizar(Usuario tr) {
        return 0;
    }

    @Override
    public int setEliminar(int id) {
        return 0;
    }

    private void cerrarConexion() {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (con != null) {
                con.close();
            }
        } catch (Exception e) {
            System.out.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}
