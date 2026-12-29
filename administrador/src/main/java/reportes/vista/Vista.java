/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reportes.vista;

/**
 *
 * @author USUARIO
 */
import Administrador.main.PanelIzquierdoAdmin;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.border.EmptyBorder;

public class Vista extends JFrame {

    public PanelIzquierdoAdmin panelIz; 
    private JPanel datos, detalles, botonesReportes;
    private Container contenedor;

    public JButton reporte1, reporte3, reporte4, reporte5;
    public JLabel tituloRe, subreportes, tituloReportes, info;

    public Vista() {
        super("Biblioteca Seminarista - Panel de Administración");
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());

        datos = new JPanel(new BorderLayout());
        datos.setBackground(new Color(101, 58, 30)); 
        datos.setPreferredSize(new Dimension(1366, 80));

        String rutaLogo = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\logo.png";
        ImageIcon logo = new ImageIcon(rutaLogo);
        Image imgLogo = logo.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
        JLabel labelLogo = new JLabel(new ImageIcon(imgLogo));
        labelLogo.setBorder(new EmptyBorder(0, 20, 0, 0));

        String rutaSalir = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\salir.png";
        ImageIcon salir = new ImageIcon(rutaSalir);
        Image imgSalir = salir.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JLabel labelLogo2 = new JLabel(new ImageIcon(imgSalir));
        labelLogo2.setBorder(new EmptyBorder(0, 0, 0, 20));

        datos.add(labelLogo, BorderLayout.WEST);
        datos.add(labelLogo2, BorderLayout.EAST);


        panelIz = new PanelIzquierdoAdmin();


        detalles = new JPanel();
        detalles.setLayout(new BoxLayout(detalles, BoxLayout.Y_AXIS));
        detalles.setBackground(new Color(175, 155, 125)); // Color madera claro
        detalles.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        tituloRe = new JLabel("Reportes");
        tituloRe.setForeground(Color.WHITE);
        tituloRe.setAlignmentX(Component.CENTER_ALIGNMENT);

        subreportes = new JLabel("Generar reportes del sistema en tiempo real");
        subreportes.setForeground(Color.WHITE);
        subreportes.setAlignmentX(Component.CENTER_ALIGNMENT);


        botonesReportes = new JPanel(new GridLayout(2, 2, 30, 30));
        botonesReportes.setOpaque(false);
        botonesReportes.setBorder(BorderFactory.createEmptyBorder(40, 20, 40, 20));

        // botones de reportes con el texto largo
        reporte1 = new JButton("<html><center><b>PRÉSTAMOS ACTIVOS</b><br><br>Listado de todos los préstamos actualmente<br>en curso incluyendo fechas de vencimiento.</center></html>");
        reporte3 = new JButton("<html><center><b>DEVOLUCIONES PENDIENTES</b><br><br>Préstamos que aún no han sido devueltos<br>incluyendo préstamos vencidos.</center></html>");
        reporte4 = new JButton("<html><center><b>DEVOLUCIONES REALIZADAS</b><br><br>Listado histórico de todos los préstamos<br>completados en el sistema.</center></html>");
        reporte5 = new JButton("<html><center><b>ESTADO DE INVENTARIO</b><br><br>Estado actual de todos los materiales<br>registrados en la biblioteca.</center></html>");

        estiloBotonReporte(reporte1);
        estiloBotonReporte(reporte3);
        estiloBotonReporte(reporte4);
        estiloBotonReporte(reporte5);

        botonesReportes.add(reporte1);
        botonesReportes.add(reporte3);
        botonesReportes.add(reporte4);
        botonesReportes.add(reporte5);


        info = new JLabel("<html><center>Reportes de la bliblioteca</center></html>");
        info.setForeground(new Color(60, 30, 10));
        info.setAlignmentX(Component.CENTER_ALIGNMENT);


        detalles.add(tituloRe);
        detalles.add(subreportes);
        detalles.add(Box.createVerticalStrut(20));
        detalles.add(botonesReportes);
        detalles.add(Box.createVerticalGlue());
        detalles.add(info);

 
        contenedor.add(datos, BorderLayout.NORTH);
        contenedor.add(panelIz, BorderLayout.WEST);
        contenedor.add(detalles, BorderLayout.CENTER);

        setSize(1366, 868);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void estiloBotonReporte(JButton btn) {
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(60, 30, 10)); 
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}