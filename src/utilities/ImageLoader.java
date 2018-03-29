package utilities;

import java.awt.Image;
import javax.swing.ImageIcon;

import game.Entity;

/**
 * The class that loads all the images used in the game.
 */
public final class ImageLoader {
    private ImageLoader() { }
    /**
     * Loads the right image from res folder.
     * 
     * @param entity the entity which we need the image of
     * @return the Image for the entity
     */
    public static Image loadImage(final Entity entity) {
        return null;
    }
    /**
     * Loads the Background's Image.
     * 
     * @param windowCurrentlyDisplayed 
     * @return the Image used for the game background
     */
    public static Image loadBackground(final String windowCurrentlyDisplayed) {
        return new ImageIcon("res\\Background.jpg").getImage();
    }
}
