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
    public final RectangularShape getHitbox() {
        return this.hitbox;
    }

    @Override
    public Pair<Double, Double> getPosition() {
        return this.position;
    }

    /**
     * @return the current velocity
     */
    public final Pair<Double, Double> getVelocity() {
        return this.velocity;
    }
    
    /**
     * sets the velocity on x to velX.
     * @param velX
     */
    public void setVelocityX(Double velX){
    	this.velocity.setX(velX);
    }
    /**
     * set the velocity on y to velY.
     * @param velY
     */
    public void setVelocityY(Double velY) {
    	this.velocity.setY(velY);
    }
    
    @Override
    public final ID getID() {
        return this.id;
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
    public void setHitbox(final RectangularShape hitbox) {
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
