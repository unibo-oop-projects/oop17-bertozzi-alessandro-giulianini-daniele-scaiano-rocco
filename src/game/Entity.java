package game;

import java.awt.geom.RectangularShape;

import utilities.Pair;

/**
 * A class describing the basic behavior of every object in the game.
 */
public abstract class Entity implements GameObject {
    private Pair<Double, Double> position;
    private RectangularShape hitbox; 
    private final ID id;
    private Pair<Double, Double> velocity;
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

    /* public Entity() {
    this.position = null;
    this.hitbox = null;
    this.velocity = null;
    this.id = null;
}*/
    /**
     * @param id id
     */
    public Entity(final ID id) {
        this.position = new Pair<Double, Double>(0.0, 0.0);
        this.id = id;
    }

    /**
     * The method that updates the status of the entity. It contains code common to all the instances while the 
     * subclasses-dependent behavior is implemented in updateEntity() method.
     */
    public abstract void update();

    /**
     * This method is used to set the entity behavior upon collision.
     * @param entity the entity which this entity is colliding with
     */
    public abstract void collide(Entity entity);
 
    /**
     * return current hitbox.
     */
    @Override
    public RectangularShape getHitbox() {
        return this.hitbox;
    }

    /**
     * @return the current position of this entity.
     */
    @Override
    public Pair<Double, Double> getPosition() {
        return this.position;
    }

    /**
     * @return the current velocity
     */
    public Pair<Double, Double> getVelocity() {
        return this.velocity;
    }

    /**
     * sets the velocity on x to velX.
     * @param velX velocity X
     */
    public void setVelocityX(final Double velX) {
        this.velocity.setX(velX);
    }
    /**
     * set the velocity on y to velY.
     * @param velY velocity Y
     */
    public void setVelocityY(final Double velY) {
        this.velocity.setY(velY);
    }

    /**
     * @param velocityX velocityX
     * @param velocityY velocityY
     */
    public void setVelocity(final double velocityX, final double velocityY) {
        this.velocity = new Pair<Double, Double>(velocityX, velocityY);
    }

    @Override
    public final ID getID() {
        return this.id;
    }

    /**
     * @param hitbox the new hitbox.
     */
    public void setHitbox(final RectangularShape hitbox) {
        this.hitbox = hitbox;
    }

    /**
     * @param position new position of the entity
     */
    public void setPosition(final Pair<Double, Double> position) {
        this.position = position;
    }

    /**
     * @return whether this entity is dead
     */
    @Override
    public boolean isDead() {
        return dead;
    }

    /**
     * Sets this entity as dead.
     */
    @Override
    public void setDead() {
        this.dead = true;
    }
}
