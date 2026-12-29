package vistas;

import java.awt.*;
import javax.swing.*;

public class ConfirmacionPrestamo extends JDialog {

    public ConfirmacionPrestamo(JFrame parent) {

        super(parent, "Confirmación", true);

        setSize(500, 300);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel contenedor = new JPanel();
        contenedor.setLayout(new BoxLayout(contenedor, BoxLayout.Y_AXIS));
        contenedor.setBackground(Color.WHITE);

        // Imagen
        JLabel img = new JLabel(new ImageIcon(
                new ImageIcon(getClass().getResource(
                        "/Imagenes/InterfazPrincipal/libroLogo.png"
                )).getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH)
        ));
        img.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Mensaje
        JLabel mensaje = new JLabel(
                "<html><div style='text-align:center;'>"
                + "Préstamo realizado con éxito<br><br>"
                + "Acércate a la biblioteca con tu documento"
                + "</div></html>"
        );
        mensaje.setHorizontalAlignment(SwingConstants.CENTER);
        mensaje.setVerticalAlignment(SwingConstants.CENTER);
        mensaje.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Boton cerrar
        JButton cerrar = new JButton("VER MIS PRESTAMOS");
        cerrar.addActionListener(e -> {
            dispose();
            new PrestamosVista().setVisible(true);
        });
        cerrar.setAlignmentX(Component.CENTER_ALIGNMENT);

        contenedor.add(Box.createVerticalStrut(20));
        contenedor.add(img);
        contenedor.add(Box.createVerticalStrut(20));
        contenedor.add(mensaje);
        contenedor.add(Box.createVerticalStrut(20));
        contenedor.add(cerrar);

        add(contenedor, BorderLayout.CENTER);

        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }
}
