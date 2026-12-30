package com.virtual_pet;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class PetPanel extends JPanel {
    private BufferedImage[] image;
    private int currentFrame= 0;

    public PetPanel(BufferedImage[] image) {
        this.image = image;
        setOpaque(false);
    }

    public void nextFrame(){
        currentFrame = (currentFrame + 1) % image.length;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        graphics.drawImage(image[currentFrame], 0, 0, 96, 96, null);
    }
}
