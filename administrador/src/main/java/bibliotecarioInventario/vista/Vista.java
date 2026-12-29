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
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class Vista extends JFrame {

    public MenuLateral panelIz;
    private JPanel datos, detalles;
    private Container contenedor;

    public JLabel tituloRe, jimagen, labelPreviewPortada, labelPreviewContra;
    public JButton bcancelar, bregistrar, bimagencon, bimagenpor;

    public JTextField ttitulu, tautor, teditoria, tañoPublicacion, tnumeroEjem,
            tisbn, tareaTematica, tubicacionFisica;

    public JScrollPane miscroll;
    public JComboBox<String> comboCategorias, comboDewey;

    public Vista() {
        super("Biblioteca Seminarista - Registro de Ejemplares");
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());

        datos = new JPanel(new BorderLayout());
        datos.setBackground(new Color(101, 58, 30));
        datos.setPreferredSize(new Dimension(1366, 80));

        // Logo Izquierdo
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

        panelIz = new MenuLateral();
        panelIz.agregarEjemplar.setBackground(new Color(222, 170, 110));

        detalles = new JPanel();
        detalles.setLayout(new BoxLayout(detalles, BoxLayout.Y_AXIS));
        detalles.setBackground(new Color(0xD9C7B8));
        detalles.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        tituloRe = new JLabel("Sistema de Registro de Ejemplares Bibliográficos");
        tituloRe.setForeground(new Color(0x401F13));
        tituloRe.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel informacionInventario = new JPanel(new GridLayout(0, 2, 40, 15));
        informacionInventario.setOpaque(false);
        informacionInventario.setMaximumSize(new Dimension(1000, 450));

        ttitulu = new JTextField();
        tautor = new JTextField();
        teditoria = new JTextField();
        tañoPublicacion = new JTextField();
        tnumeroEjem = new JTextField();
        tisbn = new JTextField();
        tubicacionFisica = new JTextField();
        tareaTematica = new JTextField();
        tareaTematica.setEditable(false);
        tareaTematica.setBackground(new Color(0xC8B8A8));

        comboCategorias = new JComboBox<>(new String[]{"Seleccione Categoría"});
        comboDewey = new JComboBox<>(new String[]{"Seleccione Código Dewey"});

        agregarCampo(informacionInventario, "Título del Material:", ttitulu);
        agregarCampo(informacionInventario, "Autor(es):", tautor);
        agregarCampo(informacionInventario, "Editorial:", teditoria);
        agregarCampo(informacionInventario, "Año de Publicación:", tañoPublicacion);
        agregarCampo(informacionInventario, "Número de Ejemplares:", tnumeroEjem);
        agregarCampo(informacionInventario, "ISBN / ISSN:", tisbn);
        agregarCampo(informacionInventario, "Ubicación Física (Estante/Pasillo):", tubicacionFisica);
        agregarCampo(informacionInventario, "Área Temática (Auto-generado):", tareaTematica);

        informacionInventario.add(new JLabel("Código Dewey:"));
        informacionInventario.add(comboDewey);
        informacionInventario.add(new JLabel("Categoría del Material:"));
        informacionInventario.add(comboCategorias);

        jimagen = new JLabel("Documentación Visual del Ejemplar");
        jimagen.setForeground(new Color(0x401F13));
        jimagen.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel botonimg = new JPanel(new GridLayout(2, 2, 30, 15));
        botonimg.setOpaque(false);
        botonimg.setMaximumSize(new Dimension(1000, 350));

        bimagenpor = new JButton("<html><center>Seleccionar Portada<br><small>Formatos: JPG, PNG</small></center></html>");
        bimagencon = new JButton("<html><center>Seleccionar Contraportada<br><small>(Vista previa opcional)</small></center></html>");

        actualizarBTN(bimagenpor);
        actualizarBTN(bimagencon);
        bimagenpor.setBackground(Color.WHITE);
        bimagencon.setBackground(Color.WHITE);

        labelPreviewPortada = crearPreview();
        labelPreviewContra = crearPreview();

        botonimg.add(bimagenpor);
        botonimg.add(bimagencon);
        botonimg.add(labelPreviewPortada);
        botonimg.add(labelPreviewContra);

        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 40));
        panelAcciones.setOpaque(false);

        bcancelar = new JButton("Limpiar Formulario");
        bregistrar = new JButton("REGISTRAR EJEMPLAR");

        actualizarBTN(bcancelar);
        actualizarBTN(bregistrar);

        bregistrar.setBackground(new Color(101, 58, 30));
        bregistrar.setForeground(Color.WHITE);
        bregistrar.setPreferredSize(new Dimension(220, 45));

        bcancelar.setPreferredSize(new Dimension(180, 45));
        bcancelar.setBackground(new Color(180, 180, 180));

        panelAcciones.add(bcancelar);
        panelAcciones.add(bregistrar);

        detalles.add(tituloRe);
        detalles.add(Box.createVerticalStrut(30));
        detalles.add(informacionInventario);
        detalles.add(Box.createVerticalStrut(20));
        detalles.add(jimagen);
        detalles.add(botonimg);
        detalles.add(panelAcciones);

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

    private void agregarCampo(JPanel panel, String texto, JTextField campo) {
        JLabel label = new JLabel(texto);
        label.setForeground(new Color(0x401F13));
        campo.setPreferredSize(new Dimension(0, 30));
        panel.add(label);
        panel.add(campo);
    }

    private JLabel crearPreview() {
        JLabel label = new JLabel("Sin vista previa", SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(200, 140));
        label.setBorder(BorderFactory.createDashedBorder(Color.GRAY, 1, 5, 2, true));
        label.setOpaque(true);
        label.setBackground(new Color(255, 255, 255, 100));
        return label;
    }

    public void actualizarBTN(JButton btn) {
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createLineBorder(new Color(101, 58, 30), 1));
    }
}
