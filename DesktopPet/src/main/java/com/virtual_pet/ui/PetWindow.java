package com.virtual_pet.ui;

import javax.swing.*;
import java.awt.*;

/**
 * Sets up the window for the application
 */
public class PetWindow {
    private static final int WINDOW_WIDTH = 220;
    private static final int WINDOW_HEIGHT = 180;
    private final JLayeredPane layeredPane;
    private final Dimension screenSize;
    private final JFrame window;

    public PetWindow() {
        screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        // Creates a new frame
        window = new JFrame();
        window.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);

        layeredPane = new JLayeredPane();
        layeredPane.setLayout(null);
        layeredPane.setOpaque(false);

        window.setContentPane(layeredPane);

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
        int x = (screenSize.width - window.getWidth()) / 2;
        int y = (screenSize.height - window.getHeight());
        window.setLocation(x, y);
    }

    /**
     * Sets the panel into the window
     *
     * @param panel pet panel
     */
    public void setPetPanel(PetPanel panel, int imageSize) {
        int x = (WINDOW_WIDTH - imageSize) / 2;
        int y = WINDOW_HEIGHT - imageSize;

        panel.setBounds(x, y, imageSize, imageSize);

        layeredPane.add(panel, JLayeredPane.DEFAULT_LAYER);

    }

    /**
     * Sets the stats into the panel over the dog
     *
     * @param statsPanel the stats element
     */
    public void setStatsPanel(PetStatsPanel statsPanel) {
        int panelWidth = 200;
        int panelHeight = 100;

        int x = (WINDOW_WIDTH - panelWidth) / 2;
        int y = 5;

        statsPanel.setBounds(x, y, panelWidth, panelHeight);
        statsPanel.setVisible(false);

        layeredPane.add(statsPanel, JLayeredPane.PALETTE_LAYER);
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
