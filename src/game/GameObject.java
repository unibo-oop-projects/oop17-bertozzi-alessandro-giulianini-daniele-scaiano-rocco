package game;

import java.awt.Dimension;
import java.awt.geom.RectangularShape;

import utilities.Pair;

/**
 *
 */
public interface GameObject {
    /**
     * The default hitbox for an entity.
     */
    Dimension DEFAULT_HITBOX = new Dimension(10, 10);
    /**
     * The method that updates the status of the entity.
     */
    void update();
    /**
     * @return the hitbox of the entity
     */
    RectangularShape getHitbox();
    /**
     * @param hitbox the new hitbox of the entity
     */
    void setHitbox(RectangularShape hitbox);
    /**
     * @return the current position of this entity
     */
    Pair<Double, Double> getPosition();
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
