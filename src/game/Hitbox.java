package game;

/**
 * The hitbox of an entity.
 */
public class Hitbox {
    private final int width;
    private final int height;

    /**
     * @param width the width of the hitbox
     * @param height the height of the hitbox
     */
    public Hitbox(final int width, final int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * @return the width of the hitbox
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * @return the height of the hitbox
     */
    public int getHeight() {
        return this.height;
    } 
}
