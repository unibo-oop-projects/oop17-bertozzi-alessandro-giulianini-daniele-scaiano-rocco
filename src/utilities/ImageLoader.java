package utilities;

import java.awt.Image;
import java.util.HashMap;
import java.util.Map;

import javax.swing.ImageIcon;

import game.Bullet;
import game.GameObject;
import game.ID;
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
        final String path;
        switch (entity.getID()) {
        case PLAYER2 : path = "res\\2ndShip.png";
        break;
        case BULLET :  path = ((Bullet) entity).getOwner() == ID.PLAYER ? "res\\blueBeam.png" : "res\\redBeam.png";
        break;
        case BASIC_ENEMY : path = "res\\enemy.png";
        break;
        case ENL_BNC_OBSTACLE : path = "res\\asteroid01.png";
        break;
        case PLAYER : path = "res\\1stShip.png";
        break;
        case SHOOT : path = "res\\enemyBeam.png";
        break;
        default :      path = "res\\asteroid02.png";
        }
        addIfNotPresent(path);
        return IMAGES.get(path);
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
        case EndScreen.TITLE : path = "res\\supernova.gif";
        break;
        default :              path = "res\\background.jpg";
        }
        if (path.endsWith("gif")) {
            return new ImageIcon(path).getImage();
        }
        addIfNotPresent(path);
        return IMAGES.get(path);
    }

    private static void addIfNotPresent(final String path) {
        if (!IMAGES.containsKey(path)) {
            final Image image = new ImageIcon(path).getImage();
            IMAGES.put(path, image);
        }
    }
}
