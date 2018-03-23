package game;

import utilities.Clamp;
import view.ViewImpl;

/**
 * A class describing the basic behavior of every object in the game.
 */
public abstract class Entity {
    /**
     * The default hitbox for an entity.
     */
    private static final Hitbox DEFAULT_HITBOX = new Hitbox(10, 10);
 
    private Position position;
    private Hitbox hitbox = DEFAULT_HITBOX;
    private final ID id;
    private double velocityX;
    private double velocityY;
    private boolean dead = false;

    /**
     * @param position the starting position of the entity
     * @param velocityX the starting x velocity of the entity
     * @param velocityY the starting y velocity of the entity
     * @param id the id identifying what this entity is
     */
    public Entity(final Position position, final double velocityX, final double velocityY, final ID id) {
        this.position = position;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.id = id;
    }

    /**
     * The method that updates the status of the entity.
     */
    public void update() {
        this.updateEntity();
        this.position.setXCoordinate(Clamp.clamp(this.position.getXCoordinate() + this.velocityX, 0, ViewImpl.SCREEN_WIDTH));
        this.position.setYCoordinate(Clamp.clamp(this.position.getYCoordinate() + this.velocityY, 0, ViewImpl.SCREEN_HEIGHT));
    }

    /**
     * This method may need to be re-defined if, upon collision, the entity needs to
     * spawn an explosion or if it has a health bar.
     * @param entity the entity which this entity is colliding with
     */
    public void collide(final Entity entity) {
        this.setDead();
    }
 
    /**
     * This method is used to update other aspects of the entity.
     */
    protected abstract void updateEntity();
 
    /**
     * @return the hitbox of the entity
     */
    public Hitbox getHitbox() {
        return this.hitbox;
    }

    /**
     * @return the current position of this entity.
     */
    public Position getPosition() {
        return this.position;
    }

    /**
     * @return the ID of this entity
     */
    public ID getID() {
        return this.id;
    }

    /**
     * @param velocityX the new x velocity
     */
    public void setVelocityX(final double velocityX) {
        this.velocityX = velocityX;
    }

    /**
     * @param velocityY the new y velocity
     */
    public void setvelocityY(final double velocityY) {
        this.velocityY = velocityY;
    }
 
    /**
     * @param width the new width for the hitbox
     * @param height the new height for the hitbox
     */
    public void setHitbox(final int width, final int height) {
        this.hitbox = new Hitbox(width, height);
    }

    /**
     * @return whether the entity is dead
     */
    public boolean isDead() {
        return dead;
    }

    /**
     * Kills the entity.
     */
    public void setDead() {
        this.dead = true;
    }
}
