package game.enemy;

import java.awt.Rectangle;

import game.Entity;
import game.GameImpl;
import game.ID;
import game.Player;
import utilities.Pair;
import view.ViewImpl;

public class SmartEnemy extends AbstractEnemy implements InterfaceEnemy{

	private static final int VEL = 1;
	private static final ID id = ID.SMART_ENEMY;
	private static final int HIT = ViewImpl.SCREEN_HEIGHT / 12;
	private boolean done;
	private static final int timeShot = 75;
	private int life = 3;
	private int shotgun = 0;
	private DirEnemy dir;
	private GameImpl game;
	
	/**
	 * Classic Constructor of {@link SmartEnemy}.
	 * @param game
	 */
	public SmartEnemy(GameImpl game) {
		super(new Pair<Integer, Integer>(0, 0), VEL, VEL, id, HIT);
		this.game = game;
		this.done = false;
	}
	
	/**
	 * Method of {@link InterfacSmartcEnemy}.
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
		if (checkShotgun(shotgun, timeShot)) {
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
