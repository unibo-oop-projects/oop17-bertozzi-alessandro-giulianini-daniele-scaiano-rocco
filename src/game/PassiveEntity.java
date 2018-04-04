package game;

/**
 *
 */
public abstract class PassiveEntity implements GameObject {

    private ID id;
    private final Hitbox hitbox = GameObject.DEFAULT_HITBOX;
    private final Position position;
    private boolean dead = false;
    /**
     * @param id the {@link Id} of the entity
     * @param position the position the entity will occupy
     */
    public PassiveEntity(final ID id, final Position position) {
        this.id = id;
        this.position = position;
    }
    @Override
    public abstract void update();
    @Override
    public final Hitbox getHitbox() {
        return this.hitbox;
    }
    @Override
    public final Position getPosition() {
        return this.position;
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

}
