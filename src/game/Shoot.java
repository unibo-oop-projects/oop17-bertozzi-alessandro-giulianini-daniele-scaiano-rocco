package game;

import java.awt.Rectangle;

import game.enemy.DirEnemy;
import game.enemy.InterfaceShoot;
import utilities.Pair;
import view.ViewImpl;

/**
 * 
 * @author Rocco Alessandro Scaiano
 *
 */
public class Shoot extends Entity implements InterfaceShoot{
	
	private final static ID id = ID.SHOOT;
	private DirEnemy dir;
	private Pair<Integer, Integer> vel;
	private final int stdVel = 2;
	private final GameImpl game;
	private final int WIDTH = 10;
	private final int HEIGHT = 15;
	
	/**
	 * Classic constructor for Shoot Class. {@link Shoot}
	 * @param enemyX Integer: Coordinate X of the enemy that called this class.
	 * @param enemyY Integer: Coordinate Y of the enemy that called this class.
	 * @param dir DirEnemy: Direction of the enemy that called this class.
	 * @param game GameImpl
	 */
	public Shoot(final Integer enemyX, final Integer enemyY, final DirEnemy dir, final GameImpl game) {
		super(new Pair<Integer, Integer>(enemyX, enemyY) , 0, 0, id);
		this.dir = dir;
		this.game = game;
		this.vel = new Pair<>(0, 0);
		whichVelocity();
		setVelocity(vel.getX(), vel.getY());
		setHitbox(new Rectangle(this.getPosition().getX() - (WIDTH/2), this.getPosition().getY() - (HEIGHT/2), WIDTH, HEIGHT));
	}
	
	/**
	 * Method to check the direction of the shot and to set the velocity.
	 */
	private void whichVelocity() {
		switch(dir){
			case UP: vel.setX(0);
			vel.setY(stdVel);
				break;
			case DOWN: vel.setX(0);
			vel.setY(-stdVel);
				break;
			case LEFT: vel.setX(-stdVel);
			vel.setY(0);
				break;
			case RIGHT: vel.setX(stdVel);
			vel.setY(0);
				break;
			case U_R: vel.setX(stdVel);
			vel.setY(stdVel);
				break;
			case U_L: vel.setX(-stdVel);
			vel.setY(stdVel);
				break;
			case D_R: vel.setX(stdVel);
			vel.setY(-stdVel);
				break;
			case D_L: vel.setX(-stdVel);
			vel.setY(-stdVel);
				break;
			default: 
				break;
		}
	}

	/**
	 * Method for update the shot's position.
	 */
	@Override
	public void update() {
		whichVelocity();
		this.setPosition(new Pair<Integer, Integer>(this.getPosition().getX() + vel.getX(), this.getPosition().getY() + vel.getY()));
		setHitbox(new Rectangle(this.getPosition().getX() - (WIDTH / 2), this.getPosition().getY() - (HEIGHT / 2), WIDTH, HEIGHT));
		if(this.getPosition().getY() >= ViewImpl.SCREEN_HEIGHT || this.getPosition().getY() < 0||this.getPosition().getX() >= ViewImpl.SCREEN_WIDTH||this.getPosition().getX() < 0) {
			this.setDead();
		}
	}

	/**
	 * Method to set dead the shots if they are on the another entity's position.
	 */
	@Override
	public void collide(final Entity entity) {
		this.setDead();
	}

}
