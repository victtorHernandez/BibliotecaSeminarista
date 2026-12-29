/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioActualizarEstado.vista;

/**
 *
 * @author USUARIO
 */
import bibliotecario.main.MenuLateral;
import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.Font;
import java.awt.Cursor;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class Vista extends JFrame {


    public MenuLateral panelIz;
    private JPanel datos, detalles;
    private Container contenedor;


    public JLabel tituloRe;
    public JTextField tbusqueda;
    public JButton bbuscar;


    public JPanel panelResultado;
    public JLabel lTitulo, lId, lAutor, lEditorial, lDewey, lEstadoActual, limagen;

    public JButton bDisponible, bPrestado, bReservado, bMantenimiento;
    public JTextArea taMotivo;
    public JButton bActualizar;

    public JScrollPane miscroll;

    public Vista() {
        super("Bibliotecario - Actualizar Estado Físico");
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

        panelIz = new MenuLateral();
        panelIz.actualizar.setBackground(new Color(222, 170, 110));

        detalles = new JPanel();
        detalles.setLayout(new BoxLayout(detalles, BoxLayout.Y_AXIS));
        detalles.setBackground(new Color(0xD9C7B8));
        detalles.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        tituloRe = new JLabel("Actualización de Estado Físico de Materiales");
        tituloRe.setForeground(new Color(0x401F13));
        tituloRe.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.setOpaque(false);
        panelBusqueda.setMaximumSize(new Dimension(1100, 60));

        JLabel lBuscar = new JLabel("Buscar Material por ID o Título: ");
        lBuscar.setForeground(new Color(0x401F13));

        tbusqueda = new JTextField(35);
        tbusqueda.setPreferredSize(new Dimension(0, 35));

        bbuscar = new JButton("BUSCAR");
        estilizarBotonPrimario(bbuscar);

        panelBusqueda.add(lBuscar);
        panelBusqueda.add(tbusqueda);
        panelBusqueda.add(bbuscar);

        // Se activara desde el controlador
        panelResultado = new JPanel();
        panelResultado.setLayout(new BoxLayout(panelResultado, BoxLayout.Y_AXIS));
        panelResultado.setBackground(new Color(0xEADDD0));
        panelResultado.setMaximumSize(new Dimension(1000, 500));
        panelResultado.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(0xC4A882), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        panelResultado.setVisible(false);

        // Cabecera de la tarjeta
        JPanel headerCard = new JPanel(new BorderLayout());
        headerCard.setOpaque(false);
        lTitulo = new JLabel("Título del Libro");

        lEstadoActual = new JLabel("ESTADO ACTUAL");
        lEstadoActual.setForeground(new Color(101, 58, 30));

        headerCard.add(lTitulo, BorderLayout.WEST);
        headerCard.add(lEstadoActual, BorderLayout.EAST);

        lId = new JLabel("ID: 00000");
        lId.setForeground(Color.GRAY);

        // Informacion detallada con imagen
        JPanel panelInfoLibro = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        panelInfoLibro.setOpaque(false);

        limagen = new JLabel();
        limagen.setPreferredSize(new Dimension(120, 160));
        limagen.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        limagen.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel panelTexto = new JPanel(new GridLayout(3, 2, 5, 10));
        panelTexto.setOpaque(false);
        lAutor = new JLabel("-");
        lEditorial = new JLabel("-");
        lDewey = new JLabel("-");

        panelTexto.add(new JLabel("Autor:"));
        panelTexto.add(lAutor);
        panelTexto.add(new JLabel("Editorial:"));
        panelTexto.add(lEditorial);
        panelTexto.add(new JLabel("Dewey:"));
        panelTexto.add(lDewey);

        panelInfoLibro.add(limagen);
        panelInfoLibro.add(panelTexto);

        // Seccion de Cambios de Estado
        JLabel lCambiar = new JLabel("Seleccionar Nuevo Estado:");
        lCambiar.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

        JPanel panelEstados = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelEstados.setOpaque(false);

        bDisponible = new JButton("Disponible");
        bPrestado = new JButton("Prestado");
        bReservado = new JButton("Reservado");
        bMantenimiento = new JButton("Mantenimiento");

        for (JButton b : new JButton[]{bDisponible, bPrestado, bReservado, bMantenimiento}) {
            b.setPreferredSize(new Dimension(140, 40));
            b.setBackground(Color.WHITE);
            b.setFocusPainted(false);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        panelEstados.add(bDisponible);
        panelEstados.add(bPrestado);
        panelEstados.add(bReservado);
        panelEstados.add(bMantenimiento);

        // Área de comentarios
        taMotivo = new JTextArea(3, 40);
        taMotivo.setLineWrap(true);
        taMotivo.setWrapStyleWord(true);
        JScrollPane scrollMotivo = new JScrollPane(taMotivo);
        scrollMotivo.setBorder(BorderFactory.createTitledBorder("Motivo o notas del cambio"));
        scrollMotivo.setMaximumSize(new Dimension(950, 100));

        bActualizar = new JButton("GUARDAR CAMBIOS DE ESTADO");
        estilizarBotonPrimario(bActualizar);
        bActualizar.setPreferredSize(new Dimension(300, 45));
        bActualizar.setAlignmentX(Component.CENTER_ALIGNMENT);


        panelResultado.add(headerCard);
        panelResultado.add(lId);
        panelResultado.add(Box.createVerticalStrut(10));
        panelResultado.add(panelInfoLibro);
        panelResultado.add(lCambiar);
        panelResultado.add(panelEstados);
        panelResultado.add(Box.createVerticalStrut(20));
        panelResultado.add(scrollMotivo);
        panelResultado.add(Box.createVerticalStrut(20));
        panelResultado.add(bActualizar);

        detalles.add(tituloRe);
        detalles.add(Box.createVerticalStrut(30));
        detalles.add(panelBusqueda);
        detalles.add(Box.createVerticalStrut(30));
        detalles.add(panelResultado);
        detalles.add(Box.createVerticalGlue());

        miscroll = new JScrollPane(detalles);
        miscroll.setBorder(null);
        miscroll.getVerticalScrollBar().setUnitIncrement(16);

        contenedor.add(datos, BorderLayout.NORTH);
        contenedor.add(panelIz, BorderLayout.WEST);
        contenedor.add(miscroll, BorderLayout.CENTER);

        setSize(1366, 868);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void estilizarBotonPrimario(JButton btn) {
        btn.setBackground(new Color(101, 58, 30));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
