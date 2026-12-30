package com.virtual_pet.core;

import java.util.Random;

public class BehaviourController {
    private Random random;

    public BehaviourController() {
        random = new Random();
    }

    public PetState chooseNextState() {
        int chance = random.nextInt(100);
        if (chance < 40) {
            return PetState.IDLE;
        } else {
            return PetState.WALKING;
        }
    }

    public int chooseDuration() {
        return random.nextInt(12000 - 3000 + 1) + 3000;

    }

    public boolean shouldChangeDirection() {
        return random.nextInt(100) < 10;
    }
}
