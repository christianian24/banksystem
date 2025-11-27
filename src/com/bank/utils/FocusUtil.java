package com.bank.utils;

import javax.swing.*;
import java.awt.*;

public class FocusUtil {

    /**
     * Recursively removes focus painting (blue highlight) from all components in a container.
     */
    public static void removeFocusHighlight(Container container) {
        for (Component comp : container.getComponents()) {

            if (comp instanceof JButton) {
                JButton button = (JButton) comp;
                button.setFocusPainted(false);
                button.setBorderPainted(button.getBorder() != null); // safe, button has getBorder()
            } else if (comp instanceof JCheckBox) {
                ((JCheckBox) comp).setFocusPainted(false);
            } else if (comp instanceof JRadioButton) {
                ((JRadioButton) comp).setFocusPainted(false);
            } else if (comp instanceof JTextField || comp instanceof JPasswordField) {
                JComponent jc = (JComponent) comp; // cast to JComponent
                if (jc.getBorder() instanceof javax.swing.border.LineBorder) {
                    // keep existing line border
                } else {
                    jc.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5)); // remove default focus border
                }
            }

            // Recursively apply to child containers
            if (comp instanceof Container) {
                removeFocusHighlight((Container) comp);
            }
        }
    }
}
