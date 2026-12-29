package vistas;

    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
     */

    import java.awt.*;
import javax.swing.*;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import javax.swing.border.EmptyBorder;
import controller.UsuarioControlador;

public class Vista extends JFrame {

    private JPanel panelCentral, panelMain, pantallaCompleta, panelNorte,
            panelImagen, panelCampos, panelBotonIniciarSesion, panelSur;
    private JPanel panelImagenTexto, campoNumeroDocumento, campoClave,
            panelTitulo, panelSubtitulo;
    private JLabel textoIniciarSesion, tituloNumeroDocumento, campoClaveTexto, panelSurTexto;
    private JButton iniciarSesion;
    private JTextField numeroDocumento;
    private JPasswordField campoClaveEscribir;

    private static final Color CAFE_OSCURO = new Color(101, 58, 30);
    private static final Color CAFE_MEDIO = new Color(222, 170, 110);
    private static final Color BEIGE_FONDO = new Color(0xD9C7B8);
    private static final Color CAFE_TEXTO = new Color(0x401F13);
    private static final Color BLANCO_PANEL = new Color(255, 252, 248);

    public Vista() {
        this.fondoInicio();
        this.pantallaCompleta();
        this.panelMain();
        this.panelCentral();
        this.panelNorte();
        this.panelImagen();
        this.panelImagenTexto();
        this.panelTitulo();
        this.panelSubtitulo();
        this.panelCampos();
        this.textoIniciarSesion();
        this.campoNumeroDocumento();
        this.tituloNumeroDocumento();
        this.numeroDocumento();
        this.campoClave();
        this.campoClaveTexto();
        this.campoClaveEscribir();
        this.panelBotonIniciarSesion();
        this.iniciarSesion();
        this.panelSur();
        this.panelSurTexto();
        this.mostrar();

        new UsuarioControlador(this);
    }

    private void fondoInicio() {
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setLayout(new BorderLayout());
    }

    private void pantallaCompleta() {
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        pantallaCompleta = new JPanel();
        pantallaCompleta.setLayout(new GridBagLayout());
        pantallaCompleta.setBackground(BEIGE_FONDO);
        this.add(pantallaCompleta);
    }

    private void panelMain() {
        panelMain = new JPanel(new GridBagLayout());
        panelMain.setBackground(BEIGE_FONDO);
        this.add(panelMain, BorderLayout.CENTER);
    }

    private void panelCentral() {
        panelCentral = new JPanel(new BorderLayout(0, 20));
        panelCentral.setBackground(BEIGE_FONDO);
        panelCentral.setPreferredSize(new Dimension(500, 520));

        panelMain.add(panelCentral, new GridBagConstraints());
    }

    private void panelNorte() {
        panelNorte = new JPanel(new FlowLayout());
        panelNorte.setBackground(BLANCO_PANEL);
        panelNorte.setPreferredSize(new Dimension(500, 420));
        panelCentral.add(panelNorte, BorderLayout.NORTH);
    }

    private void panelImagen() {
        panelImagen = new JPanel(new BorderLayout());
        panelImagen.setBackground(CAFE_OSCURO);
        panelImagen.setPreferredSize(new Dimension(500, 70));
        panelNorte.add(panelImagen);
    }

    private void panelImagenTexto() {
        panelImagenTexto = new JPanel(new BorderLayout());
        panelImagenTexto.setBackground(CAFE_OSCURO);
        panelImagenTexto.setPreferredSize(new Dimension(390, 70));
        panelImagen.add(panelImagenTexto, BorderLayout.CENTER);
    }

    private void panelTitulo() {
        panelTitulo = new JPanel(new GridBagLayout());
        panelTitulo.setBackground(CAFE_OSCURO);
        panelTitulo.setPreferredSize(new Dimension(390, 35));
        JLabel textoTitulo = new JLabel("Biblioteca Seminarista");
        textoTitulo.setForeground(CAFE_MEDIO);
        panelTitulo.add(textoTitulo);
        panelImagenTexto.add(panelTitulo, BorderLayout.NORTH);
    }

    private void panelSubtitulo() {
        panelSubtitulo = new JPanel();
        panelSubtitulo.setBackground(CAFE_OSCURO);
        panelSubtitulo.setPreferredSize(new Dimension(390, 35));
        JLabel subtitulo = new JLabel("Accede a un catálogo de más de 40000 ejemplares.");
        subtitulo.setForeground(new Color(255, 235, 200)); // crema suave
        panelSubtitulo.add(subtitulo);
        panelImagenTexto.add(panelSubtitulo, BorderLayout.SOUTH);
    }

    private void panelCampos() {
        panelCampos = new JPanel(new BorderLayout());
        panelCampos.setBackground(BLANCO_PANEL);
        panelCampos.setPreferredSize(new Dimension(500, 230));
        panelNorte.add(panelCampos);
    }

