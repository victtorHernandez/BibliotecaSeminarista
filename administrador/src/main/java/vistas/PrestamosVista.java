package vistas;

import controller.CategoriasController;
import controller.DeweyController;
import controller.PrestamosController;
import util.Sesion;

import java.awt.*;
import javax.swing.*;


public class PrestamosVista extends JFrame {

    private JTable tabla;

    private PanelNavbar panelNavbar;
    private PanelMenu panelMenu;

    private JPanel main;
    private JPanel panelAbajo;
    private JPanel panelPrestamos;

    public PrestamosVista() {

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        main = new JPanel(new BorderLayout());

        panelPrincipal();
        panelAbajo();
        panelPrestamos();

        add(main);

        visualizacionVista();

        int usuarioId = util.Sesion.getInstancia().getUsuarioId();
        PrestamosController controller = new PrestamosController(this, usuarioId);
        controller.cargarPrestamosUsuario();
    }

    private void panelPrincipal() {

        panelNavbar = new PanelNavbar();
        main.add(panelNavbar, BorderLayout.NORTH);

        new CategoriasController(panelNavbar).cargarCategorias();
        new DeweyController(panelNavbar).cargarDewey();
    }

    private void panelAbajo() {

        panelAbajo = new JPanel(new BorderLayout());
        panelAbajo.setBackground(Color.WHITE);

        panelMenu = new PanelMenu();
        panelAbajo.add(panelMenu, BorderLayout.WEST);

        main.add(panelAbajo, BorderLayout.CENTER);
    }

    private void panelPrestamos() {

        panelPrestamos = new JPanel();
        panelPrestamos.setBackground(Color.WHITE);
        panelPrestamos.setLayout(new BoxLayout(panelPrestamos, BoxLayout.Y_AXIS));
        panelPrestamos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel estados = new JPanel(new FlowLayout(FlowLayout.CENTER, 80, 20));
        estados.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        estados.setBackground(Color.WHITE);

        estados.add(panelEstado("PROCESO"));
        estados.add(panelEstado("ACTIVOS"));
        estados.add(panelEstado("ATRASADOS"));
        estados.add(panelEstado("DEVUELTOS"));

        panelPrestamos.add(estados);

        JPanel tituloListado = new JPanel(new FlowLayout(FlowLayout.CENTER));
        tituloListado.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        tituloListado.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Listado Histórico de Préstamos");
        titulo.setOpaque(true);
        titulo.setBackground(Color.LIGHT_GRAY);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        tituloListado.add(titulo);
        panelPrestamos.add(tituloListado);

        tabla = new JTable();
        tabla.setRowHeight(28);
        tabla.setFillsViewportHeight(true);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new Dimension(1000, 400));

        JPanel contenedorTabla = new JPanel(new BorderLayout());
        contenedorTabla.setBackground(Color.WHITE);
        contenedorTabla.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        contenedorTabla.add(scroll, BorderLayout.CENTER);

        panelPrestamos.add(contenedorTabla);

        panelAbajo.add(panelPrestamos, BorderLayout.CENTER);
    }

    private JPanel panelEstado(String titulo) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(160, 60));
        panel.setBackground(Color.LIGHT_GRAY);
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JLabel nombre = new JLabel(titulo, SwingConstants.CENTER);

        JLabel cantidad = new JLabel("0", SwingConstants.CENTER);
        cantidad.setForeground(new Color(184, 134, 11));

        panel.add(nombre, BorderLayout.NORTH);
        panel.add(cantidad, BorderLayout.CENTER);

        return panel;
    }

    public void mostrarTabla(javax.swing.table.DefaultTableModel model) {
        tabla.setModel(model);
    }

    private void visualizacionVista() {

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
