/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioInventario.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author USUARIO
 */
public class GestionDao {

    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public Agregar buscarMaterial(String criterio) {
        Agregar material = null;
        String sql = "SELECT * FROM material_bibliografico WHERE isbn = ? OR titulo LIKE ?";

        try {
            con = conectar.getConection();
            ps = con.prepareStatement(sql);
            ps.setString(1, criterio);
            ps.setString(2, "%" + criterio + "%");
            rs = ps.executeQuery();

            if (rs.next()) {
                material = new Agregar();
                material.setTitulo(rs.getString("titulo"));
                material.setAutor(rs.getString("autor"));
                material.setEditorial(rs.getString("editorial"));
                material.setAñoPublicacion(rs.getString("anio_publicacion"));
                material.setIsbn(rs.getString("isbn"));
                material.setAreaTematica(rs.getString("area_tematica"));
                material.setUbicacionFisica(rs.getString("ubicacion_fisica"));
                material.setImagenUrl(rs.getString("imagen_url"));
                material.setCodigoDewey(rs.getString("material_dewey_id"));

            }
        } catch (SQLException e) {
            System.err.println("Error en búsqueda: " + e.getMessage());
        } finally {
            closeResources();
        }
        return material;
    }

    public int eliminarMaterial(String isbn) {
        int r = 0;

        String sqlHijo = "DELETE FROM material_categoria WHERE material_id = (SELECT material_id FROM material_bibliografico WHERE isbn = ?)";
        String sqlPadre = "DELETE FROM material_bibliografico WHERE isbn = ?";

        Connection con = null;
        try {
            con = conectar.getConection();
            con.setAutoCommit(false);

            PreparedStatement psHijo = con.prepareStatement(sqlHijo);
            psHijo.setString(1, isbn);
            psHijo.executeUpdate();

            // Borrar el libro después
            PreparedStatement psPadre = con.prepareStatement(sqlPadre);
            psPadre.setString(1, isbn);
            r = psPadre.executeUpdate();

            con.commit();
        } catch (Exception e) {
            if (con != null) try {
                con.rollback();
            } catch (Exception ex) {
            }
            System.err.println("Error al eliminar: " + e.getMessage());
        }
        return r;
    }

    public int actualizarMaterial(Agregar a) {
        int r = 0;

        String sql = "UPDATE material_bibliografico SET titulo=?, autor=?, editorial=?, anio_publicacion=?, imagen_url=? WHERE isbn=?";

        try (Connection con = conectar.getConection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, a.getTitulo());
            ps.setString(2, a.getAutor());
            ps.setString(3, a.getEditorial());
            ps.setString(4, a.getAñoPublicacion());
            ps.setString(5, a.getImagenUrl());
            ps.setString(6, a.getIsbn());

            r = ps.executeUpdate();

            System.out.println("Filas afectadas: " + r);

        } catch (Exception e) {
            System.err.println("ERROR CRÍTICO EN DAO: " + e.getMessage());
            e.printStackTrace();
        }
        return r;
    }

    private void closeResources() {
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
        } catch (SQLException e) {
            System.err.println("Error al cerrar recursos: " + e.getMessage());
        }
    }
}
