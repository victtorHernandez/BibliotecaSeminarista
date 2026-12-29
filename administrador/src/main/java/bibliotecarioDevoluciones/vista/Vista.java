/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioDevoluciones.vista;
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
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;


public class Vista extends JFrame {

    public MenuLateral panelIz;
    private JPanel datos, detalles;
    private Container contenedor;

    public JLabel jtitulo, jsubtitulo, nombrePanel, tituloRe, subregistro, jTitulo, jautor, jimagen;

    public JTextField tBusquedaDev, tObservacionesDev;
    public JButton bBuscarDev, bBuenEstado, bDanosMenores, bConfirmarDev;
    public JLabel lFechaPrestamo, lFechaLimite, lDiasRetraso, lAlertRetraso;

    public JScrollPane miscroll;

    public Vista() {
        super("Biblioteca Seminarista - Gestión de Devoluciones");
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());

        datos = new JPanel(new BorderLayout());
        datos.setBackground(new Color(101, 58, 30));
        datos.setPreferredSize(new Dimension(1366, 80));

        // Logo Biblioteca
        String rutaLogo = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\logo.png";
        ImageIcon logo = new ImageIcon(rutaLogo);
        Image imgLogo = logo.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
        JLabel labelLogo = new JLabel(new ImageIcon(imgLogo));
        labelLogo.setBorder(new EmptyBorder(0, 20, 0, 0));

        // Boton Salir
        String rutaSalir = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\salir.png";
        ImageIcon salir = new ImageIcon(rutaSalir);
        Image imgSalir = salir.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JLabel labelLogo2 = new JLabel(new ImageIcon(imgSalir));
        labelLogo2.setBorder(new EmptyBorder(0, 0, 0, 20));

        datos.add(labelLogo, BorderLayout.WEST);
        datos.add(labelLogo2, BorderLayout.EAST);

        panelIz = new MenuLateral();
        panelIz.devoluciones.setBackground(new Color(222, 170, 110));

        detalles = new JPanel();
        detalles.setLayout(new BoxLayout(detalles, BoxLayout.Y_AXIS));
        detalles.setBackground(new Color(0xD9C7B8));
        detalles.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        tituloRe = new JLabel("Gestión de Devoluciones");
        tituloRe.setForeground(new Color(0x401F13));
        tituloRe.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelBusqueda.setBackground(Color.WHITE);
        panelBusqueda.setMaximumSize(new Dimension(1000, 60));
        panelBusqueda.setBorder(BorderFactory.createLineBorder(new Color(101, 58, 30), 1));

        tBusquedaDev = new JTextField(30);
        tBusquedaDev.setPreferredSize(new Dimension(0, 30));
        bBuscarDev = new JButton("BUSCAR PRÉSTAMO");
        estilizarBotonAccion(bBuscarDev);

        panelBusqueda.add(new JLabel("ID Préstamo / Usuario:"));
        panelBusqueda.add(tBusquedaDev);
        panelBusqueda.add(bBuscarDev);

        lAlertRetraso = new JLabel(" ");
        lAlertRetraso.setForeground(new Color(200, 0, 0));
        lAlertRetraso.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel tarjeta = new JPanel(new BorderLayout(25, 0));
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setMaximumSize(new Dimension(1000, 280));
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // Imagen del Libro
        jimagen = new JLabel();
        jimagen.setPreferredSize(new Dimension(140, 190));
        jimagen.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        jimagen.setHorizontalAlignment(SwingConstants.CENTER);
        tarjeta.add(jimagen, BorderLayout.WEST);

        JPanel infoPanel = new JPanel(new GridLayout(5, 1, 5, 5));
        infoPanel.setBackground(Color.WHITE);

        JLabel lHeader1 = new JLabel("DETALLES DEL PRÉSTAMO");
        lHeader1.setForeground(Color.GRAY);

        jTitulo = new JLabel("Título: -");
        jautor = new JLabel("Autor: -");

        JLabel lHeader2 = new JLabel("INFORMACIÓN DEL SOCIO");
        lHeader2.setForeground(Color.GRAY);
        lHeader2.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        subregistro = new JLabel("Usuario: -");

        infoPanel.add(lHeader1);
        infoPanel.add(jTitulo);
        infoPanel.add(jautor);
        infoPanel.add(lHeader2);
        infoPanel.add(subregistro);
        tarjeta.add(infoPanel, BorderLayout.CENTER);

        JPanel acciones = new JPanel(new GridLayout(4, 1, 0, 10));
        acciones.setBackground(Color.WHITE);
        acciones.setPreferredSize(new Dimension(250, 0));

        JLabel lCondicion = new JLabel("CONDICIÓN DE ENTREGA");

        bBuenEstado = new JButton("Buen estado");
        bDanosMenores = new JButton("Daños menores");
        tObservacionesDev = new JTextField("Observaciones...");
        tObservacionesDev.setForeground(Color.GRAY);

        acciones.add(lCondicion);
        acciones.add(bBuenEstado);
        acciones.add(bDanosMenores);
        acciones.add(tObservacionesDev);
        tarjeta.add(acciones, BorderLayout.EAST);

        JPanel fechas = new JPanel(new GridLayout(2, 4, 20, 10));
        fechas.setBackground(new Color(255, 255, 255, 180));
        fechas.setMaximumSize(new Dimension(1000, 110));
        fechas.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));

        lFechaPrestamo = new JLabel("-", SwingConstants.CENTER);
        lFechaLimite = new JLabel("-", SwingConstants.CENTER);
        lDiasRetraso = new JLabel("-", SwingConstants.CENTER);
        bConfirmarDev = new JButton("CONFIRMAR DEVOLUCIÓN");
        estilizarBotonConfirmar(bConfirmarDev);

        // Encabezados
        JLabel h1 = new JLabel("Fecha Préstamo", SwingConstants.CENTER);
        JLabel h2 = new JLabel("Fecha Límite", SwingConstants.CENTER);
        JLabel h3 = new JLabel("Días Retraso", SwingConstants.CENTER);

        fechas.add(h1);
        fechas.add(h2);
        fechas.add(h3);
        fechas.add(new JLabel(""));

        fechas.add(lFechaPrestamo);
        fechas.add(lFechaLimite);
        fechas.add(lDiasRetraso);
        fechas.add(bConfirmarDev);

        detalles.add(tituloRe);
        detalles.add(Box.createVerticalStrut(30));
        detalles.add(panelBusqueda);
        detalles.add(Box.createVerticalStrut(15));
        detalles.add(lAlertRetraso);
        detalles.add(Box.createVerticalStrut(10));
        detalles.add(tarjeta);
        detalles.add(Box.createVerticalStrut(25));
        detalles.add(fechas);
        detalles.add(Box.createVerticalGlue());

        miscroll = new JScrollPane(detalles);
        miscroll.setBorder(null);
        miscroll.getVerticalScrollBar().setUnitIncrement(16);

        contenedor.add(panelIz, BorderLayout.WEST);
        contenedor.add(datos, BorderLayout.NORTH);
        contenedor.add(miscroll, BorderLayout.CENTER);

        setSize(1366, 868);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void estilizarBotonAccion(JButton btn) {
        btn.setBackground(new Color(101, 58, 30));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void estilizarBotonConfirmar(JButton btn) {
        btn.setBackground(new Color(76, 175, 80));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
