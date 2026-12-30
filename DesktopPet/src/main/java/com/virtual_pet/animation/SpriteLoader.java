package com.virtual_pet.animation;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

/**
 * A static class, does not need an object to be used
 */
public class SpriteLoader {

    /**
     * Helper method to load one image at a time
     *
     * @param path the path to the image
     * @return the loaded image
     */
    public static BufferedImage loadImage(String path) {
        try (InputStream stream = SpriteLoader.class.getResourceAsStream(path)) {
            return ImageIO.read(stream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load image: " + path, e);
        }
    }

    /**
     * Loads a set of images for a single animation
     *
     * @param directory path for the images
     * @param frameCount the number of frames in the animation
     * @return a set of frames
     */
    public static BufferedImage[] loadAnimationFrames(String directory, int frameCount) {
        BufferedImage[] frames = new BufferedImage[frameCount];

        for (int num = 1; num <= frameCount; num++) {
            frames[num-1] = loadImage(directory + num + ".png");
        }

        return frames;
    }
}
