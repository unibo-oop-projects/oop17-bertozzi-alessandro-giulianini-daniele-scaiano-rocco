
package game;

import java.awt.Rectangle;
import utilities.Clamp;
import utilities.Pair;
//import view.ViewImpl;

/**
 * creation of the player class extending entity.
 *
 */
public class Player extends Entity {

    private static final int DAMAGE_MULTIPLIER = 2;
    private static final int SHOT_DAMAGE = 5;
//    private static final int WIDTH = ViewImpl.SCREEN_WIDTH / 20;
//    private static final int HEIGHT = WIDTH  + WIDTH / 100;
    private static final int WIDTH = GameImpl.GAMEAREA_WIDTH / 20;
    private static final int HEIGHT = WIDTH + WIDTH / 100;
    private static final int DEFINITLY_NOT_SHOT_COOLDOWN = 20;
    private int health = 100;
    private int shootCD = DEFINITLY_NOT_SHOT_COOLDOWN;
    private int shotReadyIn;
    private int shield = 0;

    private final GameImpl game;

    /**
     * standard constructor for player class.
     * @param id 
     * @param game 
     */
    public Player(final ID id, final GameImpl game) {
//        super(new Pair<Integer, Integer>(ViewImpl.SCREEN_WIDTH / 2, ViewImpl.SCREEN_HEIGHT / 4 * 3), 0, 0, id);
        super(new Pair<Integer, Integer>(GameImpl.GAMEAREA_WIDTH / 2, GameImpl.GAMEAREA_HEIGHT / 4 * 3), 0, 0, id);
        if (id == ID.PLAYER2) {
//            this.getPosition().setX(ViewImpl.SCREEN_WIDTH / 2);
//            this.getPosition().setY(ViewImpl.SCREEN_HEIGHT / 4);
            this.getPosition().setX(GameImpl.GAMEAREA_WIDTH / 2);
            this.getPosition().setY(GameImpl.GAMEAREA_HEIGHT / 4);
        }
        this.game = game;
        setHitbox(new Rectangle(this.getPosition().getX(), this.getPosition().getY(), WIDTH, HEIGHT));
    }


    /**
     * updates the position of the player and checks if it's regular.
     */
    public void update() {
        this.getPosition().setX(this.getPosition().getX() + this.getVelocity().getX());
        this.getPosition().setY(this.getPosition().getY() + this.getVelocity().getY());
//        this.getPosition().setX(Clamp.clamp(this.getPosition().getX(), WIDTH / 2, ViewImpl.SCREEN_WIDTH - WIDTH / 2));
        this.getPosition().setX(Clamp.clamp(this.getPosition().getX(), WIDTH / 2, GameImpl.GAMEAREA_WIDTH - WIDTH / 2));
        if (game.getMode() == GameMode.MULTIPLAYER) {
            if (this.getID() == ID.PLAYER) {
//                this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), ViewImpl.SCREEN_HEIGHT / 2 + HEIGHT / 2, ViewImpl.SCREEN_HEIGHT - HEIGHT / 2));
                this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), GameImpl.GAMEAREA_HEIGHT / 2 + HEIGHT / 2, GameImpl.GAMEAREA_HEIGHT - HEIGHT / 2));

            } else {
//                this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), HEIGHT / 2, ViewImpl.SCREEN_HEIGHT / 2 - HEIGHT / 2));
                this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), HEIGHT / 2, GameImpl.GAMEAREA_HEIGHT / 2 - HEIGHT / 2));
            }
        } else {
//            this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), HEIGHT / 2, ViewImpl.SCREEN_HEIGHT - HEIGHT / 2));
            this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), HEIGHT / 2, GameImpl.GAMEAREA_HEIGHT - HEIGHT / 2));
        }
        this.setHitbox(new Rectangle(this.getPosition().getX() - WIDTH / 2, this.getPosition().getY() - HEIGHT / 2, WIDTH, HEIGHT));
    }

    /**
     * returns the hps of the current player.
     * @return health
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * does stuffs if the collide metod is invoked.
     * @param entity 
     */
    public void collide(final GameObject entity) {
        if (game.getMode() == GameMode.SINGLEPLAYER) {
            if (this.shield == 0) {
                this.health -= DAMAGE_MULTIPLIER * game.getLevel();
            } else if (this.shield > 0 && this.shield < DAMAGE_MULTIPLIER * game.getLevel()) {
                int tempDamageOverShieldValue = DAMAGE_MULTIPLIER * game.getLevel() - this.shield;
                this.health -= tempDamageOverShieldValue;
                this.shield = 0;
            } else {
                this.shield -= DAMAGE_MULTIPLIER * game.getLevel();
            }
        } else {
            if (this.shield == 0) {
                this.health -= SHOT_DAMAGE;
            } else if (this.shield > 0 && this.shield < SHOT_DAMAGE) {
                int tempDamageOverShieldValue = SHOT_DAMAGE - this.shield;
                this.health -= tempDamageOverShieldValue;
                this.shield = 0;
            } else {
                this.shield -= SHOT_DAMAGE;
            }
        }
        if (this.health <= 0) {
            this.setDead();
        }
    }

    /**
     * resets the position of the player when a the level is changed.
     */
    public void resetPosition() {
//        this.setPosition(new Pair<Integer, Integer>(ViewImpl.SCREEN_WIDTH / 2, ViewImpl.SCREEN_HEIGHT / 2));
        this.setPosition(new Pair<Integer, Integer>(GameImpl.GAMEAREA_WIDTH / 2, GameImpl.GAMEAREA_HEIGHT / 2));
    }

    /**
     * setter for the health value.
     * @param hps 
     */
    public void setHealth(final int hps) {
        this.health = hps;
    }

    /**
     * setter for the shooting cd.
     * @param cd 
     */
    public void setShotCD(final int cd) {
        this.shootCD = cd;
    }

    /**
     * getter for the shooting cd.
     * @return shootCD
     */
    public int getShotCD() {
        return this.shootCD;
    }

    /**
     * setter for the shield.
     * @param shieldAmount 
     */
    public void setShield(final int shieldAmount) {
        this.shield = shieldAmount;
    }

    /**
     * getter for the shield.
     * @return shield.
     */
    public int getShield() {
        return this.shield;
    }

    /**
     * sets the time it takes to the next shot to be ready.
     * @param time 
     */
    public void setShotReadyIn(final int time) {
        this.shotReadyIn = time;
    }

    /**
     * getter for the variable shotReadyIn.
     * @return shotReadyIn
     */
    public int getShotReadyIn() {
        return this.shotReadyIn;
    }


}
