package vistas;


import controller.MaterialBibliograficoController;
import controller.CategoriasController;
import controller.DeweyController;
import controller.FiltroCategoriaController;
import controller.FiltroDeweyController;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class MenuPrincipalVista extends JFrame {

    private static MenuPrincipalVista instancia;

    private MaterialBibliograficoController materialController;
    private JPanel panelPrincipal;
    private PanelNavbar panelNavbar;
    private PanelMenu panelMenu;
    private PanelLibros panelLibros;

    private MenuPrincipalVista() {
        panelPrincipal();
        panelArriba();
        panelAbajo();
        visualizacionVista();
    }

    public static MenuPrincipalVista getInstancia() {
        if (instancia == null) {
            instancia = new MenuPrincipalVista();
        }
        return instancia;
    }

    private void panelPrincipal() {
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        panelPrincipal = new JPanel(new BorderLayout());
        add(panelPrincipal);
    }

    private void panelArriba() {
        panelNavbar = new PanelNavbar();
        panelPrincipal.add(panelNavbar, BorderLayout.NORTH);
        new CategoriasController(panelNavbar).cargarCategorias();
        new DeweyController(panelNavbar).cargarDewey();
    }

    private void panelAbajo() {

        JPanel panelAbajo = new JPanel(new BorderLayout());
        panelPrincipal.add(panelAbajo, BorderLayout.CENTER);

        panelMenu = new PanelMenu();
        panelAbajo.add(panelMenu, BorderLayout.WEST);

        panelLibros = new PanelLibros();

        materialController = new MaterialBibliograficoController(panelLibros);
        materialController.mostrarLibros();
        panelNavbar.setMaterialController(materialController);

        FiltroCategoriaController filtroController = new FiltroCategoriaController(panelLibros);
        panelNavbar.setController(filtroController);

        FiltroDeweyController deweyFiltro = new FiltroDeweyController(panelLibros);
        panelNavbar.setDeweyController(deweyFiltro);

        JScrollPane scroll = new JScrollPane(panelLibros);
        scroll.getVerticalScrollBar().setUnitIncrement(20);
        panelAbajo.add(scroll, BorderLayout.CENTER);
    }

    private void visualizacionVista() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
