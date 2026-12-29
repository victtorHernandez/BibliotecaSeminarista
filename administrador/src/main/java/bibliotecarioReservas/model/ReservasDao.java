/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioReservas.model;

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
public class ReservasDao {

    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public boolean guardarPrestamo(String nombreUsuario, String tituloLibro, String fechaP, String fechaV) {

        String sql = "INSERT INTO prestamo (usuario_id, material_id, bibliotecario_id, fecha_prestamo, fecha_devolucion_estimada, estado) "
                + "VALUES ("
                + "(SELECT usuario_id FROM usuario WHERE nombre LIKE ? LIMIT 1), "
                + "(SELECT material_id FROM material_bibliografico WHERE titulo LIKE ? LIMIT 1), "
                + "1, ?, ?, 'activo')";

        try {
            con = conectar.getConection();
            ps = con.prepareStatement(sql);

            ps.setString(1, "%" + nombreUsuario + "%");
            ps.setString(2, "%" + tituloLibro + "%");
            ps.setString(3, fechaP);
            ps.setString(4, fechaV);

            int res = ps.executeUpdate();
            return res > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL: " + e.getMessage());
            return false;
        } finally {
            cerrarConexiones();
        }
    }

    // la lista de reservas para la tabla inferior de la Vista.
    public List<Reservas> listarReservasPendientes() {
        List<Reservas> lista = new ArrayList<>();
        String sql = "SELECT r.reserva_id, m.titulo, u.nombre, r.fecha_reserva, r.estado "
                + "FROM reserva r "
                + "JOIN material_bibliografico m ON r.material_id = m.material_id "
                + "JOIN usuario u ON r.usuario_id = u.usuario_id "
                + "WHERE r.estado != 'completada' "
                + "ORDER BY r.fecha_reserva DESC";
        try {
            con = conectar.getConection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Reservas res = new Reservas();
                res.setCodigo("RSV-" + rs.getInt("reserva_id"));
                res.setTituloLibro(rs.getString("titulo"));
                res.setNombreUsuario(rs.getString("nombre"));
                res.setFechaReserva(rs.getString("fecha_reserva"));
                res.setEstado(rs.getString("estado"));
                lista.add(res);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar reservas: " + e.getMessage());
        } finally {
            cerrarConexiones();
        }
        return lista;
    }

    // los conteos para las tarjetas de colores del Dashboard.
    public int[] obtenerContadoresDashboard() {
        int[] counts = new int[4];
        try {
            con = conectar.getConection();

            ps = con.prepareStatement("SELECT COUNT(*) FROM prestamo WHERE estado = 'activo'");
            rs = ps.executeQuery();
            if (rs.next()) {
                counts[0] = rs.getInt(1);
            }

            ps = con.prepareStatement("SELECT COUNT(*) FROM prestamo WHERE DATE(fecha_devolucion_real) = CURDATE()");
            rs = ps.executeQuery();
            if (rs.next()) {
                counts[1] = rs.getInt(1);
            }

            ps = con.prepareStatement("SELECT COUNT(*) FROM prestamo WHERE estado = 'atrasado' OR (estado = 'activo' AND fecha_devolucion_estimada < CURDATE())");
            rs = ps.executeQuery();
            if (rs.next()) {
                counts[2] = rs.getInt(1);
            }

            ps = con.prepareStatement("SELECT COUNT(*) FROM reserva WHERE estado = 'pendiente'");
            rs = ps.executeQuery();
            if (rs.next()) {
                counts[3] = rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println("Error en contadores: " + e.getMessage());
        } finally {
            cerrarConexiones();
        }
        return counts;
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
            System.err.println("Error cerrando conexión: " + e.getMessage());
        }
    }

    public List<Object[]> listarPrestamosRecientes() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT u.nombre, m.titulo, p.fecha_prestamo, p.fecha_devolucion_estimada, p.estado "
                + "FROM prestamo p "
                + "JOIN usuario u ON p.usuario_id = u.usuario_id "
                + "JOIN material_bibliografico m ON p.material_id = m.material_id "
                + "ORDER BY p.prestamo_id DESC LIMIT 10";
        try {
            con = conectar.getConection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getString(1); // Usuario
                fila[1] = rs.getString(2); // Libro
                fila[2] = rs.getString(3); // Fecha
                fila[3] = rs.getString(4); // Vence
                fila[4] = rs.getString(5); // Estado
                lista.add(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar préstamos: " + e.getMessage());
        } finally {
            cerrarConexiones();
        }
        return lista;
    }
}
