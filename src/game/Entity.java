package game;

import java.awt.geom.RectangularShape;

import utilities.Pair;

/**
 * A class describing the basic behavior of every object in the game.
 */
public abstract class Entity implements GameObject {
//<<<<<<< HEAD
//    private Position position;
//    private Hitbox hitbox = GameObject.DEFAULT_HITBOX;
//=======
    private final Pair<Double, Double> position;
    private RectangularShape hitbox; 
//>>>>>>> a2f33117125950d344ae3dd2b2a30a212b18f11e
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

    /**
     * @param id id.
     */
    public Entity(final ID id) {   //for decorator pattern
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
 
    @Override
    public final RectangularShape getHitbox() {
        return this.hitbox;
    }

    @Override
    public final Pair<Double, Double> getPosition() {
        return this.position;
    }

    /**
     * @return the current velocity
     */
    public final Pair<Double, Double> getVelocity() {
        return this.velocity;
    }

    @Override
    public final ID getID() {
        return this.id;
    }
    /**
     * @param velocityX cc
     * @param velocityY cc
     */
    public void setVelocity(final double velocityX, final double velocityY) {
        this.velocity = new Pair<Double, Double>(velocityX, velocityY);
    }
 
    /**
     * @param hitbox the new hitbox
     */
    public void setHitbox(final RectangularShape hitbox) {
        this.hitbox = hitbox;
    }

    @Override
    public final boolean isDead() {
        return dead;
    }

    @Override
    public final void setDead() {
        this.dead = true;
    }
}
