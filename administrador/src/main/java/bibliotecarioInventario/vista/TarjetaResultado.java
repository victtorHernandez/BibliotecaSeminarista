/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bibliotecarioInventario.vista;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class TarjetaResultado extends JPanel {

    public JButton btnActualizar, btnEliminar, btnSeleccionarImagen;
    public JTextField txtTitulo, txtAutor, txtEditorial, txtAnio, txtIsbn, txtCodigo, txtImagenUrl;
    private JLabel lblFoto;

    public TarjetaResultado(String titulo, String autor, String editorial, String año, String isbn, String codigo, String urlImagen) {

        setLayout(null);
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(450, 800));
        setBorder(BorderFactory.createLineBorder(new Color(0xAAAAAA), 1));

        JLabel lblHeader = new JLabel("Detalles del Material", SwingConstants.CENTER);
        lblHeader.setBounds(0, 10, 450, 30);
        add(lblHeader);

        lblFoto = new JLabel("Sin imagen", SwingConstants.CENTER);
        lblFoto.setBounds(125, 50, 200, 200);
        lblFoto.setBorder(BorderFactory.createLineBorder(new Color(0xDEAA6E), 2));
        add(lblFoto);

        btnSeleccionarImagen = new JButton("Cambiar Imagen");
        btnSeleccionarImagen.setBounds(150, 260, 150, 25);
        btnSeleccionarImagen.setEnabled(false);
        estiloBotonTarjeta(btnSeleccionarImagen, Color.WHITE);
        add(btnSeleccionarImagen);

        txtImagenUrl = new JTextField(urlImagen);
        txtImagenUrl.setVisible(false);
        add(txtImagenUrl);

        crearEtiqueta("Código de Ejemplar", 310);
        txtCodigo = crearCampo(codigo, 335);
        add(txtCodigo);

        crearEtiqueta("Título", 375);
        txtTitulo = crearCampo(titulo, 400);
        add(txtTitulo);

        crearEtiqueta("Autor", 440);
        txtAutor = crearCampo(autor, 465);
        add(txtAutor);

        crearEtiqueta("Editorial", 505);
        txtEditorial = crearCampo(editorial, 530);
        add(txtEditorial);

        crearEtiqueta("Año de Publicación", 570);
        txtAnio = crearCampo(año, 595);
        add(txtAnio);

        crearEtiqueta("ISBN", 635);
        txtIsbn = crearCampo(isbn, 660);
        add(txtIsbn);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(125, 710, 200, 35);
        estiloBotonTarjeta(btnActualizar, new Color(0xDEAA6E));
        add(btnActualizar);

        btnEliminar = new JButton("Eliminar Registro");
        btnEliminar.setBounds(125, 755, 200, 30);
        estiloBotonTarjeta(btnEliminar, new Color(0xFFCCCC));
        add(btnEliminar);

        actualizarVistaPrevia(urlImagen);
    }

    public void actualizarVistaPrevia(String ruta) {

        try {

            if (ruta == null || ruta.trim().isEmpty()) {
                mostrarSinImagen("Sin imagen");
                return;
            }

            File archivo = new File(ruta);

            if (!archivo.exists()) {
                mostrarSinImagen("No encontrada");
                return;
            }

            ImageIcon icon = new ImageIcon(ruta);
            Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);

            lblFoto.setIcon(new ImageIcon(img));
            lblFoto.setText("");

        } catch (Exception e) {
            mostrarSinImagen("Error");
        }
    }

    private void mostrarSinImagen(String mensaje) {
        lblFoto.setIcon(null);
        lblFoto.setText(mensaje);
    }

    private void crearEtiqueta(String texto, int y) {
        JLabel lbl = new JLabel(texto);
        lbl.setBounds(50, y, 350, 20);
        add(lbl);
    }

    private JTextField crearCampo(String valor, int y) {
        JTextField txt = new JTextField(valor);
        txt.setBounds(50, y, 350, 30);
        txt.setEditable(false);
        txt.setBorder(BorderFactory.createLineBorder(new Color(0xDEAA6E)));
        return txt;
    }

    private void estiloBotonTarjeta(JButton btn, Color fondo) {
        btn.setBackground(fondo);
        btn.setForeground(new Color(0x401F13));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(0xDEAA6E)));
    }
}
