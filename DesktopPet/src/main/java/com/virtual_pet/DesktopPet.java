package com.virtual_pet;

import com.virtual_pet.core.PetController;

import javax.swing.*;

public class DesktopPet {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PetController controller = new PetController();
            controller.start();
        });
    }
}