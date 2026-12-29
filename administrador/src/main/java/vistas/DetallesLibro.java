package vistas;

import java.awt.*;
import java.io.File;
import java.net.URL;
import javax.swing.*;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import modelo.MaterialBibliografico;
import modelo.PrestamoDao;


public class DetallesLibro extends JDialog {

    private MaterialBibliografico libro;
    private JFrame parent;
    private JPanel main;

    // Callback para refrescar el catálogo
    public interface AlTerminarPrestamo {
        void onExito();
    }
    private AlTerminarPrestamo callback;

    public DetallesLibro(JFrame parent, MaterialBibliografico libro, AlTerminarPrestamo callback) {
        super(parent, true); // Modal para evitar errores de foco
        this.parent = parent;
        this.libro = libro;
        this.callback = callback;

        setSize(800, 600);
        setLayout(new BorderLayout());

        main = new JPanel(new BorderLayout());
        main.setBackground(Color.WHITE);
        add(main);

        panelImagen();
        panelDetalles();

        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    private void panelImagen() {
        String ruta = libro.getImagen_url();
        JLabel imagenLabel = new JLabel();
        imagenLabel.setPreferredSize(new Dimension(380, 600));
        imagenLabel.setOpaque(true);
        imagenLabel.setBackground(Color.WHITE);
        imagenLabel.setHorizontalAlignment(JLabel.CENTER);

        ImageIcon icon;
        if (ruta != null && !ruta.isEmpty()) {
            File archivo = new File(ruta);
            if (archivo.exists()) {
                Image img = new ImageIcon(ruta).getImage();
                icon = escalarImagenDetalle(img);
            } else {
                String rutaRecurso = ruta.startsWith("/") ? ruta : "/" + ruta;
                URL url = getClass().getResource(rutaRecurso);
                if (url != null) {
                    Image img = new ImageIcon(url).getImage();
                    icon = escalarImagenDetalle(img);
                } else {
                    icon = cargarImagenPorDefecto();
                }
            }
        } else {
            icon = cargarImagenPorDefecto();
        }

        imagenLabel.setIcon(icon);
        main.add(imagenLabel, BorderLayout.WEST);
    }

    private ImageIcon escalarImagenDetalle(Image img) {
        Image scaled = img.getScaledInstance(300, 480, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private void panelDetalles() {
        JPanel panelDetalles = new JPanel();
        panelDetalles.setLayout(new BoxLayout(panelDetalles, BoxLayout.Y_AXIS));
        panelDetalles.setBackground(Color.WHITE);
        panelDetalles.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel tituloLabel = new JLabel("DETALLES DEL LIBRO");
        tituloLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        panelDetalles.add(tituloLabel);
        panelDetalles.add(Box.createVerticalStrut(20));

        panelDetalles.add(crearLabel("TITULO: " + libro.getTitulo()));
        panelDetalles.add(crearLabel("AUTOR: " + libro.getAutor()));
        panelDetalles.add(crearLabel("ISBN: " + libro.getIsbn()));
        panelDetalles.add(crearLabel("EDITORIAL: " + libro.getEditorial()));
        panelDetalles.add(crearLabel("AÑO: " + libro.getAnioPublicacion()));
        panelDetalles.add(crearLabel("DEWEY: " + (libro.getDewey() != null ? libro.getDewey() : "N/A")));
        
        // CORREGIDO: Usando getEstado_fisico() de tu clase
        JLabel lblEstado = crearLabel("ESTADO: " + libro.getEstado_fisico());
        panelDetalles.add(lblEstado);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        botones.setBackground(Color.WHITE);

        JButton solicitarPrestamo = new JButton("SOLICITAR PRESTAMO");
        solicitarPrestamo.setBackground(new Color(51, 122, 183));
        solicitarPrestamo.setForeground(Color.WHITE);
        solicitarPrestamo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        solicitarPrestamo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // CORREGIDO: Lógica según getEstado_fisico()
        if (!"disponible".equalsIgnoreCase(libro.getEstado_fisico())) {
            solicitarPrestamo.setEnabled(false);
            solicitarPrestamo.setText("NO DISPONIBLE");
            solicitarPrestamo.setBackground(Color.GRAY);
        }

        solicitarPrestamo.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "¿Confirmas el préstamo de " + libro.getTitulo() + "?", 
                "Confirmación", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                PrestamoDao prestamoDao = new PrestamoDao();
                
                // CORREGIDO: Llamando a getMaterial_bibliografico_id()
                // Se asume Usuario ID: 3 y Bibliotecario ID: 2 por tu base de datos
                boolean exito = prestamoDao.registrarPrestamo(libro.getMaterial_bibliografico_id(), 3, 2);

                if (exito) {
                    JOptionPane.showMessageDialog(this, "Préstamo registrado con éxito.");
                    if (callback != null) callback.onExito(); 
                    dispose(); 
                } else {
                    JOptionPane.showMessageDialog(this, "Error al registrar el préstamo.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        botones.add(solicitarPrestamo);
        panelDetalles.add(Box.createVerticalStrut(30));
        panelDetalles.add(botones);

        main.add(panelDetalles, BorderLayout.CENTER);
    }

    private ImageIcon cargarImagenPorDefecto() {

    java.net.URL url = getClass().getResource("/Libros/porDefecto.png");

    if (url != null) {
        Image img = new ImageIcon(url).getImage();
        return escalarImagenDetalle(img);
    }

    System.out.println("❌ No se encontró la imagen por defecto en /Libros/porDefecto.png");

    return new ImageIcon();
}

    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        return label;
    }
}