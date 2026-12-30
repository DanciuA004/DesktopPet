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
    private boolean facingRight;

    public PetPanel(BufferedImage currentImage, int imageSize) {
        this.currentImage = currentImage;
        this.imageSize = imageSize;
        setOpaque(false);
    }

    public void setCurrentImage(BufferedImage image) {
        currentImage = image;
        repaint();
    }

    public void setFacingRight(boolean facingRight) {
        this.facingRight = facingRight;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        if (currentImage != null) {
            Graphics2D g2d = (Graphics2D) graphics.create();

            if (facingRight) {
                g2d.drawImage(currentImage,
                        imageSize, 0,
                        -imageSize, imageSize,
                        null);
            } else {
                g2d.drawImage(currentImage,
                        0, 0,
                        imageSize, imageSize,
                        null);
            }

            g2d.dispose();
        }
    }
}
