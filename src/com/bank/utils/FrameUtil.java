package com.bank.utils;

import javax.swing.*;
import java.awt.*;

public class FrameUtil {

    /**
     * Sets the JFrame size to the given maximum width and height,
     * but not exceeding the screen size. Also centers the frame.
     */
    public static void setMaxSize(JFrame frame, int maxWidth, int maxHeight) {
        // Get screen size
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        // Calculate final width and height
        int width = Math.min(maxWidth, screenSize.width);
        int height = Math.min(maxHeight, screenSize.height);

        frame.setSize(width, height);
        frame.setLocationRelativeTo(null); // center on screen
    }
}
