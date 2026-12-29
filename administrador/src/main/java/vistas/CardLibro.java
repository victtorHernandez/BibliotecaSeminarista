package vistas;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.net.URL;
import javax.swing.*;
import modelo.MaterialBibliografico;

public class CardLibro extends JPanel {

    private MaterialBibliografico libro;
    private JLabel lblPortada;

    public CardLibro(MaterialBibliografico libro) {
        this.libro = libro;
        construirUI();
    }

    private void construirUI() {

        // ===================== PANEL PRINCIPAL =====================
        this.setPreferredSize(new Dimension(230, 350));
        this.setBackground(Color.WHITE);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        // ===================== BADGE =====================
//        JLabel recomendado = new JLabel("Recomendado");
//        recomendado.setOpaque(true);
//        recomendado.setBackground(new Color(255, 236, 179));
//        recomendado.setForeground(new Color(120, 80, 0));
//        recomendado.setFont(new Font("Segoe UI", Font.BOLD, 12));
//        recomendado.setAlignmentX(Component.LEFT_ALIGNMENT);
//        recomendado.setMaximumSize(new Dimension(180, 20));
//        recomendado.setHorizontalAlignment(JLabel.CENTER);
//
//        this.add(recomendado);
//        this.add(Box.createVerticalStrut(5));

        // ===================== IMAGEN (LOGICA ROBUSTA DE LA 1RA CLASE) =====================
        ImageIcon iconFinal = obtenerImagen(libro.getImagen_url());

        lblPortada = new JLabel(iconFinal);
        lblPortada.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblPortada.setPreferredSize(new Dimension(190, 220));
        lblPortada.setOpaque(true);
        lblPortada.setBackground(Color.WHITE);

        this.add(lblPortada);
        this.add(Box.createVerticalStrut(8));

        // ===================== TITULO =====================
        JPanel titulo = new JPanel();
        titulo.setLayout(new BoxLayout(titulo, BoxLayout.Y_AXIS));
        titulo.setBackground(Color.WHITE);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        titulo.setMaximumSize(new Dimension(200, 60));

        JLabel title = new JLabel("Título");
        title.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        title.setForeground(new Color(150, 150, 150));

        JLabel nombreTitulo = new JLabel(libro.getTitulo());
        nombreTitulo.setFont(new Font("Segoe UI", Font.BOLD, 15));
        nombreTitulo.setForeground(new Color(30, 30, 30));
        nombreTitulo.setToolTipText(libro.getTitulo());

        titulo.add(title);
        titulo.add(nombreTitulo);

        this.add(titulo);
        this.add(Box.createVerticalStrut(5));

        // ===================== AUTOR =====================
        JPanel autor = new JPanel(new FlowLayout(FlowLayout.LEFT));
        autor.setMaximumSize(new Dimension(200, 30));
        autor.setBackground(Color.WHITE);

        JLabel autLabel = new JLabel("Autor:");
        autLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        autLabel.setForeground(new Color(150, 150, 150));

        JLabel nombreAutor = new JLabel(libro.getAutor());
        nombreAutor.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        nombreAutor.setForeground(new Color(80, 80, 80));

        autor.add(autLabel);
        autor.add(nombreAutor);

        this.add(autor);

        // ===================== CURSOR + EVENTOS =====================
        this.setCursor(new Cursor(Cursor.HAND_CURSOR));

        this.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(180, 180, 180), 2, true),
                        BorderFactory.createEmptyBorder(12, 12, 12, 12)
                ));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                        BorderFactory.createEmptyBorder(12, 12, 12, 12)
                ));
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(CardLibro.this);
                new DetallesLibro(frame, libro, null).setVisible(true);
            }
        });
    }

    // ===================== LÓGICA ROBUSTA (PRIMERA CLASE) =====================
    private ImageIcon obtenerImagen(String ruta) {

        if (ruta != null && !ruta.isEmpty()) {

            // 1. Intentar como archivo físico
            File archivo = new File(ruta);
            if (archivo.exists()) {
                Image img = new ImageIcon(ruta).getImage();
                return escalar(img);
            }

            // 2. Intentar como recurso del proyecto
            String rutaRecurso = ruta.startsWith("/") ? ruta : "/" + ruta;
            URL url = getClass().getResource(rutaRecurso);

            if (url != null) {
                Image img = new ImageIcon(url).getImage();
                return escalar(img);
            }
        }

        // 3. Fallback
        return cargarImagenPorDefecto();
    }

    private ImageIcon escalar(Image img) {
        Image scaled = img.getScaledInstance(190, 220, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private ImageIcon cargarImagenPorDefecto() {

    java.net.URL url = getClass().getResource("/Libros/porDefecto.png");

    if (url != null) {
        Image img = new ImageIcon(url).getImage();
        Image scaled = img.getScaledInstance(190, 220, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    System.out.println("No se encontró la imagen por defecto");
    return new ImageIcon();
}
}