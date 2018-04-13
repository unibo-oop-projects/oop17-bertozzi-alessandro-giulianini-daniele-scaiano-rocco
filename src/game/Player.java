package game;

import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import utilities.Clamp;
import utilities.Pair;
import view.ViewImpl;

public class Player extends Entity{
	
	private static final int WIDTH = ViewImpl.SCREEN_WIDTH / 10;
	private static final int HEIGHT = WIDTH;
	private int health = 100;
	
	private final GameImpl game;	
	
	
	/**
	 * standard constructor for the class player.
	 * @param id
	 * @param game
	 */
	public Player(final ID id, final GameImpl game) {
	    super(new Pair <Double, Double> (ViewImpl.SCREEN_WIDTH / 2.0, ViewImpl.SCREEN_HEIGHT / 4.0 * 3.0), 0, 0, id);
	    if (id == ID.PLAYER2) {
	        this.getPosition().setX(ViewImpl.SCREEN_WIDTH / 2.0);
	        this.getPosition().setY(ViewImpl.SCREEN_HEIGHT / 4.0);
	    }
	    this.game = game;
	    setHitbox(new Rectangle2D.Double(this.getPosition().getX(), this.getPosition().getY(), WIDTH, HEIGHT));
	}
	
	
	/**
	 * updates the position of the player and checks if it's regular.
	 */
	public void update() {
	    this.getPosition().setX(this.getPosition().getX() + this.getVelocity().getX());
	    this.getPosition().setY(this.getPosition().getY() + this.getVelocity().getY());
	    this.getPosition().setX(Clamp.clamp(this.getPosition().getX(), WIDTH / 2, (double) ViewImpl.SCREEN_WIDTH - WIDTH / 2));
	    if(game.getMode() == GameMode.MULTIPLAYER) {
	    	if (this.getID() == ID.PLAYER) {
		        this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), (double) ViewImpl.SCREEN_HEIGHT / 2 + HEIGHT / 2, (double) ViewImpl.SCREEN_HEIGHT - HEIGHT / 2));
		    } else {
		        this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), HEIGHT / 2, (double) ViewImpl.SCREEN_HEIGHT / 2 - HEIGHT / 2));
		    }
	    } else {
	        this.getPosition().setY(Clamp.clamp(this.getPosition().getY(), HEIGHT / 2, (double) ViewImpl.SCREEN_HEIGHT - HEIGHT / 2));
	    }
	    this.setHitbox(new Rectangle2D.Double(this.getPosition().getX() - WIDTH / 2, this.getPosition().getY() - HEIGHT / 2, WIDTH, HEIGHT));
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
			this.health -= 5*game.getLevel();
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
		this.setPosition(new Pair<Double, Double>(ViewImpl.SCREEN_WIDTH / 2.0, ViewImpl.SCREEN_HEIGHT / 2.0));
	}
}