package com.virtual_pet.core;

/**
 * this class handles the pet's stats and changing them
 */
public class PetStats {
    private int hunger;
    private int thirst;
    private int happiness;
    private int energy;

    public PetStats() {
        hunger = 100;
        thirst = 100;
        happiness = 100;
        energy = 100;
    }

    public int getEnergy() {
        return energy;

    }

    public void setEnergy(int energy) {
        this.energy = Math.max(0, Math.min(100, energy));

    }

    public int getHappiness() {
        return happiness;

    }

    public void setHappiness(int happiness) {
        this.happiness = Math.max(0, Math.min(100, happiness));

    }

    public int getThirst() {
        return thirst;

    }

    public void setThirst(int thirst) {
        this.thirst = Math.max(0, Math.min(100, thirst));

    }

    public int getHunger() {
        return hunger;

    }

    public void setHunger(int hunger) {
        this.hunger = Math.max(0, Math.min(100, hunger));

    }
}
