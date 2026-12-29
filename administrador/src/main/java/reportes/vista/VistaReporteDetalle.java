/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reportes.vista;

import Administrador.main.PanelIzquierdoAdmin;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 *
 * @author USUARIO
 */
public class VistaReporteDetalle extends JFrame {

    public PanelIzquierdoAdmin panelIz;
    private JPanel datos, detalles, panelFiltros;
    private Container contenedor;

    public JLabel tituloDetalle;
    public JTextField tFechaInicio, tFechaFin;
    public JButton bAplicarFiltros, bGenerarPDF;
    public JTable tablaResultados;
    public DefaultTableModel modeloTabla;
    public JScrollPane scrollTabla;

    public VistaReporteDetalle() {
        super("Biblioteca Seminarista - Detalle de Reporte");
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());

        datos = new JPanel(new BorderLayout());
        datos.setBackground(new Color(101, 58, 30)); 
        datos.setPreferredSize(new Dimension(1366, 80)); 


        JPanel panelLogos = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        panelLogos.setOpaque(false);

        // Logo Principal
        String rutaLogo = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\logo.png";
        ImageIcon iconoLogo = new ImageIcon(rutaLogo);
        Image imgLogo = iconoLogo.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
        JLabel labelLogo = new JLabel(new ImageIcon(imgLogo));
        panelLogos.add(labelLogo);

        // Icono Salir (Flecha a la Derecha como en image_10fb1f.png)
        String rutaSalir = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\salir.png";
        ImageIcon iconoSalir = new ImageIcon(rutaSalir);
        Image imgSalir = iconoSalir.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JLabel labelSalir = new JLabel(new ImageIcon(imgSalir));
        labelSalir.setBorder(new EmptyBorder(0, 0, 0, 20));

        datos.add(panelLogos, BorderLayout.WEST);
        datos.add(labelSalir, BorderLayout.EAST);


        panelIz = new PanelIzquierdoAdmin();


        detalles = new JPanel(new BorderLayout());
        detalles.setBackground(new Color(175, 155, 125)); 
        detalles.setBorder(new EmptyBorder(30, 50, 30, 50));


        JPanel superiorDetalle = new JPanel();
        superiorDetalle.setLayout(new BoxLayout(superiorDetalle, BoxLayout.Y_AXIS));
        superiorDetalle.setOpaque(false);

        tituloDetalle = new JLabel("Reporte de Préstamos Activos");
        tituloDetalle.setForeground(new Color(60, 30, 10));
        tituloDetalle.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelFiltros = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        panelFiltros.setOpaque(false);

        tFechaInicio = new JTextField(10);
        tFechaFin = new JTextField(10);
        bAplicarFiltros = new JButton("Aplicar Filtros");
        estiloBotonAccion(bAplicarFiltros, new Color(222, 170, 110));

        panelFiltros.add(new JLabel("Fecha Inicio:"));
        panelFiltros.add(tFechaInicio);
        panelFiltros.add(new JLabel("Fecha Fin:"));
        panelFiltros.add(tFechaFin);
        panelFiltros.add(bAplicarFiltros);

        superiorDetalle.add(tituloDetalle);
        superiorDetalle.add(panelFiltros);

 
        String[] columnas = {"ID", "Código Libro", "Título", "Usuario", "Fecha Préstamo", "Fecha Devolución", "Estado", "Días Restantes"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaResultados = new JTable(modeloTabla);
        tablaResultados.setRowHeight(30);
        
        JTableHeader header = tablaResultados.getTableHeader();
        header.setBackground(Color.WHITE);
        header.setForeground(new Color(60, 30, 10));


        scrollTabla = new JScrollPane(tablaResultados);
        scrollTabla.setBorder(BorderFactory.createLineBorder(new Color(101, 58, 30)));

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelInferior.setOpaque(false);
        panelInferior.setBorder(new EmptyBorder(20, 0, 0, 0));

        bGenerarPDF = new JButton("Generar PDF");
        estiloBotonAccion(bGenerarPDF, new Color(222, 170, 110));
        panelInferior.add(bGenerarPDF);

        detalles.add(superiorDetalle, BorderLayout.NORTH);
        detalles.add(scrollTabla, BorderLayout.CENTER);
        detalles.add(panelInferior, BorderLayout.SOUTH);

        contenedor.add(datos, BorderLayout.NORTH);
        contenedor.add(panelIz, BorderLayout.WEST);
        contenedor.add(detalles, BorderLayout.CENTER);

        setSize(1366, 868);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void estiloBotonAccion(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(new Color(60, 30, 10));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(101, 58, 30), 1));
        btn.setPreferredSize(new Dimension(160, 35));
    }
}