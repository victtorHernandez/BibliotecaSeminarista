/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioActualizarEstado.model;

/**
 *
 * @author USUARIO
 */
import java.util.List;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;


public class ActualizarEstadoDao {

    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public String[] buscarMaterial(String busqueda) {
        try {
            con = new Conexion().getConection();
            ps = con.prepareStatement(
                    "SELECT m.material_id, m.titulo, m.autor, m.editorial, "
                    + "m.estado, m.imagen_url, md.codigo_especifico "
                    + "FROM material_bibliografico m "
                    + "JOIN material_dewey md ON m.material_dewey_id = md.material_dewey_id "
                    + "WHERE m.material_id = ? OR m.titulo LIKE ? LIMIT 1"
            );
            ps.setString(1, busqueda);
            ps.setString(2, "%" + busqueda + "%");
            rs = ps.executeQuery();
            if (rs.next()) {
                return new String[]{
                    rs.getString("material_id"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("editorial"),
                    rs.getString("estado"),
                    rs.getString("imagen_url"),
                    rs.getString("codigo_especifico")
                };
            }
            ps.close();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return null;
    }

    public int actualizarEstado(ActualizarEstado a) {
        int r = 0;
        try {

            con = new Conexion().getConection();
            ps = con.prepareStatement("SELECT estado FROM material_bibliografico WHERE material_id = ?");
            ps.setString(1, a.getMaterialId());
            rs = ps.executeQuery();
            String estadoAnterior = rs.next() ? rs.getString("estado") : "";
            ps.close();
            con.close();

            con = new Conexion().getConection();
            ps = con.prepareStatement("UPDATE material_bibliografico SET estado = ? WHERE material_id = ?");
            ps.setString(1, a.getNuevoEstado());
            ps.setString(2, a.getMaterialId());
            r = ps.executeUpdate();
            ps.close();
            con.close();

            con = new Conexion().getConection();
            ps = con.prepareStatement("INSERT INTO historial_estado_material " + "(material_id, estado_anterior, estado_nuevo, usuario_id) " + "VALUES (?, ?, ?, ?)");
            ps.setString(1, a.getMaterialId());
            ps.setString(2, estadoAnterior);
            ps.setString(3, a.getNuevoEstado());
            ps.setString(4, a.getUsuarioId());
            ps.executeUpdate();
            ps.close();
            con.close();

            JOptionPane.showMessageDialog(null, "Estado actualizado correctamente");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return r;
    }
}
