package game;

import java.awt.Rectangle;
import utilities.Clamp;
import utilities.Pair;
import view.ViewImpl;

public class Player extends Entity{
	
	private static final int WIDTH = ViewImpl.SCREEN_WIDTH / 10;
	private static final int HEIGHT = WIDTH;
	private int health = 100;
	private int shootCD;
	private int shield=0;
	
	private final GameImpl game;	
	
	
	/**
	 * standard constructor for the class player.
	 * @param id
	 * @param game
	 */
	public Player(final ID id, final GameImpl game) {
	    super(new Pair <Integer, Integer> (ViewImpl.SCREEN_WIDTH / 2, ViewImpl.SCREEN_HEIGHT / 4 * 3), 0, 0, id);
	    if (id == ID.PLAYER2) {
	        this.getPosition().setX(ViewImpl.SCREEN_WIDTH / 2);
	        this.getPosition().setY(ViewImpl.SCREEN_HEIGHT / 4);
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
	    this.getPosition().setX(Clamp.clamp(this.getPosition().getX(), WIDTH / 2, ViewImpl.SCREEN_WIDTH - WIDTH / 2));
	    if(game.getMode() == GameMode.MULTIPLAYER) {
	    	if (this.getID() == ID.PLAYER) {
		        this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), ViewImpl.SCREEN_HEIGHT / 2 + HEIGHT / 2, ViewImpl.SCREEN_HEIGHT - HEIGHT / 2));
		    } else {
		        this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), HEIGHT / 2, ViewImpl.SCREEN_HEIGHT / 2 - HEIGHT / 2));
		    }
	    } else {
	        this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), HEIGHT / 2, ViewImpl.SCREEN_HEIGHT - HEIGHT / 2));
	    }
	    this.setHitbox(new Rectangle(this.getPosition().getX() - WIDTH / 2, this.getPosition().getY() - HEIGHT / 2, WIDTH, HEIGHT));
	}
	
	/**
	 * returns the hps of the current player.
	 * @return
	 */
	public int getHealth() {
	    return this.health;
	}
	
	public void collide(final Entity entity) {
		if(game.getMode() == GameMode.SINGLEPLAYER) {
			if(this.shield==0) {
				this.health -= 5 * game.getLevel();
			} else if(this.shield>0&&this.shield<5*game.getLevel()) {
				int tempDamageOverShieldValue=5*game.getLevel()-this.shield;
				this.health-=tempDamageOverShieldValue;
				this.shield=0;
			} else {
				this.shield-=5*game.getLevel();
			}
			
		} else {
			this.health -= 20;
		}
		if(this.health <= 0) {
			this.setDead();
		}
	}
	
	/**
	 * resets the position of the player when a the level is changed.
	 */
	public void resetPosition() {
		this.setPosition(new Pair<Integer, Integer>(ViewImpl.SCREEN_WIDTH / 2, ViewImpl.SCREEN_HEIGHT / 2));
	}
	
	/**
	 * setter for the health value.
	 * @param hps
	 */
	public void setHealth(int hps) {
		this.health=hps;
	}
	
	/**
	 * setter for the shooting cd.
	 * @param cd
	 */
	public void setShotCD(int cd) {
		this.shootCD=cd;
	}
	
	/**
	 * getter for the shooting cd.
	 * @return
	 */
	public int getShotCD() {
		return this.shootCD;
	}
	
	/**
	 * setter for the shield.
	 * @param shieldAmount
	 */
	public void setShield(int shieldAmount) {
		this.shield=shieldAmount;
	}
	
	
}