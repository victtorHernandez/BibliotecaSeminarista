package vistas;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import modelo.MaterialBibliografico;

public class PanelLibros extends JPanel {

    private static final Color BEIGE_FONDO = new Color(0xD9C7B8);

    public PanelLibros() {
        this.setLayout(new WrapLayout(FlowLayout.LEFT, 20, 20));
        this.setBackground(BEIGE_FONDO);
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    @Override
    public Dimension getPreferredSize() {
        if (getParent() != null) {
            return new Dimension(getParent().getWidth(), super.getPreferredSize().height);
        }
        return super.getPreferredSize();
    }

    public void mostrarLibros(List<MaterialBibliografico> libros) {
        this.removeAll();

        if (libros.isEmpty()) {
            JLabel vacio = new JLabel("No se encontraron resultados.");
            vacio.setForeground(new Color(0x401F13));
            vacio.setHorizontalAlignment(SwingConstants.CENTER);
            this.add(vacio);
        } else {
            for (MaterialBibliografico libro : libros) {
                this.add(new CardLibro(libro));
            }
        }

        this.revalidate();
        this.repaint();
    }
}
