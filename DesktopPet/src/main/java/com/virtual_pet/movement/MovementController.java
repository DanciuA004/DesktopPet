package com.virtual_pet.movement;

import com.virtual_pet.ui.PetWindow;

public class MovementController {
    private final PetWindow window;
    private int direction;
    private int speed;

    public MovementController(PetWindow window) {
        this.window = window;
        direction = 1;
        speed = 1;
    }

    private void checkBoundaries() {
        if ((window.getX() <= 0 && direction < 0) || (window.getX() + window.getWidth() >= window.getScreenSize().width && direction > 0)) {
            direction *= -1;
        }
    }

    public void move() {
        checkBoundaries();

        int currentPosition = window.getX();
        int newPosition = currentPosition + (direction * speed);
        window.setX(newPosition);
    }

    public void changeDirection() {
        direction *= -1;

    }

    public int getDirection() {
        return direction;

    }
}
