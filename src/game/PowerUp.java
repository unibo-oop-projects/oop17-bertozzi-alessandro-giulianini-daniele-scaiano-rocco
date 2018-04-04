package game;

/**
 *
 */
public final class PowerUp extends PassiveEntity {

    BuffingStrategy strategy;
    Buff buff;
    
    /**
     * @param id 
     * @param position 
     */
    public PowerUp(final ID id, final Position position, final BuffingStrategy strategy) {
        super(id, position);
        this.strategy = strategy;
    }
    @Override
    public void update() {
    }
    
    public void applyBuff(final Player player, final int Level) {
        if (this.buff.equals()) {
            player.setVelocity * strategy.getMultiplier();
        }
    }

}
