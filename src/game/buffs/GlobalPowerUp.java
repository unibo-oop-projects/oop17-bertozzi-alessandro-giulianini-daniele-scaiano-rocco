package game.buffs;

import java.awt.Rectangle;

import game.GameImpl;
import game.ID;
import utilities.Pair;
import view.ViewImpl;

/**
 *
 */
public final class GlobalPowerUp extends PowerUp {

    private GameImpl game;

    /**
     * @param id 
     * @param position 
     * @param velocityX 
     * @param velocityY 
     * @param type 
     */
    public GlobalPowerUp(final ID id, final Pair<Integer, Integer> position, final int velocityX, final int velocityY, final PowerUpType type) {
        super(id, position, velocityX, velocityY, type);
    }

    @Override
    protected void applyEffect() {
        if (this.getType().equals(PowerUpType.NUKE)) {
            this.game.setNuke();
        } else {
            this.game.setFreeze();
        }
    }

    /**
     * @param game the game this powerUps need to be applied to
     */
    public void setGame(final GameImpl game) {
        this.game = game;
    }

    @Override
    public void reset() {
        if (this.getType().equals(PowerUpType.FREEZE)) {
            this.game.setFreeze();
        } else {
            this.game.setNuke();
            this.game.getEnemies().get().forEach(e -> e.setDead());
        }
    }

    @Override
    protected void setState() {
        if (this.getTimeLeft() == this.getType().getLifetime()) {
            this.setPosition(new Pair<>(0, 0));
            this.setVelocity(0, 0);
//            this.setHitbox(new Rectangle(0, 0, ViewImpl.SCREEN_WIDTH, ViewImpl.SCREEN_HEIGHT));
            this.setHitbox(new Rectangle(0, 0, GameImpl.GAMEAREA_WIDTH, GameImpl.GAMEAREA_HEIGHT));
        }
    }
}
