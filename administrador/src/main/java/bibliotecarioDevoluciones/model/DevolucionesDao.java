/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioDevoluciones.model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author USUARIO
 */


public class DevolucionesDao {

    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List<Devoluciones> listarPrestamosPendientes() {
        List<Devoluciones> lista = new ArrayList<>();
        String sql = "SELECT p.prestamo_id, m.titulo, m.autor, m.imagen_url, m.isbn, "
                + "u.nombre, u.apellidos, u.correo_electronico, "
                + "p.fecha_prestamo, p.fecha_devolucion_estimada, p.estado "
                + "FROM prestamo p "
                + "JOIN material_bibliografico m ON p.material_id = m.material_id "
                + "JOIN usuario u ON p.usuario_id = u.usuario_id "
                + "WHERE p.estado = 'activo' OR p.estado = 'atrasado'";

        try {
            con = conectar.getConection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Devoluciones d = new Devoluciones();
                d.setPrestamoId(rs.getInt("prestamo_id"));
                d.setTitulo(rs.getString("titulo"));
                d.setAutor(rs.getString("autor"));
                d.setImagen(rs.getString("imagen_url"));
                d.setIsbn(rs.getString("isbn"));
                d.setNombreUsuario(rs.getString("nombre"));
                d.setApellidoUsuario(rs.getString("apellidos"));
                d.setCorreo(rs.getString("correo_electronico"));
                d.setFechaPrestamo(rs.getString("fecha_prestamo"));
                d.setFechaLimite(rs.getString("fecha_devolucion_estimada"));
                d.setEstado(rs.getString("estado"));
                lista.add(d);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en lista: " + e.getMessage());
        } finally {
            cerrarRecursos();
        }
        return lista;
    }

    public int confirmarDevolucion(int prestamoId, String estadoFisico, String observaciones) {
        int r = 0;
        // finalizar el prestamo
        String sqlPrestamo = "UPDATE prestamo SET estado = 'devuelto', fecha_devolucion_real = NOW(), "
                + "estado_fisico = ?, observaciones = ? WHERE prestamo_id = ?";

        // liberar el libro en el catalogo (Cambiar 'prestado' a 'disponible')
        String sqlMaterial = "UPDATE material_bibliografico SET estado = 'disponible' "
                + "WHERE material_id = (SELECT material_id FROM prestamo WHERE prestamo_id = ?)";

        try {
            con = conectar.getConection();
            // Iniciamos transacción
            con.setAutoCommit(false);

            // actualizamos Prestamo
            ps = con.prepareStatement(sqlPrestamo);
            ps.setString(1, estadoFisico);
            ps.setString(2, observaciones);
            ps.setInt(3, prestamoId);
            r = ps.executeUpdate();

            // actualizamos material
            ps = con.prepareStatement(sqlMaterial);
            ps.setInt(1, prestamoId);
            ps.executeUpdate();

            con.commit();
        } catch (Exception e) {
            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (Exception ex) {
            }
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        } finally {
            cerrarRecursos();
        }
        return r;
    }

    public List<Devoluciones> buscarPorTitulo(String texto) {
        List<Devoluciones> lista = new ArrayList<>();
        String sql = "SELECT p.prestamo_id, m.titulo, m.autor, m.imagen_url, m.isbn, "
                + "u.nombre, u.apellidos, u.correo_electronico, "
                + "p.fecha_prestamo, p.fecha_devolucion_estimada, p.estado "
                + "FROM prestamo p "
                + "JOIN material_bibliografico m ON p.material_id = m.material_id "
                + "JOIN usuario u ON p.usuario_id = u.usuario_id "
                + "WHERE (p.estado = 'activo' OR p.estado = 'atrasado') "
                + "AND m.titulo LIKE ?";

        try {
            con = conectar.getConection();
            ps = con.prepareStatement(sql);
            ps.setString(1, "%" + texto + "%");
            rs = ps.executeQuery();

            while (rs.next()) {
                Devoluciones d = new Devoluciones();
                d.setPrestamoId(rs.getInt("prestamo_id"));
                d.setTitulo(rs.getString("titulo"));
                d.setAutor(rs.getString("autor"));
                d.setImagen(rs.getString("imagen_url"));
                d.setIsbn(rs.getString("isbn"));
                d.setNombreUsuario(rs.getString("nombre"));
                d.setApellidoUsuario(rs.getString("apellidos"));
                d.setCorreo(rs.getString("correo_electronico"));
                d.setFechaPrestamo(rs.getString("fecha_prestamo"));
                d.setFechaLimite(rs.getString("fecha_devolucion_estimada"));
                d.setEstado(rs.getString("estado"));
                lista.add(d);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en búsqueda: " + e.getMessage());
        } finally {
            cerrarRecursos();
        }
        return lista;
    }

    private void cerrarRecursos() {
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
            System.err.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}
