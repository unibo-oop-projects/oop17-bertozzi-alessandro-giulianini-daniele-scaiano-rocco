package game;

import java.awt.Window;
import java.awt.geom.Rectangle2D;

import utilities.Pair;

public class Shoot extends Entity implements InterfaceShoot{
	
	private static final ID id = ID.SHOOT;
	private DirEnemy dir;
	private Double posX;
	private Double posY;
	private Double velX;
	private Double velY;
	private static final Double stdVel = 1.0;
	private Window window;
	private GameImpl game;
	private final static int HIT = 10;

	public Shoot(Double enemyX, Double enemyY, DirEnemy dir, GameImpl game) {
		super(new Pair<Double,Double>(enemyX, enemyY) , 0, 0, id);
		this.dir = dir;
		this.posX = enemyX;
		this.posY = enemyY;
		this.game = game;
		setHitbox(new Rectangle2D.Double(this.getPosition().getX() - (HIT/2), this.getPosition().getY() - (HIT/2), HIT, HIT));
		whichVelocity();
		setVelocity(velX, velY);
	}
	
	private void whichVelocity() {
		switch(dir) {
			case UP: velX = 0.0;
			velY = stdVel;
				break;
			case DOWN: velX = 0.0;
			velY = - stdVel;
				break;
			case LEFT: velX = - stdVel;
			velY = 0.0;
				break;
			case RIGHT: velX = stdVel;
			velY = 0.0;
				break;
			case U_R: velX = stdVel;
			velY = stdVel;
				break;
			case U_L: velX = - stdVel;
			velY = stdVel;
				break;
			case D_R: velX = stdVel;
			velY = - stdVel;
				break;
			case D_L: velX = - stdVel;
			velY = - stdVel;
				break;
			default: 
				break;
		}
	}

	@Override
	public void update() {
		posX += velX;
		posY += velY;
		setPosition(new Pair<Double, Double>(posX, posY));
		setHitbox(new Rectangle2D.Double(this.getPosition().getX() - (HIT/2), this.getPosition().getY() - (HIT/2), HIT, HIT));
		if(this.posY >= window.getHeight()||this.posY < 0||this.posX >= window.getWidth()||this.posX < 0) {
			game.getShoots().remove(this);
		}
	}

	@Override
	public void collide(Entity entity) {
		if (entity.getID() != ID.BASIC_ENEMY && entity.getID() != ID.SHOOT) {
			this.setDead();
		}
	}

}
