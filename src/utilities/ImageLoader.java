package utilities;

import java.awt.Image;
import javax.swing.ImageIcon;

import game.GameObject;
import view.EndScreen;
import view.GameWindow;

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
    public static Image loadImage(final GameObject entity) {
        return null;
    }
    /**
     * Loads the Background's Image.
     * 
     * @param windowCurrentlyDisplayed 
     * @return the Image used for the game background
     */
    public static Image loadBackground(final String windowCurrentlyDisplayed) {
        final String path;
        switch (windowCurrentlyDisplayed) {
            case EndScreen.TITLE : path = "res\\lose.gif";
                                    break;
            default :              path = "res\\background.jpg";
        }
        return new ImageIcon(path).getImage();
    }
}
