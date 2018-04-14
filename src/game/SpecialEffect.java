package game;

import controller.GameLoop;
import utilities.Pair;
/**
 *
 */
public final class SpecialEffect extends Entity {

    /**
     * This enum identifies the different types of Explosions in the game.
     */
    public enum SpecialEffectType {
        /**
         * What happens when an enemy dies.
         */
        Explosion(4 * GameLoop.FPS);
        private final int lifetime;
        /**
         * @param lifetime the lifetime of the explosion
         */
        SpecialEffectType(final int lifetime) {
            this.lifetime = lifetime;
        }
        /**
         * @return the lifetime of this explosionType
         */
        public int getLifetime() {
            return this.lifetime;
        }
    }
 
    private int lifetime;
    /**
     * @param id the {@link ID} of the Entity
     * @param position 
     * @param lifetime how much this entity will last for
     */
    public SpecialEffect(final ID id, final Pair<Integer, Integer> position, final int lifetime) {
        super(position, 0, 0, id);
        this.lifetime = lifetime;
    }

    @Override
    public void update() {
        this.lifetime--;
        if (this.lifetime <= 0) {
            this.setDead();
        }
    }

    @Override
    public void collide(final Entity entity) {
    }
}
