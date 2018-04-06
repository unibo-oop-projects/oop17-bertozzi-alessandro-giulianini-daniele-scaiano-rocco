package game;

import java.awt.geom.RectangularShape;

import utilities.Pair;

/**
 * A class describing the basic behavior of every object in the game.
 */
public abstract class Entity implements GameObject {
    private final Pair<Double, Double> position;
    private RectangularShape hitbox; 
    private final ID id;
    private final Pair<Double, Double> velocity;
    private boolean dead;

    /**
     * @param position the starting position of the entity
     * @param velocityX the starting x velocity of the entity
     * @param velocityY the starting y velocity of the entity
     * @param id the id identifying what this entity is
     */
    public Entity(final Pair<Double, Double> position, final double velocityX, final double velocityY, final ID id) {
        this.position = position;
        this.hitbox = null;
        this.velocity = new Pair<>(velocityX, velocityY);
        this.id = id;
    }

    @Override
    public abstract void update();

    /**
     * This method is used to set the entity behavior upon collision.
     * @param entity the entity which this entity is colliding with
     */
    public abstract void collide(Entity entity);
 
    /**
     * @return the hitbox of the entity
     */
    public RectangularShape getHitbox() {
        return this.hitbox;
    }

    /**
     * @return the current position of this entity.
     */
    public Pair<Double, Double> getPosition() {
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
        this.velocity.setX(velocityX);
    }

    /**
     * @param velocityY the new y velocity
     */
    public void setvelocityY(final double velocityY) {
        this.velocity.setY(velocityY);
    }
 
    /**
     * @param hitbox the new hitbox
     */
    public void setHitbox(final RectangularShape hitbox) {
        this.hitbox = hitbox;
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
