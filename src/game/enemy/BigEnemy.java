package game.enemy;

import java.util.Random;

import game.Entity;
import game.GameImpl;
import game.ID;
import utilities.Pair;
import view.ViewImpl;

public class BigEnemy extends AbstractEnemy implements InterfaceEnemy{

	private static final int HIT = 100;
	private static final ID id = ID.BIG_ENEMY;
	private static final int VEL = 1;
	private static final int timeshot = 1;
	private int shotgun = 0;
	private int count = 0;
	private int life = 10;
	private boolean done;
	private DirEnemy dir;
	private Random ran;
	private GameImpl game;
	
	/**
	 * Classic constructor for {@link BigEnemy}.
	 * @param game
	 */
	public BigEnemy(GameImpl game) {
		super(new Pair<Integer, Integer>(0,0), VEL, VEL, id, HIT);
		this.game = game;
		this.done = false;
		ran = new Random();
		dir = randomMoviment();
	}
	
	/**
	 * Method of {@link InterfaceBigEnemy}.
	 */
	@Override
	public AbstractEnemy createThisEnemy() {
		createEnemy();
		setHitbox();
		return this;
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
		if (count == 100) {
			dir = randomMoviment();
			Moviment(dir);
			count = 0;
		}
		else {
			count++;
			Moviment(dir);
			dir = checkPosition(dir);
		}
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

	/**
	 * Method for move the enemy.
	 */
	@Override
	public DirEnemy randomMoviment() {
		if (ran.nextBoolean()) {
			if (ran.nextBoolean()) {
				dir = DirEnemy.RIGHT;
				//this.getPosition().setX(this.getPosition().getX() + VEL);
			}
			else {
				dir  = DirEnemy.LEFT;
				//this.getPosition().setX(this.getPosition().getX() - VEL);
			}
		}
		else if (ran.nextBoolean()) {
			dir = DirEnemy.UP;
			//this.getPosition().setY(this.getPosition().getY() + VEL);
		}
		else {
			dir = DirEnemy.DOWN;
			//this.getPosition().setY(this.getPosition().getY() - VEL);
		}
		//setHitbox();
		//checkPosition();
		return dir;
	}

	@Override
	public void followPlayer() {
	}
}
