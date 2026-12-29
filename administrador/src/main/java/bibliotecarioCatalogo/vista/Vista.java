/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioCatalogo.vista;

/**
 *
 * @author USUARIO
 */
import bibliotecario.main.MenuLateral;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import java.awt.Image;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.border.EmptyBorder;

public class Vista extends JFrame {

 
    public MenuLateral panelIz;
    private JPanel datos, detalles;
    private Container contenedor;

    
    public JLabel tituloRe;
    public JComboBox<String> comboDewey, comboAutor, comboIsbn;
    public JButton bregistrar, bcancelar; 
    public JPanel gridLibros;
    public JScrollPane miscroll;

    public JTextField ttitulu, tautor, teditoria, tañoPublicacion, tnumeroEjem, tcodigoD, tisbn, tareaTematica, tubicacionFisica;

    public Vista() {
        super("Biblioteca Seminarista - Catálogo");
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
        JLabel labelSalir = new JLabel(new ImageIcon(imgSalir));
        labelSalir.setBorder(new EmptyBorder(0, 0, 0, 20));
        labelSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));

        datos.add(labelLogo, BorderLayout.WEST);
        datos.add(labelSalir, BorderLayout.EAST);

      
        panelIz = new MenuLateral();
        panelIz.catalogo.setBackground(new Color(222, 170, 110)); 


        detalles = new JPanel(new BorderLayout());
        detalles.setBackground(new Color(0xD9C7B8));

        // Panel Superior de Filtros
        JPanel panelNorteDetalles = new JPanel();
        panelNorteDetalles.setLayout(new BoxLayout(panelNorteDetalles, BoxLayout.Y_AXIS));
        panelNorteDetalles.setOpaque(false);
        panelNorteDetalles.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));

        tituloRe = new JLabel("Catálogo General de Materiales");
        tituloRe.setForeground(new Color(0x401F13));
        tituloRe.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Fila de ComboBox y Botones
        JPanel filaFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        filaFiltros.setOpaque(false);

        comboDewey = new JComboBox<>(new String[]{"Filtrar por Dewey"});
        comboAutor = new JComboBox<>(new String[]{"Filtrar por Autor"});
        comboIsbn = new JComboBox<>(new String[]{"Filtrar por ISBN"});


        Dimension dimCombo = new Dimension(180, 35);
        comboDewey.setPreferredSize(dimCombo);
        comboAutor.setPreferredSize(dimCombo);
        comboIsbn.setPreferredSize(dimCombo);

        bregistrar = new JButton("BUSCAR");
        bcancelar = new JButton("LIMPIAR");

        estilizarBotonAccion(bregistrar);
        estilizarBotonAccion(bcancelar);

        filaFiltros.add(comboDewey);
        filaFiltros.add(comboAutor);
        filaFiltros.add(comboIsbn);
        filaFiltros.add(bregistrar);
        filaFiltros.add(bcancelar);

        panelNorteDetalles.add(tituloRe);
        panelNorteDetalles.add(Box.createVerticalStrut(10));
        panelNorteDetalles.add(filaFiltros);

   
        gridLibros = new JPanel(new GridLayout(0, 4, 25, 25));
        gridLibros.setOpaque(false);
        gridLibros.setBorder(BorderFactory.createEmptyBorder(10, 40, 30, 40));

        JPanel panelPaginacion = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelPaginacion.setOpaque(false);
        panelPaginacion.setBorder(new EmptyBorder(10, 0, 20, 0));

        JButton btnPrev = new JButton("<");
        JButton btn1 = new JButton("1");
        JButton btn2 = new JButton("2");
        JButton btnNext = new JButton(">");

        panelPaginacion.add(btnPrev);
        panelPaginacion.add(btn1);
        panelPaginacion.add(btn2);
        panelPaginacion.add(btnNext);

        detalles.add(panelNorteDetalles, BorderLayout.NORTH);
        detalles.add(gridLibros, BorderLayout.CENTER);
        detalles.add(panelPaginacion, BorderLayout.SOUTH);

        miscroll = new JScrollPane(detalles);
        miscroll.setBorder(null);
        miscroll.getVerticalScrollBar().setUnitIncrement(16);

        contenedor.add(panelIz, BorderLayout.WEST);
        contenedor.add(datos, BorderLayout.NORTH);
        contenedor.add(miscroll, BorderLayout.CENTER);


        inicializarCamposOcultos();

        setSize(1366, 868);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void estilizarBotonAccion(JButton btn) {
        btn.setBackground(new Color(101, 58, 30));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setPreferredSize(new Dimension(110, 35));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void inicializarCamposOcultos() {
        ttitulu = new JTextField();
        tautor = new JTextField();
        teditoria = new JTextField();
        tañoPublicacion = new JTextField();
        tnumeroEjem = new JTextField();
        tcodigoD = new JTextField();
        tisbn = new JTextField();
        tareaTematica = new JTextField();
        tubicacionFisica = new JTextField();
    }
}
