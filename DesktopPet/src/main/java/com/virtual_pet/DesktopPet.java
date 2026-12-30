package com.virtual_pet;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class DesktopPet {
    static final int IMAGE_SIZE = 96;
    static int direction = 1;
    static PetState currentState = PetState.IDLE;

    public static void main(String[] args) {

        // Create a new frame
        JFrame window = new JFrame("Desktop Pet"); // Name
        window.setSize(IMAGE_SIZE, IMAGE_SIZE); // Size

        // When this window closes, terminate the entire Java application
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Removes the top bar
        window.setUndecorated(true);

        // Set transparent
        Color transparent = new Color(0, 0, 0, 0);
        window.setBackground(transparent);

        // Creates a buffered image
        BufferedImage[] idleFrames = new BufferedImage[3];

        try {
            idleFrames[0] = ImageIO.read(DesktopPet.class.getResourceAsStream("/sprites/Idle/1.png"));
            idleFrames[1] = ImageIO.read(DesktopPet.class.getResourceAsStream("/sprites/Idle/2.png"));
            idleFrames[2] = ImageIO.read(DesktopPet.class.getResourceAsStream("/sprites/Idle/3.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // Initial screen size and placement
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - IMAGE_SIZE) / 2;
        int y = (screenSize.height - IMAGE_SIZE - 40);
        window.setLocation(x, y);

        // Sends to the panel in the frame
        PetPanel panel = new PetPanel(idleFrames);
        window.add(panel);

        window.setAlwaysOnTop(true);
        window.setVisible(true);

        // Moving
        Timer movement = new Timer(50, (n -> {
            if (currentState == PetState.WALKING) {
                if ((window.getX() <= 0 && direction < 0) || (window.getX() >= screenSize.width - (IMAGE_SIZE) && direction > 0)) {
                    direction *= -1;
                }
                window.setLocation(window.getX() + direction, window.getY());
            }
        }));
        movement.start();

        // Animation
        Timer animation = new Timer(250, (n -> panel.nextFrame()));
        animation.start();

        // Behaviour
        Timer behaviour = new Timer(3000, (n -> {
            if (currentState == PetState.IDLE) {
                currentState = PetState.WALKING;
            } else {
                currentState = PetState.IDLE;
            }
        }));
        behaviour.start();
    }
}