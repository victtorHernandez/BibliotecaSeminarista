/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registrodeUsuarios.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.border.EmptyBorder;

public class Vista extends JFrame {

    public Administrador.main.PanelIzquierdoAdmin panelIz;
    public JButton reportes, roles, usuario, gestionDecuentas, rolB, rolA, rolS, bvistaprevia;
    public JTextField tnombre, tapellido, tnumeroIdentificacion, tcorreoElectronico, tnombreGenerado, tcontraseñaGenerada;
    public JScrollPane miscroll;
    public DefaultTableModel modelo;
    private JPanel datos, detalles, botones;
    private Container contenedor;
    private JLabel jtitulo, jsubtitulo, nombrePanel, tituloRe, subregistro, info, tiInfo, jnombre,
            japellido, jnumeroIdentificacion, jcorreoElectronico, jnombreGenerado, jcontraseñaGenerada;

    public void actualizarBTN(JButton botonesPanel) {
        botonesPanel.setBackground(java.awt.Color.WHITE);
        botonesPanel.setForeground(new java.awt.Color(0x401F13));
        botonesPanel.setMaximumSize(new java.awt.Dimension(180, 35));
        botonesPanel.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        botonesPanel.setBorderPainted(false);
        botonesPanel.setFocusPainted(false);
        botonesPanel.setOpaque(true);
        botonesPanel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }

    public Vista() {
        super("Biblioteca Seminarista - Registro de Usuarios");
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());

        datos = new JPanel(new BorderLayout());
        datos.setBackground(new java.awt.Color(101, 58, 30));
        datos.setPreferredSize(new java.awt.Dimension(1366, 80));

        String rutaLogo = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\logo.png";
        ImageIcon logo = new ImageIcon(rutaLogo);
        Image imgLogo = logo.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
        JLabel labelLogo = new JLabel(new ImageIcon(imgLogo));
        labelLogo.setBorder(new EmptyBorder(0, 20, 0, 0));

        // Icono Salir Derecho
        String rutaSalir = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\salir.png";
        ImageIcon salir = new ImageIcon(rutaSalir);
        Image imgSalir = salir.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JLabel labelLogo2 = new JLabel(new ImageIcon(imgSalir));
        labelLogo2.setBorder(new EmptyBorder(0, 0, 0, 20));

        datos.add(labelLogo, BorderLayout.WEST);
        datos.add(labelLogo2, BorderLayout.EAST);

        panelIz = new Administrador.main.PanelIzquierdoAdmin();

        detalles = new JPanel();
        detalles.setLayout(new BoxLayout(detalles, BoxLayout.Y_AXIS));
        detalles.setBackground(new java.awt.Color(0xD9C7B8));
        detalles.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        tituloRe = new JLabel("Registro de nuevo usuario");
        subregistro = new JLabel("<html><center>Seleccione el tipo de usuario para determinar el rol y permisos.</center></html>");
        tituloRe.setAlignmentX(Component.CENTER_ALIGNMENT);
        subregistro.setAlignmentX(Component.CENTER_ALIGNMENT);

        botones = new JPanel(new GridLayout(1, 3, 20, 0));
        botones.setBackground(new java.awt.Color(0xD9C7B8));
        botones.setMaximumSize(new Dimension(800, 100));

        rolB = new JButton("Bibliotecario");
        rolA = new JButton("Administrador");
        rolS = new JButton("Seminarista");
        actualizarBTN(rolB);
        actualizarBTN(rolA);
        actualizarBTN(rolS);

        botones.add(rolB);
        botones.add(rolA);
        botones.add(rolS);

        tiInfo = new JLabel("Información Personal");
        tiInfo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel infoPanel = new JPanel(new GridLayout(4, 2, 10, 15));
        infoPanel.setBackground(new java.awt.Color(0xD9C7B8));
        infoPanel.setMaximumSize(new Dimension(700, 200));

        tnombre = new JTextField();
        tapellido = new JTextField();
        tnumeroIdentificacion = new JTextField();
        tcorreoElectronico = new JTextField();

        infoPanel.add(new JLabel("Nombre:"));
        infoPanel.add(tnombre);
        infoPanel.add(new JLabel("Apellido:"));
        infoPanel.add(tapellido);
        infoPanel.add(new JLabel("Documento:"));
        infoPanel.add(tnumeroIdentificacion);
        infoPanel.add(new JLabel("Correo:"));
        infoPanel.add(tcorreoElectronico);

        info = new JLabel("<html><center>El sistema generará automáticamente las credenciales seguras.</center></html>");
        info.setAlignmentX(Component.CENTER_ALIGNMENT);

        tnombreGenerado = new JTextField();
        tnombreGenerado.setEditable(false);
        tcontraseñaGenerada = new JTextField();
        tcontraseñaGenerada.setEditable(false);

        bvistaprevia = new JButton("registrar usuario");
        actualizarBTN(bvistaprevia);
        bvistaprevia.setBackground(new Color(101, 58, 30));
        bvistaprevia.setForeground(Color.WHITE);

        detalles.add(tituloRe);
        detalles.add(Box.createVerticalStrut(10));
        detalles.add(subregistro);
        detalles.add(Box.createVerticalStrut(20));
        detalles.add(botones);
        detalles.add(Box.createVerticalStrut(30));
        detalles.add(tiInfo);
        detalles.add(Box.createVerticalStrut(10));
        detalles.add(infoPanel);
        detalles.add(Box.createVerticalStrut(20));
        detalles.add(info);
        detalles.add(Box.createVerticalStrut(20));
        detalles.add(bvistaprevia);

        miscroll = new JScrollPane(detalles);
        miscroll.setBorder(null);

        contenedor.add(datos, BorderLayout.NORTH);
        contenedor.add(panelIz, BorderLayout.WEST);
        contenedor.add(miscroll, BorderLayout.CENTER);

        setSize(1366, 868);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
}
