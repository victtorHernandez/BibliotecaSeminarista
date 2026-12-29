/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package permisoParaRol.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;


/**
 *
 * @author USUARIO
 */
public class Vista extends JFrame {
    
    public Administrador.main.PanelIzquierdoAdmin panelIz;
    public JTextField tBusqueda;
    public JButton bBuscar, bMostrarTodos, bVolver, bCambiarEstado; 
    public JTable tablaUsuarios;
    public DefaultTableModel modeloTabla;

    public Vista() {
        super("Biblioteca Seminarista - Gestión de Usuarios");
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(210, 190, 170));


        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(101, 58, 30));
        panelSuperior.setPreferredSize(new Dimension(1366, 80));
        add(panelSuperior, BorderLayout.NORTH);


        panelIz = new Administrador.main.PanelIzquierdoAdmin();
        add(panelIz, BorderLayout.WEST);

        JPanel centro = new JPanel(null);
        centro.setOpaque(false);

        JLabel lbTitulo = new JLabel("Gestión de Usuarios y Roles");
        lbTitulo.setBounds(50, 30, 400, 30);
        centro.add(lbTitulo);

     
        tBusqueda = new JTextField();
        tBusqueda.setBounds(50, 70, 500, 40);
        centro.add(tBusqueda);

        bBuscar = new JButton("Buscar");
        estiloBoton(bBuscar, 570, 70, 120, 40);
        centro.add(bBuscar);

        // Configuracion de la Tabla
        String[] columnas = {"Usuario", "Correo electrónico", "Rol asignado", "Fecha", "Estado", "Documento"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            } // Celdas no editables 
        };
        
        tablaUsuarios = new JTable(modeloTabla);
        tablaUsuarios.setRowHeight(35);
        tablaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scroll = new JScrollPane(tablaUsuarios);
        scroll.setBounds(50, 130, 950, 400);
        centro.add(scroll);

    
        bCambiarEstado = new JButton("Alternar Estado (Activo/Inactivo)");
        estiloBoton(bCambiarEstado, 50, 550, 300, 45);
        bCambiarEstado.setBackground(new Color(140, 90, 50)); // Color más oscuro para resaltar accion
        bCambiarEstado.setForeground(Color.WHITE);
        centro.add(bCambiarEstado);

        bMostrarTodos = new JButton("Mostrar Todos");
        estiloBoton(bMostrarTodos, 370, 550, 180, 45);
        centro.add(bMostrarTodos);

        bVolver = new JButton("Volver"); 
        estiloBoton(bVolver, 570, 550, 150, 45);
        centro.add(bVolver);

        add(centro, BorderLayout.CENTER);

        // Ajustes finales de la ventana
        setSize(1366, 868);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void estiloBoton(JButton b, int x, int y, int w, int h) {
        b.setBounds(x, y, w, h);
        b.setBackground(new Color(220, 170, 110)); 
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createLineBorder(new Color(101, 58, 30), 1));
    }
}