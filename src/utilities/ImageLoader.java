package utilities;

import java.awt.Image;
import java.util.HashMap;
import java.util.Map;

import javax.swing.ImageIcon;

import game.GameObject;
import view.EndScreen;

/**
 * The class that loads all the images used in the game.
 */
public final class ImageLoader {
    private static final Map<String, Image> IMAGES = new HashMap<>();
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
        addIfNotPresent(path);
        return IMAGES.get(path);
    }

    private static void addIfNotPresent(final String path) {
        if (!IMAGES.keySet().stream().anyMatch(s -> s.equals(path))) {
            final Image image = new ImageIcon(path).getImage();
            IMAGES.put(path, image);
        }
    }
}
