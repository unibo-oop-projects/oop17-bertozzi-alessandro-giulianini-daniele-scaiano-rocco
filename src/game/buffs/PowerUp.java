package game.buffs;

import java.awt.Rectangle;

import game.Entity;
import game.ID;
import game.Player;
import utilities.Pair;
import view.ViewImpl;

/**
 *
 */
public abstract class PowerUp extends Entity {

    /**
     * The standard lifetime of a powerUp.
     */
    public static final int POWER_UP_LIFETIME = 600;
    /**
     * Width of a powerUp.
     */
    public static final int WIDTH = 50;
    /**
     * Height of a powerUp.
     */
    public static final int HEIGHT = 50;

    private final PowerUpType type;
    private Timer timer;
    private boolean activated;
    private Player player;

    /**
     * @param id 
     * @param position 
     * @param velocityX the velocity along the x axis
     * @param velocityY the velocity along the y axis
     * @param type the kind of buff this is

     */
    public PowerUp(final ID id, final Pair<Integer, Integer> position, final int velocityX, final int velocityY, final PowerUpType type) {
        super(position, velocityX, velocityY, id);
        this.type = type;
        this.activated = false;
        this.timer = new TimerImpl(0);
    }

    @Override
    public final void update() {
        if (!this.activated) {
            this.getPosition().setX(this.getPosition().getX() + this.getVelocity().getX());
            this.getPosition().setY(this.getPosition().getY() + this.getVelocity().getY());
            this.setHitbox(new Rectangle(this.getPosition().getX() - WIDTH / 2, this.getPosition().getY() - HEIGHT / 2, WIDTH, HEIGHT));
            this.bounce();
        } else {
            this.setState();
            if (!this.timer.isEnded()) {
                timer.tick();
                this.applyBuff();
            } else {
                this.reset();
                this.setDead();
            }
        }
    }

    /**
     * Sets the position and the hitbox of the powerUp after it's activation.
     */
    protected abstract void setState();

    /**
     * Resets everything to the original state.
     */
    public abstract void reset();

    /**
     * This method makes the powerUp bounce when it hits a border.
     * The code was taken from {@link BouncingObstacle}.
     */
    private void bounce() {
        if (this.getPosition().getX() + this.getHitbox().getWidth() / 2 > ViewImpl.SCREEN_WIDTH
                || this.getPosition().getX() - this.getHitbox().getWidth() / 2 <= 0) {
            this.setVelocity(-this.getVelocity().getX(), this.getVelocity().getY());
        }
        if (this.getPosition().getY() + this.getHitbox().getHeight() / 2 > ViewImpl.SCREEN_HEIGHT
                || this.getPosition().getY() - this.getHitbox().getHeight() / 2 <= 0) {
            this.setVelocity(this.getVelocity().getX(), -this.getVelocity().getY());
        }
    }

    private void applyBuff() {
        if (!this.activated || this.getType().isRequiringUpdate()) {
            this.applyEffect();
            this.activated = true;
        }
    }

    /**
     * Applies the effect of this powerUp.
     */
    protected abstract void applyEffect();

    /**{@link game.Entity#collide()}. */
    @Override
    public void collide(final Entity entity) {
        if (entity instanceof Player) {
            this.player = (Player) entity;
            this.activated = true;
            this.timer = new TimerImpl(POWER_UP_LIFETIME);
            this.setPosition(entity.getPosition());
            this.setHitbox(entity.getHitbox());
        }
    }

    /**
     * Makes the timer tick. Must be called once every gameLoop cycle.
     */
    public final void tick() {
        this.timer.tick();
    }

    /**
     * @return whether the timer is ended
     */
    public final boolean isEnded() {
        return this.timer.isEnded();
    }

    /**
     * @return the type of this powerUp
     */
    public final PowerUpType getType() {
        return this.type;
    }

    /**
     * @return the entity that got this powerUp
     */
    public final Player getEntityToBuff() {
        return this.player;
    }

    /**
     * @return the time left until this powerUp expires
     */
    public final int getTimeLeft() {
        return this.timer.getTimeLeft();
    }

    /**
     * @return whether this powerUp has been activated
     */
    public final boolean isActivated() {
        return this.activated;
    }
}
