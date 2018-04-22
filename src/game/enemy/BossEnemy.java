package game.enemy;

import java.util.Random;

import game.Entity;
import game.GameImpl;
import game.ID;
import game.Player;
import utilities.Pair;
import view.ViewImpl;

public class BossEnemy extends AbstractEnemy implements InterfaceEnemy{
	
	private static final int HIT = ViewImpl.SCREEN_HEIGHT / 3;
	private static final ID id = ID.BOSS_ENEMY;
	private static final int VEL = 1;
	private static final int timeshot = 125;
	private int shotgun = 0;
	private int life = 0;
	private boolean done;
	private DirEnemy dir;
	private Random ran;
	private GameImpl game;

	/**
	 * Classic constructor for {@link BigEnemy}.
	 * @param game
	 */
	public BossEnemy(final GameImpl game) {
		super(new Pair<Integer, Integer>(0, 0), VEL, VEL, id, HIT);
		this.game = game;
		this.life = game.getLevel();
		this.done = false;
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
	 * Method to follow the player {@link Player}.
	 */
	@Override
	public void followPlayer() {
		dir = null;
		shotgun++;
		int kingX = game.getPlayer().get(0).getPosition().getX().intValue();
		int kingY = game.getPlayer().get(0).getPosition().getY().intValue();
		if (this.getPosition().getX() == kingX) {
				if (kingY >= this.getPosition().getY()) {
					this.getPosition().setY(this.getPosition().getY() + VEL);
					dir = DirEnemy.UP;
				}
				else {
					this.getPosition().setY(this.getPosition().getY() - VEL);
					dir = DirEnemy.DOWN;
				}
			}
		else if (this.getPosition().getY() == kingY) {
				if (kingX > this.getPosition().getX()) {
					this.getPosition().setX(this.getPosition().getX() + VEL);
					dir = DirEnemy.RIGHT;
				}
				else {
					this.getPosition().setX(this.getPosition().getX() - VEL);
					dir = DirEnemy.LEFT;
				}
			}
			else {
				if (kingY > this.getPosition().getY()) {
					this.getPosition().setY(this.getPosition().getY() + VEL);
					if (kingX > this.getPosition().getX()) {
						this.getPosition().setX(this.getPosition().getX() + VEL);
						dir = DirEnemy.U_R;
					}
					else {
						this.getPosition().setX(this.getPosition().getX() - VEL);
						dir = DirEnemy.U_L;
					}
				}
				else {
					this.getPosition().setY(this.getPosition().getY() - VEL);
					if (kingX > this.getPosition().getX()) {
						this.getPosition().setX(this.getPosition().getX() + VEL);
						dir = DirEnemy.D_R;
					}
					else {
						this.getPosition().setX(this.getPosition().getX() - VEL);
						dir = DirEnemy.D_R;
					}
				}
			}
			setHitbox();
	}
	
	/**
	 * Method for update the enemi's position.
	 */
	@Override
	public void update() {
		shotgun++;
		if (!done) {
			deleteList();
			done = true;
		}
		followPlayer();
		if (checkShotgun(shotgun, timeshot)) {
			createShot(dir, game);
			shotgun = 0;
		}
	}
	
	/**
	 * Method to set dead the enemies if they are on the another entity's position.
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
	public DirEnemy randomMoviment() {
		return null;
	}
}
