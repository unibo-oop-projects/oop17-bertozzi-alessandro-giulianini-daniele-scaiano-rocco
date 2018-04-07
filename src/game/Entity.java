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
    @Override
//<<<<<<< HEAD
//    public void update() { //forse updateEntity() da eliminare e lasciare solo abstract update()
//        this.updateEntity();
////servono a tutti queste righe o no ?!
////        this.position.setXCoordinate(Clamp.clamp(this.position.getXCoordinate() + this.velocityX, 0, ViewImpl.SCREEN_WIDTH));
////        this.position.setYCoordinate(Clamp.clamp(this.position.getYCoordinate() + this.velocityY, 0, ViewImpl.SCREEN_HEIGHT));
//    }
//
//    /**
//     * This method is used to update other aspects of the entity.
//     */
//    protected abstract void updateEntity();
//=======
    public abstract void update();
//>>>>>>> a2f33117125950d344ae3dd2b2a30a212b18f11e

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
////<<<<<<< HEAD
//    public void setVelocityY(final double velocityY) {
//        this.velocityY = velocityY;
//=======
    public void setvelocityY(final double velocityY) {
        this.velocity.setY(velocityY);
//>>>>>>> a2f33117125950d344ae3dd2b2a30a212b18f11e
    }

    /**
     * @return velocityX of the entity.
     */
    protected double getVelocityX() {
        return this.velocityX;
    }
    /**
     * @return velocityY of the entity.
     */
    protected double getVelocityY() {
        return this.velocityY;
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
