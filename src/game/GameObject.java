package game;

/**
 *
 */
public interface GameObject {
    /**
     * The default hitbox for an entity.
     */
    Hitbox DEFAULT_HITBOX = new Hitbox(10, 10);
    /**
     * The method that updates the status of the entity.
     */
    void update();
    /**
     * @return the hitbox of the entity
     */
    Hitbox getHitbox();
    /**
     * @return the current position of this entity
     */
    Position getPosition();
    /**
     * @return whether this entity is dead
     */
    boolean isDead();
    /**
     * Sets this entity as dead.
     */
    void setDead();
    /**
     * @return the id of the entity
     */
    ID getID();
}
