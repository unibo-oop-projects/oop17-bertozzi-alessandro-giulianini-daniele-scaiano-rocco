package game.enemy;

import java.awt.Rectangle;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

import game.Entity;
import game.GameImpl;
import game.ID;
import utilities.Pair;
import view.ViewImpl;

/**
 * 
 *
 */
public abstract class AbstractEnemy extends Entity{
	
	private double number = 0.0;
	private static final int WIDTH_X = ViewImpl.SCREEN_WIDTH;
	private static final int HEIGHT_Y = ViewImpl.SCREEN_HEIGHT;
	private int HIT;
	private boolean done;
	private InterfaceModelEnemy model;
	private GameImpl game;
	private static int VEL;

	/**
	 * Classic constructor for {@link AbstractEnemy}.
	 * @param position : Position of the enemy.
	 * @param velocityX : Velocity's coordinate x.
	 * @param velocityY : Velocity's coordinate y.
	 * @param id : ID of the enemy.
	 * @param HIT : size of the Hitbox.
	 */
	public AbstractEnemy(final Pair<Integer, Integer> position, final int velocityX, final int velocityY, final ID id, final int HIT) {
		super(position, velocityX, velocityY, id);
		this.VEL = velocityX;
		this.HIT = HIT;
		done = false;
		model = new ModelEnemy(HIT);
	}
	
	/**
	 * Method to create the enemi's coordinate X and Y.
	 */
	protected AbstractEnemy createEnemy() {
		do {
			number = ThreadLocalRandom.current().nextDouble(0, WIDTH_X);
		} while ((number > WIDTH_X / 3 && number < (WIDTH_X * 2) / 3) || model.busyX((int)number));	
		model.addNumber(true, (int)number);
		this.getPosition().setX((int)number);
		do {
			number = ThreadLocalRandom.current().nextDouble(0, HEIGHT_Y);
		} while ((number > HEIGHT_Y / 4 && number < (HEIGHT_Y * 3) / 4) || model.busyY((int)number));	
		this.getPosition().setY((int)number);
		return this;
	}
	
	/**
	 * Method to delete the list in {@link ModelEnemy}.
	 */
	protected void deleteList() {
		if(!done) {
			model.deleteList();
			done = true;
		}
	}

	/**
	 * Method for set the hitbox.
	 */
	protected void setHitbox() {
		setHitbox(new Rectangle(this.getPosition().getX() - (HIT/2), this.getPosition().getY() - (HIT/2), HIT, HIT));
	}
	
	/**
	 * Method to create the enemi's shots with {@link Shoot}.
	 */
	protected void createShot(final DirEnemy dir, GameImpl game) {
		this.game = game;
		switch (dir) {
		case UP: game.getShoots().add(new Shoot(this.getPosition().getX(), this.getPosition().getY() + VEL, dir, game));
			break;
		case DOWN: game.getShoots().add(new Shoot(this.getPosition().getX(), this.getPosition().getY() - VEL, dir, game));
			break;
		case LEFT: game.getShoots().add(new Shoot(this.getPosition().getX() - VEL, this.getPosition().getY(), dir, game));
			break;
		case RIGHT: game.getShoots().add(new Shoot(this.getPosition().getX() + VEL, this.getPosition().getY(), dir, game));
			break;
		case U_R: game.getShoots().add(new Shoot(this.getPosition().getX() + VEL, this.getPosition().getY() + VEL, dir, game));
			break;
		case U_L: game.getShoots().add(new Shoot(this.getPosition().getX() - VEL, this.getPosition().getY() + VEL, dir, game));
			break;
		case D_R: game.getShoots().add(new Shoot(this.getPosition().getX() + VEL, this.getPosition().getY() - VEL, dir, game));
			break;
		case D_L: game.getShoots().add(new Shoot(this.getPosition().getX() - VEL, this.getPosition().getY() - VEL, dir, game));
			break;
		default: 
			break;
		}
	}
	
	/**
	 * Method to check the variable shootGun.
	 * @return boolean: true if the shot {@link Shoot} can be create, false otherwise.
	 */
	protected boolean checkShotgun(int shotgun, int timeShot) {
		if (shotgun % timeShot == 0) {
			return true;
		}
		else {
			return false;
		}
	}
	
}
