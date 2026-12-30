package com.virtual_pet;

import javax.swing.*;
import java.awt.*;

public class DesktopPet {

    public static void main(String[] args) {

        // Create a new frame
        JFrame window = new JFrame("Desktop Pet"); // Name
        window.setSize(400, 300); // Size

        // When this window closes, terminate the entire Java application
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Removes the top bar
        window.setUndecorated(true);

        // Set transparent
        Color transparent = new Color(0, 0, 0, 0);
        window.setBackground(transparent);

        window.setAlwaysOnTop(true);
        window.setVisible(true);
    }
}