package com.virtual_pet.animation;

import com.virtual_pet.core.PetState;

import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

/**
 * Handles a data structure for each animation and state
 */
public class AnimationController {
    private final Map<PetState, Animation> animations;
    private Animation currentAnimation;

    public AnimationController() {
        animations = new HashMap<>();
    }

    /**
     * Adds an animation to the map
     *
     * @param state the state linked to it
     * @param animation the animation linked to it
     */
    public void addAnimation(PetState state, Animation animation) {
        animations.put(state, animation);
    }

    /**
     * When a change of state happens the animation for that state should change too
     * @param state
     */
    public void setState(PetState state) {
        currentAnimation = animations.get(state);
        currentAnimation.reset();
    }

    /**
     * Puts on the next frame for the current animation
     */
    public void update() {
        currentAnimation.update();

    }

    public BufferedImage getCurrentFrame() {
        return currentAnimation.getCurrentFrame();

    }

}
