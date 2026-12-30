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
    private Timer movementTimer;
    private Timer directionTimer;
    private Timer behaviourTimer;
    private long behaviourStartTime;
    private int behaviourDuration;

    private final PetWindow window;
    private final PetPanel panel;

    private final AnimationController animationManager;
    private final MovementController movementController;
    private final BehaviourController behaviourController;

    private PetState currentState;

    public PetController() {
        // Creates the window
        window = new PetWindow(IMAGE_SIZE);

        // Create animation controller
        animationManager = new AnimationController();

        // Adds animations
        animationManager.addAnimation( // Idle
                PetState.IDLE,
                new Animation(SpriteLoader.loadAnimationFrames("/sprites/Idle/", 3),
                        250,
                        true));

        animationManager.addAnimation(
                PetState.WALKING,
                new Animation(SpriteLoader.loadAnimationFrames("/sprites/Walk/", 4),
                        250,
                        true)
        );

        currentState = PetState.IDLE;
        animationManager.setState(currentState);
        panel = new PetPanel(animationManager.getCurrentFrame(), IMAGE_SIZE);

        // Adds pane to the window
        window.setPetPanel(panel);

        // Sets up the movement and move timer
        movementController = new MovementController(window);
        movementTimer = new Timer(50, (event -> {
            if (currentState == PetState.WALKING) {
                movementController.move();
                panel.setFacingRight(movementController.getDirection() == 1);
            }
        }));

        // Sets up timer for animation and swaps the frame and sends the new one to the panel
        animationTimer = new Timer(50, (event -> {
            animationManager.update();
            panel.setCurrentImage(animationManager.getCurrentFrame());
        }));

        // Sets up behaviour timers
        behaviourController = new BehaviourController();
        behaviourDuration = behaviourController.chooseDuration();
        behaviourStartTime = System.currentTimeMillis();

        // Behavior timer to randomly change behavior
        behaviourTimer = new Timer(250, event -> {
            long elapsedTime = System.currentTimeMillis() - behaviourStartTime;

            if (elapsedTime >= behaviourDuration) {
                PetState nextState = behaviourController.chooseNextState();

                changeState(nextState);

                behaviourDuration = behaviourController.chooseDuration();
                behaviourStartTime = System.currentTimeMillis();
            }
        });

        directionTimer = new Timer(1000, event -> {
            if (currentState == PetState.WALKING) {
                if (behaviourController.shouldChangeDirection()) {
                    movementController.changeDirection();
                    panel.setFacingRight(movementController.getDirection() == 1);
                }
            }
        });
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
        movementTimer.start();
        behaviourTimer.start();
        directionTimer.start();
    }
}
