/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioInventario.vista;

/**
 *
 * @author USUARIO
 */
import bibliotecario.main.MenuLateral;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.border.EmptyBorder;

public class VistaGestion extends JFrame {

    public MenuLateral panelIz;
    private JPanel datos, detalles;
    private Container contenedor;

    public JLabel tituloSeccion, lblLupa;
    public JTextField txtBuscar;
    public JButton btnBuscar, btnVolver;
    public JScrollPane miscroll;

    public void actualizarBTN(JButton botonesPanel) {
        botonesPanel.setBackground(new Color(0xDEAA6E));
        botonesPanel.setForeground(new Color(0x401F13));
        botonesPanel.setFocusPainted(false);
        botonesPanel.setBorder(BorderFactory.createLineBorder(new Color(101, 58, 30), 1));
        botonesPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botonesPanel.setOpaque(true);
    }

    public TarjetaResultado agregarTarjeta(String t, String a, String ed, String añ, String is, String cod, String url) {

        for (Component comp : detalles.getComponents()) {
            if (comp instanceof TarjetaResultado) {
                detalles.remove(comp);
            }
        }

        TarjetaResultado tarjeta = new TarjetaResultado(t, a, ed, añ, is, cod, url);

        tarjeta.setBounds(115, 220, 500, 850);
        detalles.add(tarjeta);
        detalles.setPreferredSize(new Dimension(850, 1100));

        detalles.revalidate();
        detalles.repaint();
        return tarjeta;
    }

    public void removerTarjeta(TarjetaResultado tarjeta) {
        if (tarjeta != null) {
            detalles.remove(tarjeta);
            detalles.setPreferredSize(new Dimension(850, 700));
            detalles.revalidate();
            detalles.repaint();
        }
        txtBuscar.setText("");
    }

    public VistaGestion() {
        super("Biblioteca Seminarista - Inventario");
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());

        datos = new JPanel(new BorderLayout());
        datos.setBackground(new Color(101, 58, 30));
        datos.setPreferredSize(new Dimension(1366, 80));

        String rutaLogo = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\logo.png";
        ImageIcon logoIcon = new ImageIcon(new ImageIcon(rutaLogo).getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH));
        JLabel labelLogo = new JLabel(logoIcon);
        labelLogo.setBorder(new EmptyBorder(0, 20, 0, 0));

        String rutaSalir = "E:\\JoseFredy\\miniProyectoJava\\administrador\\src\\main\\java\\vista\\IMG\\salir.png";
        ImageIcon salirIcon = new ImageIcon(new ImageIcon(rutaSalir).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
        JLabel labelLogo2 = new JLabel(salirIcon);
        labelLogo2.setBorder(new EmptyBorder(0, 0, 0, 20));

        datos.add(labelLogo, BorderLayout.WEST);
        datos.add(labelLogo2, BorderLayout.EAST);

        panelIz = new MenuLateral();
        panelIz.actualizarEjemplar.setBackground(new Color(222, 170, 110));

        detalles = new JPanel(null);
        detalles.setBackground(new Color(0xD9C7B8));
        detalles.setPreferredSize(new Dimension(850, 700));

        tituloSeccion = new JLabel("Gestión de Inventario y Registros");
        tituloSeccion.setForeground(new Color(0x401F13));
        tituloSeccion.setBounds(40, 30, 500, 40);
        detalles.add(tituloSeccion);

        lblLupa = new JLabel("Buscar Material por Título o ID:");
        lblLupa.setForeground(new Color(0x401F13));
        lblLupa.setBounds(150, 100, 300, 30);
        detalles.add(lblLupa);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(150, 135, 400, 45);
        detalles.add(txtBuscar);

        btnBuscar = new JButton("BUSCAR");
        btnBuscar.setBounds(570, 135, 140, 45);
        actualizarBTN(btnBuscar);
        detalles.add(btnBuscar);

        btnVolver = new JButton("LIMPIAR");
        btnVolver.setBounds(630, 220, 120, 40);
        actualizarBTN(btnVolver);
        btnVolver.setBackground(new Color(0xC8B8A8)); 
        detalles.add(btnVolver);

        miscroll = new JScrollPane(detalles);
        miscroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        miscroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        miscroll.setBorder(null);

        contenedor.add(panelIz, BorderLayout.WEST);
        contenedor.add(datos, BorderLayout.NORTH);
        contenedor.add(miscroll, BorderLayout.CENTER);

        setSize(1366, 868);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
