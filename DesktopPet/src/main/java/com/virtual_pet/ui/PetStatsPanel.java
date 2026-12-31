package com.virtual_pet.ui;

import com.virtual_pet.core.PetStats;

import javax.swing.*;
import java.awt.*;

/**
 * The UI for the stats
 */
public class PetStatsPanel extends JPanel {
    private final JProgressBar hungerBar = new JProgressBar(0, 100);
    private final JProgressBar thirstBar = new JProgressBar(0, 100);
    private final JProgressBar happinessBar = new JProgressBar(0, 100);
    private final JProgressBar energyBar = new JProgressBar(0, 100);

    public PetStatsPanel() {
        setLayout(new GridLayout(4, 2, 1, 8));

        // Set background and borders
        setOpaque(false);
        setBackground(Color.white);
        setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));

        // Set progress bar colours
        hungerBar.setForeground(new Color(251,202,152));
        thirstBar.setForeground(new Color(152,202,251));
        happinessBar.setForeground(new Color(202,251,152));
        energyBar.setForeground(new Color(251,251,152));

        // Set progress bar outlines
        hungerBar.setBorder(BorderFactory.createLineBorder(Color.white, 1));
        thirstBar.setBorder(BorderFactory.createLineBorder(Color.white, 1));
        happinessBar.setBorder(BorderFactory.createLineBorder(Color.white, 1));
        energyBar.setBorder(BorderFactory.createLineBorder(Color.white, 1));

        // Add bars
        add(new JLabel("Hunger"));
        add(hungerBar);

        add(new JLabel("Thirst"));
        add(thirstBar);

        add(new JLabel("Happiness"));
        add(happinessBar);

        add(new JLabel("Energy"));
        add(energyBar);

        // Set initial values
        hungerBar.setValue(100);
        thirstBar.setValue(100);
        happinessBar.setValue(100);
        energyBar.setValue(100);
    }

    /**
     * Updates the ui to match the held stats
     *
     * @param stats the stats used to update the ui
     */
    public void updateStats(PetStats stats) {
        hungerBar.setValue(stats.getHunger());
        thirstBar.setValue(stats.getThirst());
        happinessBar.setValue(stats.getHappiness());
        energyBar.setValue(stats.getEnergy());
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        Graphics2D g2d = (Graphics2D) graphics.create();

        // Smooth the rounded edges
        g2d.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Draw the rounded background
        g2d.setColor(getBackground());
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

        g2d.dispose();
    }
}
