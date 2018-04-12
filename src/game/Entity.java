package game;

import java.awt.geom.Rectangle2D;

import utilities.Pair;

/**
 * A class describing the basic behavior of every object in the game.
 */
public abstract class Entity implements GameObject {

    private final Pair<Double, Double> position;
    private Rectangle2D hitbox; 
    private final ID id;
    private Pair<Double, Double> velocity;
    private boolean dead;

    /**
     * @param position the starting position of the entity
     * @param velocityX the starting x velocity of the entity
     * @param velocityY the starting y velocity of the entity
     * @param id the id identifying what this entity is
     */
   /* public Entity() {
    	this.position = null;
    	this.hitbox = null;
    	this.velocity = null;
    	this.id = null;
    }*/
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
 
    @Override
    public final Rectangle2D getHitbox() {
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
     * @param velocityX the new x velocity
     */
    public void setVelocityX(final double velocityX) {
        this.velocity.setX(velocityX);
    }

    /**
     * @param velocityY the new y velocity
     */
    public void setVelocityY(final double velocityY) {
        this.velocity.setY(velocityY);
    }
 
    /**
     * 
     * @param velocityX velocity X
     * @param velocityY velocity Y
     */
    public void setVelocity(final double velocityX, final double velocityY) {
        this.velocity = new Pair<Double, Double>(velocityX, velocityY);
    }
 
    /**
     * @param hitbox the new hitbox
     */
    public void setHitbox(final Rectangle2D hitbox) {
        this.hitbox = hitbox;
    }
    
    /**
     * @param id the new id
     */
    public void setPosition(final Pair<Double, Double> position) {
    	this.position = position;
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
