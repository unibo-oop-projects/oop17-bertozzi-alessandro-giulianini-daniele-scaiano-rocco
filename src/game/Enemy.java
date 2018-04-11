package game;

import java.awt.Toolkit;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

import game.ID;
import game.Position;
import utilities.Pair;
import view.ViewImpl;
import game.Player;


//prendere da view
public class Enemy extends Entity {
	private final static int WIDTH_X = ViewImpl.SCREEN_WIDTH; // numero minimo da estrarre
	private final static int HEIGHT_Y = ViewImpl.SCREEN_HEIGHT; // numero massimo da estrarre
	private static Random ram; // variabile per numeri random
	private static double N = 0.0; // inizializzazione della variabile in cui inserire il numero random
	private List<Double> listEnemyX;
	private List<Double> listEnemyY;
	private Double xEnemy;
	private Double yEnemy;
	private final static ID id = ID.BASIC_ENEMY;
	private Player player;
	private Pair<Double, Double> playerPosition;
	private final static Double vel = 10.0;
	private GameImpl game;
	private boolean done = false;
	private final static Double sizePitcure = 12.0;
	
	public Enemy(/*int nEnemy,*/ Player player, GameImpl game) {
		super(null, vel, vel, id);
		if (done) 
			done = false;
		listEnemyX = new LinkedList<>();
		listEnemyY = new LinkedList<>();
		this.player = player;
		this.game = game;
		playerPosition = player.getPosition();
		ram = new Random();
		createEnemy();
	}
	
	private void createEnemy() {
		do {
			N = ThreadLocalRandom.current().nextDouble(0, WIDTH_X);
		} while ((N > WIDTH_X /3 && N < (WIDTH_X * 2) /3) || busyX(N) );	
		listEnemyX.add(N);
		xEnemy = N;
		do {
			N = ThreadLocalRandom.current().nextDouble(0, HEIGHT_Y);
		} while ((N > HEIGHT_Y/4 && N < (HEIGHT_Y * 3) /4) || busyY(N) );	
		listEnemyY.add(N);
		yEnemy = N;
		//setPosition(new Pair<Double, Double>(listEnemyX.get(j), listEnemyY.get(j)));
		setPosition(new Pair<Double, Double>(xEnemy, yEnemy));
		//j++;
		//done = true;
	}

	private void deleteList() {
		listEnemyX.clear();
		listEnemyY.clear();
		done = true;
	}

	private boolean busyX(double n2) {
		for (Double x : listEnemyX) {
			if (x == n2 || (x >= n2 - sizePitcure && x <= n2 + sizePitcure ))
				return true;
		}
		return false;
	}
	
	private boolean busyY(Double n2) {
		for (Double x : listEnemyX) {
			if (x == n2 || (x >= n2 - sizePitcure && x <= n2 + sizePitcure ))
				return true;
		}
		return false;
	}

	/* da perfezionare i proiettili*/
	@Override
	public void update() {
		if (!done)
			deleteList();
		Double kingX = playerPosition.getX();
		Double kingY = playerPosition.getY();
		//for(Double X : listEnemyX) {
			//int indexX = listEnemyX.indexOf(X);
			//Double numberY = listEnemyY.get(indexX);
			if (xEnemy == kingX) {
				if (kingY > yEnemy) {
					//setList(false, indexX, numberY + dim); //UP
					//setVelocityY(dim);
					yEnemy += vel;
					game.getBullets().add(new Bullet(xEnemy, yEnemy + vel,id.BULLET));
					//saveShoot(X, numberY + (dim*2), DirEnemy.UP);
				}
				else {
					//setList(false, indexX, numberY - dim); //DOWN
					//setVelocityY(-dim);
					yEnemy -= vel;
					game.getBullets().add(new Bullet(xEnemy, yEnemy - vel,id.BULLET));
					//saveShoot(X, numberY - (dim*2), DirEnemy.DOWN);
				}
			}
			else if (yEnemy == kingY) {
				if (kingX > xEnemy) {
					//setList(true, indexX, X + dim); //RIGHT
					//setVelocityX(dim);
					xEnemy += vel;
					game.getBullets().add(new Bullet(xEnemy + vel, yEnemy,id.BULLET));
					//saveShoot(X + (dim*2), numberY, DirEnemy.RIGHT);
				}
				else {
					//setList(true, indexX, X - dim); //LEFT
					//setVelocityX(-dim);
					xEnemy -= vel;
					game.getBullets().add(new Bullet(xEnemy - vel, yEnemy,id.BULLET));
					//saveShoot(X - (dim*2), numberY, DirEnemy.LEFT);
				}
			}
			else {
				if (kingY > yEnemy) {
					//setList(false, indexX, numberY + dim);
					yEnemy += vel;
					if (kingX > xEnemy) {
						//setList(true, indexX, X + dim); //U_R
						//setVelocity(dim, dim);
						xEnemy += vel;
						game.getBullets().add(new Bullet(xEnemy + vel, yEnemy + vel,id.BULLET));
						//saveShoot(X + (dim*2), numberY + (dim*2), DirEnemy.U_R);
					}
					else {
						//setList(true, indexX, X - dim); //U_L
						//setVelocity(dim, -dim);
						xEnemy -= vel;
						game.getBullets().add(new Bullet(xEnemy - vel, yEnemy + vel,id.BULLET));
						//saveShoot(X - (dim*2), numberY + (dim*2), DirEnemy.U_L);
					}
				}
				else {
					//setList(false, indexX, numberY - dim);
					yEnemy -= vel;
					if (kingX > xEnemy) {
						//setList(true, indexX, X + dim); //D_R
						//setVelocity(-dim, dim);
						xEnemy += vel;
						game.getBullets().add(new Bullet(xEnemy + vel, yEnemy - vel,id.BULLET));
						//saveShoot(X + (dim*2), numberY - (dim*2), DirEnemy.D_R);
					}
					else {
						//setList(true, indexX, X - dim); //D_L
						//setVelocity(-dim, -dim);
						xEnemy -= vel;
						game.getBullets().add(new Bullet(xEnemy - vel, yEnemy - vel,id.BULLET));
						//saveShoot(X - (dim*2), numberY - (dim*2), DirEnemy.D_L);
					}
				}
			}
		}

	@Override
	public void collide(Entity entity) {
		// TODO Auto-generated method stub
		
	}


}
