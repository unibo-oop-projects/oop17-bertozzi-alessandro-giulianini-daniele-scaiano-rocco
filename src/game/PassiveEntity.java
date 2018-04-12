package game;

import java.awt.geom.Rectangle2D;

import utilities.Pair;

/**
 *
 */
public abstract class PassiveEntity implements GameObject {

    private final ID id;
    private Rectangle2D hitbox;
    private final Pair<Double, Double> position;
    private boolean dead;
    /**
     * @param id the {@link Id} of the entity
     * @param position the position the entity will occupy
     */
    public PassiveEntity(final ID id, final Pair<Double, Double> position) {
        this.id = id;
        this.hitbox = null;
        this.position = position;
    }

    @Override
    public abstract void update();
 
    @Override
    public final void setHitbox(final Rectangle2D hitbox) {
        this.hitbox = hitbox;
    }

    @Override
    public final boolean isDead() {
        return this.dead;
    }

    @Override
    public final void setDead() {
        this.dead = true;
    }

    @Override
    public final ID getID() {
        return this.id;
    }
    @Override
    public final Rectangle2D getHitbox() {
        return this.hitbox;
    }

    @Override
    public final Pair<Double, Double> getPosition() {
        return this.position;
    }
}
