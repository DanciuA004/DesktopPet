package com.virtual_pet.ui;

import javax.swing.*;
import java.awt.*;

/**
 * Sets up the window for the application
 */
public class PetWindow {
    private final int imageSize;
    private final Dimension screenSize;
    private final JFrame window;

    public PetWindow(int imageSize) {
        this.imageSize = imageSize;
        screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        // Creates a new frame
        window = new JFrame();
        window.setSize(imageSize, imageSize);

        // Removes the top bar
        window.setUndecorated(true);

        // Set transparent
        Color transparent = new Color(0, 0, 0, 0);
        window.setBackground(transparent);

        // Set icon image
        window.setIconImage(
                Toolkit.getDefaultToolkit().getImage(
                        getClass().getResource("/Icons/icon.png")
                )
        );

        // When this window closes, terminate the entire Java application
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Always on top
        window.setAlwaysOnTop(true);

        // Sets window to bottom middle
        positionWindow();
    }

    /**
     * Initial window position
     */
    private void positionWindow() {
        int x = (screenSize.width - imageSize) / 2;
        int y = (screenSize.height - imageSize);
        window.setLocation(x, y);
    }

    /**
     * Sets the panel into the window
     *
     * @param panel pet panel
     */
    public void setPetPanel(PetPanel panel) {
        window.setContentPane(panel);

    }

    public void showWindow() {
        window.setVisible(true);

    }

    public JFrame getWindow() {
        return window;

    }

    public Dimension getScreenSize() {
        return screenSize;

    }

    public int getWidth() {
        return window.getWidth();
    }

    public int getX() {
        return window.getX();

    }

    public void setX(int x) {
        window.setLocation(x, window.getY());

    }

    public int getY() {
        return window.getY();

    }

    public void setY(int y) {
        window.setLocation(window.getX(), y);

    }
}
