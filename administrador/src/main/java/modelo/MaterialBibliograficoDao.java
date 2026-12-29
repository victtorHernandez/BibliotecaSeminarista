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

public class MaterialBibliograficoDao implements Crud<MaterialBibliografico> {

    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public MaterialBibliograficoDao() {
    }

    //  evita duplicados
    @Override
    public List<MaterialBibliografico> listar() {
        List<MaterialBibliografico> listaM = new ArrayList<>();
        String sql = """
            SELECT 
                m.material_id, m.titulo, m.autor, m.editorial, m.anio_publicacion,
                m.isbn, m.area_tematica, m.ubicacion_fisica, m.imagen_url,
                m.estado, m.fecha_registro, m.tipo_material_id, m.material_dewey_id,
                MAX(c.categoria_id) AS categoria_id, 
                MAX(c.nombre) AS categoria, 
                MAX(d.codigo_general) AS dewey
            FROM material_bibliografico m
            LEFT JOIN material_categoria mc ON m.material_id = mc.material_id
            LEFT JOIN categoria c  ON mc.categoria_id = c.categoria_id
            LEFT JOIN material_dewey md   ON m.material_dewey_id = md.material_dewey_id
            LEFT JOIN dewey d   ON md.dewey_id = d.dewey_id
            GROUP BY m.material_id
        """;

        try {
            con = conectar.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                listaM.add(mapearMaterial(rs));
            }
        } catch (Exception e) {
            System.out.println("Error listar: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return listaM;
    }

    //  filtro por categoria
    public List<MaterialBibliografico> filtroCategoria(String nombreCategoria) {
        List<MaterialBibliografico> lista = new ArrayList<>();
        String sql = """
            SELECT 
                m.material_id, m.titulo, m.autor, m.editorial, m.anio_publicacion,
                m.isbn, m.area_tematica, m.ubicacion_fisica, m.imagen_url,
                m.estado, m.fecha_registro, m.tipo_material_id, m.material_dewey_id,
                c.nombre AS categoria, mc.categoria_id,
                MAX(d.codigo_general) AS dewey
            FROM material_bibliografico m
            JOIN material_categoria mc ON m.material_id = mc.material_id
            JOIN categoria c   ON mc.categoria_id = c.categoria_id
            LEFT JOIN material_dewey md ON m.material_dewey_id = md.material_dewey_id
            LEFT JOIN dewey d   ON md.dewey_id = d.dewey_id
            WHERE c.nombre = ?
            GROUP BY m.material_id
        """;

        try {
            con = conectar.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, nombreCategoria);
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearMaterial(rs));
            }
        } catch (Exception e) {
            System.out.println("Error filtroCategoria: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return lista;
    }

    // filtro por dewyn
    public List<MaterialBibliografico> filtroDewey(String dewey) {
        List<MaterialBibliografico> lista = new ArrayList<>();
        String sql = """
            SELECT 
                m.material_id, m.titulo, m.autor, m.editorial, m.anio_publicacion,
                m.isbn, m.area_tematica, m.ubicacion_fisica, m.imagen_url,
                m.estado, m.fecha_registro, m.tipo_material_id, m.material_dewey_id,
                MAX(c.categoria_id) AS categoria_id, 
                MAX(c.nombre) AS categoria, 
                d.codigo_general AS dewey
            FROM material_bibliografico m
            LEFT JOIN material_categoria mc ON m.material_id = mc.material_id
            LEFT JOIN categoria c   ON mc.categoria_id = c.categoria_id
            JOIN material_dewey md    ON m.material_dewey_id = md.material_dewey_id
            JOIN dewey d   ON md.dewey_id = d.dewey_id
            WHERE d.codigo_general = ?
            GROUP BY m.material_id
        """;

        try {
            con = conectar.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, dewey);
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearMaterial(rs));
            }
        } catch (Exception e) {
            System.out.println("Error filtroDewey: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return lista;
    }

    //  por titulo
    public List<MaterialBibliografico> buscarPorTitulo(String texto) {
        List<MaterialBibliografico> lista = new ArrayList<>();
        String sql = """
            SELECT 
                m.material_id, m.titulo, m.autor, m.editorial, m.anio_publicacion,
                m.isbn, m.area_tematica, m.ubicacion_fisica, m.imagen_url,
                m.estado, m.fecha_registro, m.tipo_material_id, m.material_dewey_id,
                MAX(c.categoria_id) AS categoria_id, 
                MAX(c.nombre) AS categoria, 
                MAX(d.codigo_general) AS dewey
            FROM material_bibliografico m
            LEFT JOIN material_categoria mc ON m.material_id = mc.material_id
            LEFT JOIN categoria c   ON mc.categoria_id = c.categoria_id
            LEFT JOIN material_dewey md  ON m.material_dewey_id = md.material_dewey_id
            LEFT JOIN dewey d    ON md.dewey_id = d.dewey_id
            WHERE m.titulo LIKE ?
            GROUP BY m.material_id
        """;

        try {
            con = conectar.getConexion();
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + texto + "%");
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearMaterial(rs));
            }
        } catch (Exception e) {
            System.out.println("Error buscarPorTitulo: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return lista;
    }

    private MaterialBibliografico mapearMaterial(ResultSet rs) throws SQLException {
        MaterialBibliografico m = new MaterialBibliografico();
        m.setMaterial_bibliografico_id(rs.getInt("material_id"));
        m.setIsbn(rs.getString("isbn"));
        m.setTitulo(rs.getString("titulo"));
        m.setAutor(rs.getString("autor"));
        m.setEditorial(rs.getString("editorial"));
        m.setAnioPublicacion(rs.getInt("anio_publicacion"));
        m.setCategoria_id(rs.getInt("categoria_id"));
        m.setCategoria(rs.getString("categoria"));
        m.setArea_tematica(rs.getString("area_tematica"));
        m.setUbicacion_fisica(rs.getString("ubicacion_fisica"));
        m.setEstado_fisico(rs.getString("estado"));
        m.setFecha_registro(rs.getString("fecha_registro"));
        m.setTipo_material(rs.getInt("tipo_material_id"));
        m.setMaterial_dewey_id(rs.getInt("material_dewey_id"));
        m.setImagen_url(rs.getString("imagen_url"));
        m.setDewey(rs.getString("dewey"));
        return m;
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
        } catch (SQLException e) {
            System.out.println("Error al cerrar conexión: " + e.getMessage());
        }
    }

    @Override
    public int setActualizar(MaterialBibliografico tr) {
        return 0;
    }

    @Override
    public int setAgregar(MaterialBibliografico tr) {
        return 0;
    }

    @Override
    public int setEliminar(int id) {
        return 0;
    }
}
