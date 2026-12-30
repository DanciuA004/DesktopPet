package com.virtual_pet.core;

import com.virtual_pet.animation.Animation;
import com.virtual_pet.animation.AnimationController;
import com.virtual_pet.animation.SpriteLoader;
import com.virtual_pet.movement.MovementController;
import com.virtual_pet.ui.PetPanel;
import com.virtual_pet.ui.PetWindow;

import javax.swing.*;

public class PetController {
    private static final int IMAGE_SIZE = 96;

    private Timer animationTimer;

    private final PetWindow window;
    private final PetPanel panel;

    private final AnimationController animationManager;
    private final MovementController movementController;

    private PetState currentState;

    public PetController() {
        // Creates the window
        window = new PetWindow(IMAGE_SIZE);

        // Sets up the idle animation to start and adds it to the pane
        animationManager = new AnimationController();
        animationManager.addAnimation(
                PetState.IDLE,
                new Animation(SpriteLoader.loadAnimationFrames("/sprites/Idle/", 3),
                        250,
                        true));

        currentState = PetState.IDLE;
        animationManager.setState(currentState);
        panel = new PetPanel(animationManager.getCurrentFrame(), IMAGE_SIZE);

        // Adds pane to the window
        window.setPetPanel(panel);

        movementController = new MovementController();

        // Sets up timer for animation and swaps the frame and sends the new one to the panel
        animationTimer = new Timer(50, (event -> {
            animationManager.update();
            panel.setCurrentImage(animationManager.getCurrentFrame());
        }));
    }

    private void changeState(PetState state) {
        if (state != currentState) {
            currentState = state;
            animationManager.setState(currentState);
        }
    }

    /**
     * Shows the window and starts the timers
     */
    public void start() {
        window.showWindow();
        animationTimer.start();
    }

}
