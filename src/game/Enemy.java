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
	private final static int WIDTH_X = ViewImpl.SCREEN_WIDTH; // numero minimo da estrarre
	private final static int HEIGHT_Y = ViewImpl.SCREEN_HEIGHT; // numero massimo da estrarre
	private static Random ram; // variabile per numeri random
	private static double N = 0.0; // inizializzazione della variabile in cui inserire il numero random
	private List<Double> listEnemyX;
	private List<Double> listEnemyY;
	private double xEnemy;
	private double yEnemy;
	private final static ID id = ID.BASIC_ENEMY;
	private DirEnemy dir = null;
	private Player player;
	private Pair<Double, Double> playerPosition;
	private final static int vel = 1;
	private GameImpl game;
	private InterfaceModelEnemy model;
	private final static int HIT = 50;
	private boolean done = true;
	private Double shootGun = 0.0;
	
	public Enemy(Player player, GameImpl game) {
		super(null, vel, vel, id);
		if (done) 
			done = false;
		listEnemyX = new LinkedList<>();
		listEnemyY = new LinkedList<>();
		this.player = player;
		this.game = game;
		playerPosition = player.getPosition();
		ram = new Random();
		model = new ModelEnemy();
		createEnemy();
		setHitbox(new Rectangle2D.Double(this.getPosition().getX() - (HIT/2), this.getPosition().getY() - (HIT/2), HIT, HIT));
	}
	
	private void createEnemy() {
		do {
			N = ThreadLocalRandom.current().nextDouble(0, WIDTH_X);
		} while ((N > WIDTH_X /3 && N < (WIDTH_X * 2) /3) || model.busyX(N) );	
		listEnemyX.add(N);
		xEnemy = N;
		do {
			N = ThreadLocalRandom.current().nextDouble(0, HEIGHT_Y);
		} while ((N > HEIGHT_Y/4 && N < (HEIGHT_Y * 3) /4) || model.busyY(N) );	
		listEnemyY.add(N);
		yEnemy = N;
		setPosition(new Pair<Double, Double>(xEnemy, yEnemy));
	}

	private void deleteList() {
		listEnemyX.clear();
		listEnemyY.clear();
		done = true;
		dir = null;
		shootGun = 0.0;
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
	public void collide(Entity entity) {
		switch(entity.getID()) {
		case BASIC_ENEMY: case SHOOT: 
			break;
		default : this.setDead();
			break;
		}
	}
	
	private void createShoot() {
		switch(dir) {
		case UP: game.getShoots().add(new Shoot(xEnemy, yEnemy + vel, dir, game));
			break;
		case DOWN: game.getShoots().add(new Shoot(xEnemy, yEnemy - vel, dir, game));;
			break;
		case LEFT: game.getShoots().add(new Shoot(xEnemy - vel, yEnemy, dir, game));
			break;
		case RIGHT: game.getShoots().add(new Shoot(xEnemy + vel, yEnemy, dir, game));
			break;
		case U_R: game.getShoots().add(new Shoot(xEnemy + vel, yEnemy + vel, dir, game));
			break;
		case U_L: game.getShoots().add(new Shoot(xEnemy - vel, yEnemy + vel, dir, game));
			break;
		case D_R: game.getShoots().add(new Shoot(xEnemy + vel, yEnemy - vel, dir, game));
			break;
		case D_L: game.getShoots().add(new Shoot(xEnemy - vel, yEnemy - vel, dir, game));
			break;
		default: 
			break;
	}
		
	}

	private boolean checkShootGun() {
		if (shootGun % 25 == 0) {
			shootGun = 0.0;
			return true;
		}
		else
			return false;
	}
	
	private void followPlayer() {
		dir = null;
		playerPosition = player.getPosition();
		shootGun++;
		int kingX = playerPosition.getX().intValue();
		int kingY = playerPosition.getY().intValue();
			//if ((int)xEnemy + 40 <= kingX && (int)xEnemy - 40 >= kingX) {
		if ((int)xEnemy == kingX) {
				if (kingY >= yEnemy) {
					yEnemy += vel;
					dir = DirEnemy.UP;
				}
				else {
					yEnemy -= vel;
					dir = DirEnemy.DOWN;
				}
			}
			//else if ((int)yEnemy + 40 <= kingY && (int)yEnemy - 40 >= kingY) {
		else if ((int)yEnemy == kingY) {
				if (kingX > xEnemy) {
					xEnemy += vel;
					dir = DirEnemy.RIGHT;
				}
				else {
					xEnemy -= vel;
					dir = DirEnemy.LEFT;
				}
			}
			else {
				if (kingY > yEnemy) {
					yEnemy += vel;
					if (kingX > xEnemy) {
						xEnemy += vel;
						dir = DirEnemy.U_R;
					}
					else {
						xEnemy -= vel;
						dir = DirEnemy.U_L;
					}
				}
				else {
					yEnemy -= vel;
					if (kingX > xEnemy) {
						xEnemy += vel;
						dir = DirEnemy.D_R;
					}
					else {
						xEnemy -= vel;
						dir = DirEnemy.D_R;
					}
				}
			}
			setPosition(new Pair<Double, Double>(xEnemy, yEnemy));
			setHitbox(new Rectangle2D.Double(this.getPosition().getX() - (HIT/2), this.getPosition().getY() - (HIT/2), HIT, HIT));
	}

}