    private void textoIniciarSesion() {
        textoIniciarSesion = new JLabel("Iniciar Sesión");
        textoIniciarSesion.setHorizontalAlignment(JLabel.CENTER);
        textoIniciarSesion.setOpaque(true);
        textoIniciarSesion.setBackground(BLANCO_PANEL);
        textoIniciarSesion.setForeground(CAFE_TEXTO);
        textoIniciarSesion.setPreferredSize(new Dimension(170, 28));
        textoIniciarSesion.setBorder(BorderFactory.createEmptyBorder(8, 0, 4, 0));
        panelCampos.add(textoIniciarSesion, BorderLayout.NORTH);
    }

    private void campoNumeroDocumento() {
        campoNumeroDocumento = new JPanel(new BorderLayout());
        campoNumeroDocumento.setBackground(BLANCO_PANEL);
        campoNumeroDocumento.setPreferredSize(new Dimension(170, 100));
        panelCampos.add(campoNumeroDocumento, BorderLayout.CENTER);
    }

    private void tituloNumeroDocumento() {
        tituloNumeroDocumento = new JLabel("Número de Documento");
        tituloNumeroDocumento.setForeground(CAFE_TEXTO);
        tituloNumeroDocumento.setPreferredSize(new Dimension(170, 22));
        tituloNumeroDocumento.setBorder(BorderFactory.createEmptyBorder(5, 10, 3, 10));
        campoNumeroDocumento.add(tituloNumeroDocumento, BorderLayout.NORTH);
    }

    private void numeroDocumento() {
        numeroDocumento = new JTextField(40);
        numeroDocumento.setPreferredSize(new Dimension(0, 40));
        numeroDocumento.setBackground(new Color(245, 238, 228));
        numeroDocumento.setForeground(CAFE_TEXTO);
        numeroDocumento.setCaretColor(CAFE_OSCURO);
        JPanel contenedor = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 8));
        contenedor.setOpaque(false);
        contenedor.add(numeroDocumento);
        campoNumeroDocumento.add(contenedor, BorderLayout.CENTER);
    }

    private void campoClave() {
        campoClave = new JPanel(new BorderLayout());
        campoClave.setBackground(BLANCO_PANEL);
        campoClave.setPreferredSize(new Dimension(170, 100));
        panelCampos.add(campoClave, BorderLayout.SOUTH);
    }

    private void campoClaveTexto() {
        campoClaveTexto = new JLabel("Contraseña");
        campoClaveTexto.setForeground(CAFE_TEXTO);
        campoClaveTexto.setPreferredSize(new Dimension(170, 22));
        campoClaveTexto.setBorder(BorderFactory.createEmptyBorder(5, 10, 3, 10));
        campoClaveTexto.setOpaque(true);
        campoClaveTexto.setBackground(BLANCO_PANEL);
        campoClave.add(campoClaveTexto, BorderLayout.NORTH);
    }

    private void campoClaveEscribir() {
        campoClaveEscribir = new JPasswordField(40);
        campoClaveEscribir.setPreferredSize(new Dimension(0, 40));
        campoClaveEscribir.setBackground(new Color(245, 238, 228));
        campoClaveEscribir.setForeground(CAFE_TEXTO);
        campoClaveEscribir.setCaretColor(CAFE_OSCURO);
        JPanel contenedor2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 8));
        contenedor2.setOpaque(false);
        contenedor2.add(campoClaveEscribir);
        campoClave.add(contenedor2, BorderLayout.CENTER);
    }

    private void panelBotonIniciarSesion() {
        panelBotonIniciarSesion = new JPanel(new GridBagLayout());
        panelBotonIniciarSesion.setBackground(BLANCO_PANEL);
        panelBotonIniciarSesion.setPreferredSize(new Dimension(500, 80));
        panelNorte.add(panelBotonIniciarSesion);
    }

    private void iniciarSesion() {
        iniciarSesion = new JButton("Iniciar Sesión");
        iniciarSesion.setPreferredSize(new Dimension(220, 42));
        iniciarSesion.setBackground(CAFE_OSCURO);
        iniciarSesion.setForeground(Color.WHITE);
        iniciarSesion.setFocusPainted(false);
        iniciarSesion.setBorderPainted(false);
        iniciarSesion.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panelBotonIniciarSesion.add(iniciarSesion);
    }

    private void panelSur() {
        panelSur = new JPanel();
        panelSur.setBackground(BEIGE_FONDO);
        panelSur.setPreferredSize(new Dimension(500, 80));
        panelCentral.add(panelSur);
    }

    private void panelSurTexto() {
        panelSurTexto = new JLabel(
                "<html><div style='text-align:center;'>"
                + "¿No tienes una cuenta?<br>"
                + "Preséntate físicamente en la Biblioteca Seminarista<br>"
                + "para solicitar la creación de una cuenta"
                + "</div></html>"
        );
        panelSurTexto.setHorizontalAlignment(SwingConstants.CENTER);
        panelSurTexto.setForeground(CAFE_TEXTO);       // ← café oscuro
        panelSurTexto.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
        panelSur.add(panelSurTexto);
    }

    public String getDocumento() {
        return numeroDocumento.getText();
    }

    public String getClave() {
        return new String(campoClaveEscribir.getPassword());
    }

    public JButton getBtnLogin() {
        return iniciarSesion;
    }

    public void mostrar() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
