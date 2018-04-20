package game.enemy;

import java.util.Random;

import game.Entity;
import game.GameImpl;
import game.ID;
import utilities.Pair;
import view.ViewImpl;

public class BasicEnemy extends AbstractEnemy implements InterfaceEnemy{

	private static final int HIT = 60;
	private static final ID id = ID.BASIC_ENEMY;
	private static final int VEL = 2;
	private static final int timeshot = 75;
	private int shotgun = 0;
	private int life = 3;
	private boolean done;
	private DirEnemy dir;
	private Random ran;
	private GameImpl game;
	
	/**
	 * Classic constructor for {@link BasicEnemy}.
	 * @param game
	 */
	public BasicEnemy(GameImpl game) {
		super(new Pair<Integer, Integer>(0,0), VEL, VEL, id, HIT);
		this.game = game;
		this.done = false;
		ran = new Random();
	}
	
	/**
	 * Method of {@link InterfaceBasicEnemy}.
	 */
	@Override 
	public AbstractEnemy createThisEnemy() {
		createEnemy();
		setHitbox();
		return this;
	}

	/**
	 * Method for move the enemy.
	 */
	@Override
	public void randomMoviment() {
		if (ran.nextBoolean()) {
			if (ran.nextBoolean()) {
				dir = DirEnemy.RIGHT;
				this.getPosition().setX(this.getPosition().getX() + VEL);
			}
			else {
				dir  = DirEnemy.LEFT;
				this.getPosition().setX(this.getPosition().getX() - VEL);
			}
		}
		else if (ran.nextBoolean()) {
			dir = DirEnemy.UP;
			this.getPosition().setY(this.getPosition().getY() + VEL);
		}
		else {
			dir = DirEnemy.DOWN;
			this.getPosition().setY(this.getPosition().getY() - VEL);
		}
		setHitbox();
		checkPosition();
	}
	
	/**
	 * Method for check the position of enemy.
	 */
	private void checkPosition() {
		if (this.getPosition().getX() - HIT <= 0) {
			this.getPosition().setX(this.getPosition().getX() + HIT);
		}
		else if (this.getPosition().getX() + HIT >= ViewImpl.SCREEN_WIDTH) {
			this.getPosition().setX(this.getPosition().getX() - HIT);
		}
		else if (this.getPosition().getY() - HIT <= 0) {
			this.getPosition().setY(this.getPosition().getY() + HIT);
		}
		else if (this.getPosition().getY() + HIT >= ViewImpl.SCREEN_HEIGHT) {
			this.getPosition().setY(this.getPosition().getY() - HIT);
		}
		setHitbox();
	}
	
	/**
	 * @Override method of {@link Entity}.
	 */
	@Override
	public void update() {
		shotgun++;
		if (!done) {
			deleteList();
			done = true;
		}
		randomMoviment();
		if (checkShotgun(shotgun, timeshot)) {
			createShot(dir, game);
			shotgun = 0;
		}
	}
	
	/**
	 * @Override method of {@link Entity}.
	 */
	@Override
	public void collide(Entity entity) {
		switch(entity.getID()) {
		case SMART_ENEMY: case BASIC_ENEMY: case BIG_ENEMY: case FAST_ENEMY: case SHOOT:
			break;
		default: 
			life--;
		}
		if (life == 0) {
			this.setDead();
		}
	}

	@Override
	public void followPlayer() {
		// TODO Auto-generated method stub
	}
	
	
}
