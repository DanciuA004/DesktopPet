package com.virtual_pet.animation;

import java.awt.image.BufferedImage;

/**
 * An animation object that holds and runs through each frame of an animation
 */
public class Animation {
    private final BufferedImage[] frames;
    private int currentFrame;
    private final int frameDelay;
    private long lastFrameTime;
    private final boolean looping;
    private boolean finished;

    public Animation(BufferedImage[] frames, int frameDelay, boolean looping) {
        this.frames = frames;
        currentFrame = 0;
        this.frameDelay = frameDelay;
        lastFrameTime = System.currentTimeMillis();
        this.looping = looping;
        finished = false;
    }

    public void update() {
        if (!finished) {
            long currentTime = System.currentTimeMillis();
            long elapsedTime = currentTime - lastFrameTime;

            if (elapsedTime >= frameDelay) { // If it is time to change the frame
                lastFrameTime = currentTime;
                if (currentFrame < frames.length - 1) { // If we are not on the last frame
                    currentFrame++;
                } else  {
                    if (looping) { // loop
                        currentFrame = 0;
                    } else { // end
                        finished = true;
                    }
                }

            }
        }
    }

    public BufferedImage getCurrentFrame() {
        return frames[currentFrame];
    }

    public boolean isFinished() {
        return finished;
    }

    /**
     * Resets
     */
    public void reset() {
        currentFrame = 0;
        finished = false;
        lastFrameTime = System.currentTimeMillis();
    }
}
