package game;

import java.awt.Window;
import java.awt.geom.Rectangle2D;

import utilities.Pair;
import view.ViewImpl;

public class Shoot extends Entity implements InterfaceShoot{
	
	private final static ID id = ID.SHOOT;
	private DirEnemy dir;
	private Pair<Integer, Integer> vel;
	private final int stdVel = 2;
	private final GameImpl game;
	private final int HIT = 10;

	public Shoot(final Integer enemyX, final Integer enemyY, final DirEnemy dir, final GameImpl game) {
		super(new Pair<Integer, Integer>(enemyX, enemyY) , 0, 0, id);
		this.dir = dir;
		this.game = game;
		whichVelocity();
		setVelocity(vel.getX(), vel.getY());
		setHitbox(new Rectangle2D.Double(this.getPosition().getX() - (HIT/2), this.getPosition().getY() - (HIT/2), HIT, HIT));
	}
	
	private void whichVelocity() {
		switch(dir) {
			case UP: vel.setX(0);
			vel.setY(stdVel);
				break;
			case DOWN: vel.setX(0);
			vel.setY(- stdVel);
				break;
			case LEFT: vel.setX(- stdVel);
			vel.setY(0);
				break;
			case RIGHT: vel.setX(stdVel);
			vel.setY(0);
				break;
			case U_R: vel.setX(stdVel);
			vel.setY(stdVel);
				break;
			case U_L: vel.setX(- stdVel);
			vel.setY(stdVel);
				break;
			case D_R: vel.setX(stdVel);
			vel.setY(- stdVel);
				break;
			case D_L: vel.setX(- stdVel);
			vel.setY(- stdVel);
				break;
			default: 
				break;
		}
	}

	@Override
	public void update() {
		whichVelocity();
		this.setPosition(this.getPosition().getX() + vel.getX(), this.getPosition().getY() + vel.getY());
		setHitbox(new Rectangle2D.Double(this.getPosition().getX() - (HIT/2), this.getPosition().getY() - (HIT/2), HIT, HIT));
		if(this.getPosition().getY() >= ViewImpl.SCREEN_HEIGHT||this.getPosition().getY() < 0||this.getPosition().getX() >= ViewImpl.SCREEN_WIDTH||this.getPosition().getX() < 0) {
			this.setDead();
		}
	}

	@Override
	public void collide(final Entity entity) {
		this.setDead();
	}

}
