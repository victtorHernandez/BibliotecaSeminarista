
import controller.MaterialBibliograficoController;
import vistas.Vista;
import vistas.PanelNavbar;
import controller.UsuarioControlador;
import java.awt.BorderLayout;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import modelo.Conexion;
import vistas.MenuPrincipalVista;
import modelo.MaterialBibliograficoDao;
import java.util.List;
import javax.swing.JFrame;
import modelo.Dewey;
import modelo.MaterialBibliografico;
import vistas.ConfirmacionPrestamo;
import vistas.DetallesLibro;
import vistas.PanelLibros;
import vistas.PanelMenu;
import vistas.MenuPrincipalVista;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template


/**/


public class usandoInicioSesion {

    public static void main(String[] args) {
 
        Vista vistaSeminarista = new Vista();

        
 
        vistaSeminarista.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        vistaSeminarista.setLocationRelativeTo(null);
        vistaSeminarista.setVisible(true);

            
    }

}