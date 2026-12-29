/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reportes.model;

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
public class ReportesDao {

    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public List<Object[]> obtenerPrestamosActivos() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT p.prestamo_id, m.material_id, m.titulo, u.nombre, p.fecha_prestamo, "
                + "p.fecha_devolucion_estimada, p.estado "
                + "FROM prestamo p "
                + "JOIN material_bibliografico m ON p.material_id = m.material_id "
                + "JOIN usuario u ON p.usuario_id = u.usuario_id "
                + "WHERE p.estado = 'activo'";
        try (Connection con = conectar.getConection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Object[]{
                    rs.getInt("prestamo_id"),
                    "LIB-" + rs.getInt("material_id"),
                    rs.getString("titulo"),
                    rs.getString("nombre"),
                    rs.getTimestamp("fecha_prestamo"),
                    rs.getDate("fecha_devolucion_estimada"),
                    rs.getString("estado"),
                    "Pendiente" // Cálculo de días restantes
                });
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar reporte: " + e.getMessage());
        }
        return lista;
    }

    // Estado de Inventario
    public List<String[]> obtenerEstadoInventario() {
        List<String[]> lista = new ArrayList<>();
        // Consulta basada en tu tabla material_bibliografico[cite: 1]
        String sql = "SELECT titulo, autor, estado, ubicacion_fisica FROM material_bibliografico";

        try {
            con = conectar.getConection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new String[]{
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getString("estado"),
                    rs.getString("ubicacion_fisica")
                });
            }
        } catch (SQLException e) {
            System.out.println("Error en Reporte Inventario: " + e.getMessage());
        } finally {
            cerrarConexiones();
        }
        return lista;
    }

    public List<Object[]> obtenerPrestamosPorFecha(String fechaInicio, String fechaFin) {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT p.prestamo_id, m.material_id, m.titulo, u.nombre, p.fecha_prestamo, "
                + "p.fecha_devolucion_estimada, p.estado "
                + "FROM prestamo p "
                + "JOIN material_bibliografico m ON p.material_id = m.material_id "
                + "JOIN usuario u ON p.usuario_id = u.usuario_id "
                + "WHERE p.fecha_prestamo BETWEEN STR_TO_DATE(?, '%d/%m/%Y') "
                + "AND STR_TO_DATE(?, '%d/%m/%Y') AND p.estado = 'activo'";

        try (Connection con = conectar.getConection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, fechaInicio);
            ps.setString(2, fechaFin);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Object[]{
                        rs.getInt("prestamo_id"),
                        rs.getInt("material_id"),
                        rs.getString("titulo"),
                        rs.getString("nombre"),
                        rs.getTimestamp("fecha_prestamo"),
                        rs.getDate("fecha_devolucion_estimada"),
                        rs.getString("estado"),
                        "Pendiente"
                    });
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al filtrar por fecha: " + e.getMessage());
        }
        return lista;
    }

    private void cerrarConexiones() {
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
            System.out.println("Error al cerrar: " + e.getMessage());
        }
    }
}
