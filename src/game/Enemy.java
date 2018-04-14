package game;

import java.awt.Toolkit;
import java.awt.geom.Rectangle2D;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

import game.ID;
import game.Position;
import utilities.Pair;
import view.ViewImpl;
import game.Player;

public class Enemy extends Entity implements InterfaceEnemy{

	private final static int WIDTH_X = ViewImpl.SCREEN_WIDTH; 
	private final static int HEIGHT_Y = ViewImpl.SCREEN_HEIGHT; 
	private final static int VSHOOT = 75;
	private final static ID id = ID.BASIC_ENEMY;
	private final static int VEL = 1;
	private final static int HIT = 50;
	private DirEnemy dir = null;
	private final GameImpl game;
	private final InterfaceModelEnemy model;
	private static double N = 0.0; 
	private boolean done = true;
	private int shootGun = 0;
	
	public Enemy(final GameImpl game) {
		super(null, VEL, VEL, id);
		if (done) 
			done = false;
		this.game = game;
		model = new ModelEnemy();
		createEnemy();
		setHitbox(new Rectangle2D.Double(this.getPosition().getX() - (HIT/2), this.getPosition().getY() - (HIT/2), HIT, HIT));
	}
	
	private void createEnemy() {
		do {
			N = ThreadLocalRandom.current().nextDouble(0, WIDTH_X);
		} while ((N > WIDTH_X /3 && N < (WIDTH_X * 2) /3) || model.busyX((int)N) );	
		model.addNumber(true, (int)N);
		this.getPosition().setX((int)N);
		do {
			N = ThreadLocalRandom.current().nextDouble(0, HEIGHT_Y);
		} while ((N > HEIGHT_Y/4 && N < (HEIGHT_Y * 3) /4) || model.busyY((int)N) );	
		this.getPosition().setY((int)N);
	}

	private void deleteList() {
		model.deleteList();
		done = true;
		dir = null;
		shootGun = 0;
	}

	@Override
	public void update() {
		if (!done)
			deleteList();
		followPlayer();
		if (checkShootGun()) 
			createShoot();
		}

	@Override
	public void collide(final Entity entity) {
		this.setDead();
	}
	
	private void createShoot() {
		switch(dir) {
		case UP: game.getShoots().add(new Shoot(this.getPosition().getX(), this.getPosition().getY() + VEL, dir, game));
			break;
		case DOWN: game.getShoots().add(new Shoot(this.getPosition().getX(), this.getPosition().getY() - VEL, dir, game));;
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

	private boolean checkShootGun() {
		if (shootGun % VSHOOT == 0) {
			shootGun = 0;
			return true;
		}
		else
			return false;
	}
	
	private void followPlayer() {
		dir = null;
		shootGun++;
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
			setHitbox(new Rectangle2D.Double(this.getPosition().getX() - (HIT/2), this.getPosition().getY() - (HIT/2), HIT, HIT));
	}

}
