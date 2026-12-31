package com.virtual_pet.core;

import com.virtual_pet.animation.Animation;
import com.virtual_pet.animation.AnimationController;
import com.virtual_pet.animation.SpriteLoader;
import com.virtual_pet.movement.MovementController;
import com.virtual_pet.ui.PetPanel;
import com.virtual_pet.ui.PetStatsPanel;
import com.virtual_pet.ui.PetWindow;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PetController {
    private static final int IMAGE_SIZE = 96;

    // Timers and time trackers
    private Timer animationTimer;
    private Timer movementTimer;
    private Timer directionTimer;
    private Timer behaviourTimer;
    private long behaviourStartTime;
    private int behaviourDuration;
    private Timer statsTimer;
    private long lastHungerDecay;
    private long lastThirstDecay;
    private long lastHappinessDecay;
    private long lastEnergyDecay;

    // UI
    private final PetWindow window;
    private final PetPanel panel;
    private final PetStatsPanel statsPanel;

    // Controllers
    private final AnimationController animationManager;
    private final MovementController movementController;
    private final BehaviourController behaviourController;
    private final PetStats petStats;

    // State
    private PetState currentState;

    public PetController() {
        // Creates the window
        window = new PetWindow();

        // Create animation controller
        animationManager = new AnimationController();

        // Adds animations
        animationManager.addAnimation( // Idle
                PetState.IDLE, new Animation(SpriteLoader.loadAnimationFrames("/sprites/Idle/", 3), 250, true));

        animationManager.addAnimation(PetState.WALKING, new Animation(SpriteLoader.loadAnimationFrames("/sprites/Walk/", 4), 250, true));

        // Sets the current state, runs the animation and adds it to the panel
        currentState = PetState.IDLE;
        animationManager.setState(currentState);
        panel = new PetPanel(animationManager.getCurrentFrame(), IMAGE_SIZE);

        // Adds panel to the window
        window.setPetPanel(panel, IMAGE_SIZE);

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

        // Direction timer to randomly change direction
        directionTimer = new Timer(1000, event -> {
            if (currentState == PetState.WALKING) {
                if (behaviourController.shouldChangeDirection()) {
                    movementController.changeDirection();
                    panel.setFacingRight(movementController.getDirection() == 1);
                }
            }
        });

        // Sets up pets stats
        petStats = new PetStats();
        statsPanel = new PetStatsPanel();
        statsPanel.updateStats(petStats);
        window.setStatsPanel(statsPanel);

        // Stats decay over time
        long currentTime = System.currentTimeMillis();
        lastHungerDecay = currentTime;
        lastThirstDecay = currentTime;
        lastHappinessDecay = currentTime;
        lastEnergyDecay = currentTime;

        // Mouse hover event to show stats panel
        panel.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                statsPanel.setVisible(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                statsPanel.setVisible(false);
            }
        });

        // Create pet interaction menu
        JPopupMenu petMenu = new JPopupMenu();

        JMenuItem feedItem = new JMenuItem("Feed");
        feedItem.addActionListener(event -> {
            petStats.setHunger(petStats.getHunger() + 25);
            statsPanel.updateStats(petStats);
        });

        JMenuItem waterItem = new JMenuItem("Give water");
        waterItem.addActionListener(event -> {
            petStats.setThirst(petStats.getThirst() + 25);
            statsPanel.updateStats(petStats);
        });

        JMenuItem playItem = new JMenuItem("Play");
        playItem.addActionListener(event -> {
            petStats.setHappiness(petStats.getHappiness() + 25);
            petStats.setEnergy(petStats.getEnergy() - 10);
            statsPanel.updateStats(petStats);
        });

        // Add options to menu
        petMenu.add(feedItem);
        petMenu.add(waterItem);
        petMenu.add(playItem);

        // Attach menu to pet
        panel.setComponentPopupMenu(petMenu);

        statsTimer = new Timer(1000, event -> {
            long now = System.currentTimeMillis();

            if (now - lastHungerDecay >= 60000) {
                petStats.setHunger(petStats.getHunger() - 1);
                lastHungerDecay = now;
            }

            if (now - lastThirstDecay >= 45000) {
                petStats.setThirst(petStats.getThirst() - 1);
                lastThirstDecay = now;
            }

            if (now - lastHappinessDecay >= 90000) {
                petStats.setHappiness(petStats.getHappiness() - 1);
                lastHappinessDecay = now;
            }

            if (now - lastEnergyDecay >= 120000) {
                petStats.setEnergy(petStats.getEnergy() - 1);
                lastEnergyDecay = now;
            }

            statsPanel.updateStats(petStats);
        });

    }

    public PetStats getPetStats() {
        return petStats;

    }

    /**
     * Change the state the pet is currently in and change the animation for it
     *
     * @param state the new state
     */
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
        statsTimer.start();
    }
}
