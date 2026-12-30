package com.virtual_pet.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Panel to put in the window to display a frame of animation
 */
public class PetPanel extends JPanel {
    private final int imageSize;
    private BufferedImage currentImage;

    public PetPanel(BufferedImage currentImage, int imageSize) {
        this.currentImage = currentImage;
        this.imageSize = imageSize;
        setOpaque(false);
    }

    public void setCurrentImage(BufferedImage image) {
        currentImage = image;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        if (currentImage != null) {
            graphics.drawImage(currentImage, 0, 0, imageSize, imageSize, null);
        }
    }
}
