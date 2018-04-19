package game.buffs;

import controller.GameLoop;

/**
 * Defines the type of the power up.
 */
public enum PowerUpType {
    /**
     * Regenerates some health to the player.
     */
    HEALTH_RECOVERY(false, 1),
    /**
     * Speeds ups the player.
     */
    SPEED_BOOST(true, PowerUp.POWER_UP_LIFETIME),
    /**
     * Increase the fire rate of the player.
     */
    FIRE_RATE_BOOST(false, PowerUp.POWER_UP_LIFETIME),
    /**
     * Protects the player from some damage.
     */
    SHIELD(true, PowerUp.POWER_UP_LIFETIME),
    /**
     * I don't want to tell what this does. Get one and you'll see.
     * Caution. It's a nuclear weapon.
     */
    NUKE(false, GameLoop.FPS * 10),
    /**
     * I don't want to tell what this does. Get one and you'll see.
     * It's suddenly cold isn't it.
     */
    FREEZE(false, PowerUp.POWER_UP_LIFETIME / 2);

    private final boolean requiringUpdate;
    private final int lifetime;

    /**
     * @param requiringUpdate whether this buff needs to be updated at every cycle of the gameLoop
     */
    PowerUpType(final boolean requiringUpdate, final int lifetime) {
        this.requiringUpdate = requiringUpdate;
        this.lifetime = lifetime;
    }

    /**
     * @return whether this buff needs to be updated at every cycle of the gameLoop
     */
    public final boolean isRequiringUpdate() {
        return this.requiringUpdate;
    }

    /**
     * @return the lifetime of this entity
     */
    public final int getLifetime() {
        return this.lifetime;
    }
}
