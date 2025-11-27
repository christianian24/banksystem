package com.bank.utils;

import javax.swing.border.AbstractBorder;
import java.awt.*;

/**
 * Utility class to create a single-line border on any side of a Swing component.
 */
public class LineBorderUtil extends AbstractBorder {

    public enum Side {
        TOP, BOTTOM, LEFT, RIGHT
    }

    private final Color color;
    private final int thickness;
    private final Side side;

    public LineBorderUtil(Color color, int thickness, Side side) {
        this.color = color;
        this.thickness = thickness;
        this.side = side;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        g.setColor(color);
        switch (side) {
            case TOP -> g.fillRect(0, 0, width, thickness);
            case BOTTOM -> g.fillRect(0, height - thickness, width, thickness);
            case LEFT -> g.fillRect(0, 0, thickness, height);
            case RIGHT -> g.fillRect(width - thickness, 0, thickness, height);
        }
    }

    // Optional convenience method
    public static LineBorderUtil createTopBorder(Color color, int thickness) {
        return new LineBorderUtil(color, thickness, Side.TOP);
    }

    public static LineBorderUtil createBottomBorder(Color color, int thickness) {
        return new LineBorderUtil(color, thickness, Side.BOTTOM);
    }

    public static LineBorderUtil createLeftBorder(Color color, int thickness) {
        return new LineBorderUtil(color, thickness, Side.LEFT);
    }

    public static LineBorderUtil createRightBorder(Color color, int thickness) {
        return new LineBorderUtil(color, thickness, Side.RIGHT);
    }
}
