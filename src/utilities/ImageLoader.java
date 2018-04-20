package utilities;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import game.ID;
import game.SpecialEffect.SpecialEffectType;
import game.buffs.PowerUpType;
import view.EndScreen;
import view.GameWindow;
import view.SwingMenu;

/**
 * The class that loads all the images used in the game.
 */
public final class ImageLoader {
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

    private static final File IMAGES_DIRECTORY = new File("res");

    private ImageLoader() { }

    /**
     * Loads all the images in the res folder.
     */
    public static void findImages() {
        if (IMAGES_DIRECTORY.exists() && IMAGES_DIRECTORY.isDirectory()) {
            Arrays.stream(IMAGES_DIRECTORY.listFiles()).forEach(f -> {
                final String image = f.getPath();
//                final URL imgURL = ImageLoader.class.getResource("/menuBackground.jpg");
//                BACKGROUND_IMAGES.put("Menu", loadSingleImage(image));
                System.out.println(image);
                Optional<ID> id = Optional.empty();
                Optional<String> name = Optional.empty();
                Optional<ID> owner = Optional.empty();
                Optional<Pair<PowerUpType, Boolean>> puType = Optional.empty();
                Optional<SpecialEffectType> seType = Optional.empty();
                switch (image) {
                case "res\\1stShip.png" : id = Optional.of(ID.PLAYER);
                break;
                case "res\\2ndShip.png" : id = Optional.of(ID.PLAYER2);
                break;
                case "res\\asteroid01.png" : id = Optional.of(ID.BNC_OBSTACLE);
                break;
                case "res\\asteroid02.png" : id = Optional.of(ID.ENL_OBSTACLE);
                break;
                case "res\\enemyBeam.png" : id = Optional.of(ID.SHOOT);
                break;
                case "res\\enemy.png" : id = Optional.of(ID.BASIC_ENEMY);
                break;
                case "res\\blueBeam.png" : id = Optional.of(ID.BULLET); owner = Optional.of(ID.PLAYER);
                break;
                case "res\\redBeam.png" : id = Optional.of(ID.BULLET); owner = Optional.ofNullable(ID.PLAYER2);
                break;
                case "res\\background.jpg" : name = Optional.of(GameWindow.TITLE);
                break;
                case "res\\galaxy.png" : name = Optional.of(EndScreen.TITLE);
                break;
                case "res\\galaxy1.png" : name = Optional.of(EndScreen.TITLE);
                break;
                case "res\\explosion.png" : id = Optional.of(ID.EFFECT); seType = Optional.of(SpecialEffectType.EXPLOSION);
                break;
                case "res\\menuBackground.jpg" : name = Optional.ofNullable(SwingMenu.TITLE);
                break;
                case "res\\shield.png" : id = Optional.of(ID.POWER_UP); puType = Optional.of(new Pair<>(PowerUpType.SHIELD, false));
                break;
                case "res\\powerUp1.png" : id = Optional.of(ID.POWER_UP); puType = Optional.of(new Pair<>(PowerUpType.FIRE_RATE_BOOST, false));
                break;
                case "res\\powerUp2.png" : id = Optional.of(ID.POWER_UP); puType = Optional.of(new Pair<>(PowerUpType.SPEED_BOOST, false));
                break;
                case "res\\powerUp3.png" : id = Optional.of(ID.POWER_UP); puType = Optional.of(new Pair<>(PowerUpType.HEALTH_RECOVERY, false));
                break;
                case "res\\shieldDynamic.png" : id = Optional.of(ID.POWER_UP); puType = Optional.of(new Pair<>(PowerUpType.SHIELD, true));
                break;
                case "res\\nuke.png" : id = Optional.of(ID.POWER_UP); puType = Optional.of(new Pair<>(PowerUpType.NUKE, false));
                break;
                case "res\\snowflake.png" : id = Optional.of(ID.POWER_UP); puType = Optional.of(new Pair<>(PowerUpType.FREEZE, false));
                break;
                default : System.out.println("Unused image");
                }
                if (owner.isPresent()) {
                    BULLETS_IMAGES.put(new Pair<>(id.get(), owner.get()), loadSingleImage(image));
                } else if (name.isPresent()) {
                    BACKGROUND_IMAGES.merge(name.get(), loadSingleImage(image), (x, y) -> {
                        final List<Image> list = new ArrayList<>(x);
                        list.addAll(y);
                        return list;
                    });
                } else if (puType.isPresent()) {
                    if (puType.get().getY()) {
                        POWER_UP_ANIMATIONS.put(new Pair<>(id.get(), puType.get().getX()), loadMultipleImages(image));
                    } else {
                        POWER_UP_IMAGES.put(new Pair<>(id.get(), puType.get().getX()), loadSingleImage(image));
                    }
                } else if (seType.isPresent()) {
                    SPECIAL_EFFECT_ANIMATIONS.put(new Pair<>(id.get(), seType.get()), loadMultipleImages(image));
                } else if (id.isPresent()) {
                    if (id.get().equals(ID.BASIC_ENEMY)) {
                        ENTITY_IMAGES.put(ID.BIG_ENEMY, loadSingleImage(image));
                        ENTITY_IMAGES.put(ID.FAST_ENEMY, loadSingleImage(image));
                        ENTITY_IMAGES.put(ID.SMART_ENEMY, loadSingleImage(image));
                    }
                    ENTITY_IMAGES.put(id.get(), loadSingleImage(image));
                }
            });
        }
    }

    private static List<Image> loadSingleImage(final String string) {
        return Arrays.asList(new ImageIcon(string).getImage());
    }

    private static List<Image> loadMultipleImages(final String image) {
        final List<Image> list = new ArrayList<>();
        final int width;
        final int height;
        final int rows;
        final int cols;
        if (image.equals("res\\explosion.png")) {
            width = 100;
            height = 100;
            rows = 8;
            cols = 8;
        } else if (image.equals("res\\shieldDynamic.png")) {
            width = 192;
            height = 192;
            rows = 3;
            cols = 4;
        } else {
            width = 192;
            height = 192;
            rows = 4;
            cols = 4;
        }
        try {
            final BufferedImage img = ImageIO.read(new File(image));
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
