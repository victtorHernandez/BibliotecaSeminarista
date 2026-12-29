/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioInventario.model;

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

public class AgregarDao {

    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public int setAgregar(Agregar a) {
        int r = 0;
        try {
            Connection con1 = new Conexion().getConection();

            String sql = "INSERT INTO material_bibliografico "
                    + "(titulo, autor, editorial, anio_publicacion, isbn, "
                    + "area_tematica, ubicacion_fisica, imagen_url, tipo_material_id, material_dewey_id) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, 1, "
                    + "(SELECT material_dewey_id FROM material_dewey WHERE codigo_especifico = ?))";

            PreparedStatement ps1 = con1.prepareStatement(sql);

            ps1.setString(1, a.getTitulo());
            ps1.setString(2, a.getAutor());
            ps1.setString(3, a.getEditorial());
            ps1.setString(4, a.getAñoPublicacion());
            ps1.setString(5, a.getIsbn());
            ps1.setString(6, a.getAreaTematica());
            ps1.setString(7, a.getUbicacionFisica());

            //SOLO NOMBRE DE IMAGEN
            ps1.setString(8, a.getImagenUrl());

            // LIMPIAR CODIGO DEWEY
            String codigo = a.getCodigoDewey().split(" - ")[0];
            ps1.setString(9, codigo);

            r = ps1.executeUpdate();

            ps1.close();
            con1.close();

            JOptionPane.showMessageDialog(null, "Registrado correctamente");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return r;
    }

    public List<String> getCategorias() {
        List<String> lista = new ArrayList<>();
        try {
            con = conectar.getConection();
            ps = con.prepareStatement("SELECT nombre FROM categoria WHERE estado = 'activo'");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(rs.getString("nombre"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return lista;
    }

    // Cargar Dewey
    public List<String> getDewey() {
        List<String> lista = new ArrayList<>();
        try {
            con = conectar.getConection();
            ps = con.prepareStatement("SELECT codigo_especifico, descripcion FROM material_dewey"
            );
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(rs.getString("codigo_especifico") + " - " + rs.getString("descripcion"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return lista;
    }

}
