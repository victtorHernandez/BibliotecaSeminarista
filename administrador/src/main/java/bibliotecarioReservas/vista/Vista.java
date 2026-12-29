/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioReservas.vista;
import bibliotecario.main.MenuLateral;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author USUARIO
 */


public class Vista extends JFrame {

    public MenuLateral panelIz; 
    private JPanel datos, detalles;
    private Container contenedor;
    
    public JLabel tituloRe, lbSubSeccion;
    public JTextField tUsuarioPrestamo, tLibroPrestamo;
    public JButton btnRegistrarPrestamo;
    public JLabel lblCantActivos, lblCantHoy, lblCantVencidos, lblCantPorVencer;
    public JTable tablaPrestamosRecientes, tablaReservasPendientes;
    public DefaultTableModel modeloPrestamos, modeloReservas;
    public JScrollPane miscroll;

    public Vista() {
        super("Biblioteca Seminarista - Gestión de Préstamos");
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());

   
        datos = new JPanel(new BorderLayout());
        datos.setBackground(new Color(101, 58, 30));
        datos.setPreferredSize(new Dimension(1366, 70));

        String rutaLogo = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\logo.png";
        ImageIcon logoIcon = new ImageIcon(new ImageIcon(rutaLogo).getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH));
        JLabel labelLogo = new JLabel(logoIcon);
        labelLogo.setBorder(new EmptyBorder(0, 20, 0, 0));
        
        String rutaSalir = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\salir.png";
        ImageIcon salirIcon = new ImageIcon(new ImageIcon(rutaSalir).getImage().getScaledInstance(45, 45, Image.SCALE_SMOOTH));
        JLabel labelSalir = new JLabel(salirIcon);
        labelSalir.setBorder(new EmptyBorder(0, 0, 0, 20));

        datos.add(labelLogo, BorderLayout.WEST);
        datos.add(labelSalir, BorderLayout.EAST);

      
        panelIz = new MenuLateral();
        panelIz.reservas.setBackground(new Color(222, 170, 110)); 

        detalles = new JPanel();
        detalles.setLayout(new BoxLayout(detalles, BoxLayout.Y_AXIS));
        detalles.setBackground(new Color(0xD9C7B8)); 
        detalles.setBorder(new EmptyBorder(20, 40, 20, 40)); // Margen controlado

      
        tituloRe = new JLabel("Préstamos y Reservas");
        tituloRe.setForeground(new Color(0x401F13));
        tituloRe.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        lbSubSeccion = new JLabel("Control de inventario y registros de salida");
        lbSubSeccion.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        detalles.add(tituloRe);
        detalles.add(lbSubSeccion);
        detalles.add(Box.createVerticalStrut(25));

  
        JPanel pForm = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        pForm.setOpaque(false);
        pForm.setMaximumSize(new Dimension(1000, 80));

        tUsuarioPrestamo = new JTextField("ID Usuario");
        tLibroPrestamo = new JTextField("Código Libro");
        configurarTextField(tUsuarioPrestamo, 160);
        configurarTextField(tLibroPrestamo, 160);
        
        btnRegistrarPrestamo = new JButton("REGISTRAR PRÉSTAMO");
        btnRegistrarPrestamo.setPreferredSize(new Dimension(200, 35));
        btnRegistrarPrestamo.setBackground(new Color(101, 58, 30));
        btnRegistrarPrestamo.setForeground(Color.WHITE);
        btnRegistrarPrestamo.setFocusPainted(false);

        pForm.add(new JLabel("Asignar a:"));
        pForm.add(tUsuarioPrestamo);
        pForm.add(new JLabel("Material:"));
        pForm.add(tLibroPrestamo);
        pForm.add(btnRegistrarPrestamo);

        detalles.add(pForm);
        detalles.add(Box.createVerticalStrut(20));

   
        JPanel pCards = new JPanel(new GridLayout(1, 4, 20, 0));
        pCards.setOpaque(false);
        pCards.setMaximumSize(new Dimension(1000, 90)); 
        pCards.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblCantActivos = new JLabel("0", SwingConstants.CENTER);
        lblCantHoy = new JLabel("0", SwingConstants.CENTER);
        lblCantVencidos = new JLabel("0", SwingConstants.CENTER);
        lblCantPorVencer = new JLabel("0", SwingConstants.CENTER);

        pCards.add(crearCard("ACTIVOS", lblCantActivos, new Color(209, 228, 255)));
        pCards.add(crearCard("HOY", lblCantHoy, new Color(209, 255, 228)));
        pCards.add(crearCard("VENCIDOS", lblCantVencidos, new Color(255, 209, 209)));
        pCards.add(crearCard("POR VENCER", lblCantPorVencer, new Color(255, 246, 209)));

        detalles.add(pCards);
        detalles.add(Box.createVerticalStrut(30));

   
        modeloPrestamos = new DefaultTableModel(new Object[]{"USUARIO", "LIBRO", "FECHA", "VENCE", "ESTADO"}, 0);
        tablaPrestamosRecientes = agregarSeccionTabla("PRÉSTAMOS RECIENTES", modeloPrestamos);
        
        detalles.add(Box.createVerticalStrut(30));
        
        modeloReservas = new DefaultTableModel(new Object[]{"CÓDIGO", "LIBRO", "USUARIO", "FECHA", "ESTADO"}, 0);
        tablaReservasPendientes = agregarSeccionTabla("RESERVAS PENDIENTES", modeloReservas);

   
        miscroll = new JScrollPane(detalles);
        miscroll.setBorder(null);
        miscroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        miscroll.getVerticalScrollBar().setUnitIncrement(16);

        contenedor.add(panelIz, BorderLayout.WEST);
        contenedor.add(datos, BorderLayout.NORTH);
        contenedor.add(miscroll, BorderLayout.CENTER);

        setSize(1280, 820); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void configurarTextField(JTextField tf, int ancho) {
        tf.setPreferredSize(new Dimension(ancho, 35));
        tf.setBorder(BorderFactory.createLineBorder(new Color(101, 58, 30)));
    }

    private JTable agregarSeccionTabla(String titulo, DefaultTableModel modelo) {
        JLabel lbl = new JLabel(titulo);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        detalles.add(lbl);
        detalles.add(Box.createVerticalStrut(10));
        
        JTable tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        
        JScrollPane sp = new JScrollPane(tabla);
        sp.setMaximumSize(new Dimension(1000, 180)); 
        sp.setAlignmentX(Component.CENTER_ALIGNMENT);
        detalles.add(sp);
        
        return tabla; 
    }

    private JPanel crearCard(String titulo, JLabel valorLbl, Color fondo) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(fondo);
        p.setBorder(BorderFactory.createLineBorder(new Color(0,0,0,20)));
        JLabel t = new JLabel(titulo, SwingConstants.CENTER);
        p.add(t, BorderLayout.NORTH);
        p.add(valorLbl, BorderLayout.CENTER);
        return p;
    }
}