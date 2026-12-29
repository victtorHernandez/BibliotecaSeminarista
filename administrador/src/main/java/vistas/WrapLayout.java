package vistas;

import java.awt.*;

public class WrapLayout extends FlowLayout {

    public WrapLayout() {
        super();
    }

    public WrapLayout(int align) {
        super(align);
    }

    public WrapLayout(int align, int hgap, int vgap) {
        super(align, hgap, vgap);
    }

    @Override
    public Dimension preferredLayoutSize(Container target) {
        return layoutSize(target, true);
    }

    @Override
    public Dimension minimumLayoutSize(Container target) {
        Dimension minimum = layoutSize(target, false);
        minimum.width -= (getHgap() + 1);
        return minimum;
    }

    private Dimension layoutSize(Container target, boolean preferred) {

        synchronized (target.getTreeLock()) {

            int maxWidth = target.getWidth();
            if (maxWidth == 0) maxWidth = Integer.MAX_VALUE;

            int hgap = getHgap();
            int vgap = getVgap();

            int x = 0;
            int y = vgap;
            int rowHeight = 0;

            for (Component comp : target.getComponents()) {

                Dimension d = preferred ? comp.getPreferredSize() : comp.getMinimumSize();

                if (x + d.width > maxWidth) {
                    x = 0;
                    y += rowHeight + vgap;
                    rowHeight = 0;
                }

                if (x > 0) x += hgap;

                x += d.width;
                rowHeight = Math.max(rowHeight, d.height);
            }

            return new Dimension(maxWidth, y + rowHeight);
        }
    }
}