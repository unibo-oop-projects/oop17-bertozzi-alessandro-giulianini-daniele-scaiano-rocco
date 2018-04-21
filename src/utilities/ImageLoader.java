package utilities;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import game.ID;
import game.SpecialEffect.SpecialEffectType;
import game.buffs.PowerUpType;
import view.EndScreen;
import view.GameWindow;

/**
 * The class that loads all the images used in the game.
 */
public final class ImageLoader {
    private static final int DIMENSION_OF_SPRITES_IN_SPRITESHEET = 192;
    /**
     * Images for all the entity except powerUps, specialEffects and bullets which are handled separately.
     */
    public static final Map<ID, List<Image>> ENTITY_IMAGES = new HashMap<>();
    /**
     * Static images for powerUps.
     */
    public static final Map<Pair<ID, PowerUpType>, List<Image>> POWER_UP_IMAGES = new HashMap<>();
    /**
     * Animations for powerUps.
     */
    public static final Map<Pair<ID, PowerUpType>, List<Image>> POWER_UP_ANIMATIONS = new HashMap<>();
    /**
     * Animations for specialEffects.
     */
    public static final Map<Pair<ID, SpecialEffectType>, List<Image>> SPECIAL_EFFECT_ANIMATIONS = new HashMap<>();
    /**
     * Images for backgrounds.
     */
    public static final Map<String, List<Image>> BACKGROUND_IMAGES = new HashMap<>();
    /**
     * Images for bullets.
     */
    public static final Map<Pair<ID, ID>, List<Image>> BULLETS_IMAGES = new HashMap<>();

    private ImageLoader() { }

    /**
     * Loads all the images in the res folder.
     */
    public static void findImages() {
                URL imgURL = ImageLoader.class.getResource("/menuBackground.jpg");
                BACKGROUND_IMAGES.put("Menu", loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/1stShip.png");
                ENTITY_IMAGES.put(ID.PLAYER, loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/2ndShip.png");
                ENTITY_IMAGES.put(ID.PLAYER2, loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/asteroid01.png");
                ENTITY_IMAGES.put(ID.BNC_OBSTACLE, loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/asteroid02.png");
                ENTITY_IMAGES.put(ID.ENL_OBSTACLE, loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/blueBeam.png");
                BULLETS_IMAGES.put(new Pair<>(ID.BULLET, ID.PLAYER), loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/background1.jpg");
                BACKGROUND_IMAGES.put(GameWindow.TITLE, loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/bulletSpeedUp.png");
                POWER_UP_ANIMATIONS.put(new Pair<>(ID.POWER_UP, PowerUpType.FIRE_RATE_BOOST), loadMultipleImages(imgURL));
                imgURL = ImageLoader.class.getResource("/enemy.png");
                ENTITY_IMAGES.put(ID.ENEMY, loadSingleImage(imgURL));
//                imgURL = ImageLoader.class.getResource("/enemyBeam.png");
//                ENTITY_IMAGES.put(ID.SHOOT, loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/explosion.png");
                SPECIAL_EFFECT_ANIMATIONS.put(new Pair<>(ID.EFFECT, SpecialEffectType.EXPLOSION), loadMultipleImages(imgURL));
                imgURL = ImageLoader.class.getResource("/galaxy.png");
                BACKGROUND_IMAGES.put(EndScreen.TITLE, loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/galaxy1.png");
                BACKGROUND_IMAGES.merge(EndScreen.TITLE, loadSingleImage(imgURL), (x, y) -> {
                    final List<Image> list = new ArrayList<>(x);
                    list.addAll(y);
                    return list;
                });
                imgURL = ImageLoader.class.getResource("/nuke.png");
                POWER_UP_IMAGES.put(new Pair<>(ID.POWER_UP, PowerUpType.NUKE), loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/powerUp1.png");
                POWER_UP_IMAGES.put(new Pair<>(ID.POWER_UP, PowerUpType.FIRE_RATE_BOOST), loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/powerUp2.png");
                POWER_UP_IMAGES.put(new Pair<>(ID.POWER_UP, PowerUpType.SPEED_BOOST), loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/powerUp3.png");
                POWER_UP_IMAGES.put(new Pair<>(ID.POWER_UP, PowerUpType.HEALTH_RECOVERY), loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/redBeam.png");
                BULLETS_IMAGES.put(new Pair<>(ID.BULLET, ID.PLAYER2), loadSingleImage(imgURL));
                ENTITY_IMAGES.put(ID.SHOOT, loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/shield.png");
                POWER_UP_IMAGES.put(new Pair<>(ID.POWER_UP, PowerUpType.SHIELD), loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/snowflake.png");
                POWER_UP_IMAGES.put(new Pair<>(ID.POWER_UP, PowerUpType.FREEZE), loadSingleImage(imgURL));
                imgURL = ImageLoader.class.getResource("/speedPowerUp.png");
                POWER_UP_ANIMATIONS.put(new Pair<>(ID.POWER_UP, PowerUpType.SPEED_BOOST), loadMultipleImages(imgURL));
                imgURL = ImageLoader.class.getResource("/freeze.png");
                POWER_UP_ANIMATIONS.put(new Pair<>(ID.POWER_UP, PowerUpType.FREEZE), loadSingleImage(imgURL));
    }

    private static List<Image> loadSingleImage(final URL url) {
        return Arrays.asList(new ImageIcon(url).getImage());
    }

    private static List<Image> loadMultipleImages(final URL url) {
        final List<Image> list = new ArrayList<>();
        final int width;
        final int height;
        final int rows;
        final int cols;
        System.out.println(url.toString());
        if (url.toString().endsWith("explosion.png")) {
            width = 100;
            height = 100;
            rows = 8;
            cols = 8;
        } else if (url.toString().endsWith("bulletSpeedUp.png")) {
            width = DIMENSION_OF_SPRITES_IN_SPRITESHEET;
            height = DIMENSION_OF_SPRITES_IN_SPRITESHEET;
            rows = 1;
            cols = 4;
        } else {
            width = DIMENSION_OF_SPRITES_IN_SPRITESHEET;
            height = DIMENSION_OF_SPRITES_IN_SPRITESHEET;
            rows = 2;
            cols = 4;
        }
        try {
            final BufferedImage img = ImageIO.read(url);
            IntStream.rangeClosed(0, rows).forEach(i -> IntStream.rangeClosed(0, cols).forEach(j -> {
                list.add(img.getSubimage(j * width, i * height, width, height));
                System.out.println("Loaded" + i + " " + j);
            }));
        } catch (final IOException e) {
            System.out.println("Error loading SpriteSheet");
        }
        return list;
    }
}
