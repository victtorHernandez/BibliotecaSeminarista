/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioCatalogo.model;

/**
 *
 * @author USUARIO
 */
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class CatalogoDao {

    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List<Catalogo> listarCatalogo(String dewey, String autor, String isbn) {
        List<Catalogo> lista = new ArrayList<>();

        // Consulta con subconsulta para obtener el estado real del libro
        String sql = "SELECT mb.*, md.codigo_especifico, "
                + "CASE WHEN EXISTS (SELECT 1 FROM prestamo p WHERE p.material_id = mb.material_id AND p.estado = 'activo') "
                + "THEN 'prestado' ELSE mb.estado END AS estado_sincronizado "
                + "FROM material_bibliografico mb "
                + "INNER JOIN material_dewey md ON mb.material_dewey_id = md.material_dewey_id "
                + "WHERE 1=1";

        // Filtros dinámicos
        if (dewey != null && !dewey.isEmpty() && !dewey.equalsIgnoreCase("Todos") && !dewey.equalsIgnoreCase("Dewey")) {
            sql += " AND md.codigo_especifico = ?";
        }
        if (autor != null && !autor.isEmpty() && !autor.equalsIgnoreCase("Autor")) {
            sql += " AND mb.autor = ?";
        }
        if (isbn != null && !isbn.isEmpty() && !isbn.equalsIgnoreCase("ISBN")) {
            sql += " AND mb.isbn = ?";
        }

        try {
            con = conectar.getConection();
            ps = con.prepareStatement(sql);
            int paramIndex = 1;

            // Inyección segura de parámetros
            if (dewey != null && !dewey.isEmpty() && !dewey.equalsIgnoreCase("Todos") && !dewey.equalsIgnoreCase("Dewey")) {
                ps.setString(paramIndex++, dewey);
            }
            if (autor != null && !autor.isEmpty() && !autor.equalsIgnoreCase("Autor")) {
                ps.setString(paramIndex++, autor);
            }
            if (isbn != null && !isbn.isEmpty() && !isbn.equalsIgnoreCase("ISBN")) {
                ps.setString(paramIndex++, isbn);
            }

            rs = ps.executeQuery();
            while (rs.next()) {
                Catalogo libro = new Catalogo();
                libro.setMaterialId(rs.getInt("material_id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setEditorial(rs.getString("editorial"));
                libro.setAnioPublicacion(rs.getString("anio_publicacion"));
                libro.setIsbn(rs.getString("isbn"));
                libro.setAreaTematica(rs.getString("area_tematica"));
                libro.setUbicacionFisica(rs.getString("ubicacion_fisica"));
                libro.setImagenUrl(rs.getString("imagen_url"));
                // Usamos el alias 'estado_sincronizado' para mostrar la realidad del prestamo
                libro.setEstado(rs.getString("estado_sincronizado"));

                libro.setCodigoDewey(rs.getString("codigo_especifico"));
                lista.add(libro);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en CatalogoDao (listar): " + e.getMessage());
        } finally {
            closeResources();
        }
        return lista;
    }

    public List<String> getDewey() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT DISTINCT codigo_especifico FROM material_dewey ORDER BY codigo_especifico ASC";
        try {
            con = conectar.getConection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(rs.getString("codigo_especifico"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al obtener Dewey: " + e.getMessage());
        } finally {
            closeResources();
        }
        return lista;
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
        } catch (Exception e) {
            System.err.println("Error al cerrar recursos: " + e.getMessage());
        }
    }
}
