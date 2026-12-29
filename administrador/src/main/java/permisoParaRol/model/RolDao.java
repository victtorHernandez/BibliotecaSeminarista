/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package permisoParaRol.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public class RolDao {

    private final Conexion conectar = new Conexion();

    // Buscar usuario por numero de documento o correo Electronico.
    public List<Object[]> buscarUsuario(String criterio) {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT u.nombre, u.apellidos, u.correo_electronico, r.nombre AS nombre_rol, "
                + "u.fecha_creacion, u.estado, u.numero_documento "
                + "FROM usuario u "
                + "INNER JOIN rol r ON u.rol_id = r.rol_id "
                + "WHERE u.numero_documento = ? OR u.correo_electronico = ?";

        try (Connection con = conectar.getConection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, criterio);
            ps.setString(2, criterio);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Object[]{
                        rs.getString("nombre") + " " + rs.getString("apellidos"),
                        rs.getString("correo_electronico"),
                        rs.getString("nombre_rol"),
                        rs.getTimestamp("fecha_creacion"),
                        rs.getString("estado"),
                        rs.getString("numero_documento")
                    });
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar usuario: " + e.getMessage());
        }
        return lista;
    }

    public List<Object[]> listarUsuarios() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT u.nombre, u.apellidos, u.correo_electronico, r.nombre AS nombre_rol, "
                + "u.fecha_creacion, u.estado, u.numero_documento "
                + "FROM usuario u "
                + "INNER JOIN rol r ON u.rol_id = r.rol_id "
                + "ORDER BY u.fecha_creacion DESC";

        try (Connection con = conectar.getConection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Object[]{
                    rs.getString("nombre") + " " + rs.getString("apellidos"),
                    rs.getString("correo_electronico"),
                    rs.getString("nombre_rol"),
                    rs.getTimestamp("fecha_creacion"),
                    rs.getString("estado"),
                    rs.getString("numero_documento")
                });
            }
        } catch (SQLException e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizarEstado(String documento, String nuevoEstado) {
        String sql = "UPDATE usuario SET estado = ? WHERE numero_documento = ?";
        try (Connection con = conectar.getConection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setString(2, documento);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al cambiar estado: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizarRol(String correo, int nuevoRolId) {
        String sql = "UPDATE usuario SET rol_id = ? WHERE correo_electronico = ?";

        try (Connection con = conectar.getConection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, nuevoRolId);
            ps.setString(2, correo);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar rol: " + e.getMessage());
            return false;
        }
    }
}
