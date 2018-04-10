package game;

import java.awt.Toolkit;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

import game.ID;
import game.Position;
import utilities.Pair;
import game.Player;

public class Enemy extends Entity implements InterfaceEnemy {
	private final static int WIDTH_X = Toolkit.getDefaultToolkit().getScreenSize().width / 6 * 5;; // numero minimo da estrarre
	private final static int HEIGHT_Y = Toolkit.getDefaultToolkit().getScreenSize().height / 6 * 5;; // numero massimo da estrarre
	private static Random ram; // variabile per numeri random
	private static double N = 0; // inizializzazione della variabile in cui inserire il numero random
	private List<Double> listEnemyX;
	private List<Double> listEnemyY;
	private final static ID id = ID.BASIC_ENEMY;
	private Player player;
	private Pair<Double, Double> playerPosition;
	private static Double dim = 10.0;
	private GameImpl game;
	private int j = 0;
	
	
	public Enemy(/*int nEnemy,*/ Player player, GameImpl game) {
		super(null, 0, 0, id);
		listEnemyX = new LinkedList<>();
		listEnemyY = new LinkedList<>();
		this.player = player;
		this.game = game;
		playerPosition = player.getPosition();
		ram = new Random();
		do {
			N = ThreadLocalRandom.current().nextDouble(0, WIDTH_X);
		} while ((N > WIDTH_X /3 && N < (WIDTH_X * 2) /3) || busyX(N) );	
		listEnemyX.add(N);
		do {
			N = ThreadLocalRandom.current().nextDouble(0, HEIGHT_Y);
		} while ((N > HEIGHT_Y/4 && N < (HEIGHT_Y * 3) /4) || busyY(N) );	
		listEnemyY.add(N);
		setPosition(new Pair<Double, Double>(listEnemyX.get(j), listEnemyY.get(j)));
		j++;
	}

	@Override
	public void setList(boolean which, int index, Double number) {
		if (which) 
			listEnemyX.set(index, number);
		else
			listEnemyY.set(index, number);
	}

	@Override
	public void deleteList() {
		listEnemyX.clear();
		listEnemyY.clear();
		j = 0;
	}

	@Override
	public void deleteNumber(int index) {
			listEnemyX.remove(index);
			listEnemyY.remove(index);
	}

	@Override
	public List<Double> getListX() {
		return listEnemyX;
	}

	@Override
	public List<Double> getListY() {
		return listEnemyY;
	}
	
	private boolean busyX(double n2) {
		for (Double x : listEnemyX) {
			if (x == n2)
				return true;
		}
		return false;
	}
	
	private boolean busyY(Double N) {
		for (Double x : listEnemyX) {
			if (x == N)
				return true;
		}
		return false;
	}

	/* da perfezionare i proiettili*/
	@Override
	public void update() {
		Double kingX = playerPosition.getX();
		Double kingY = playerPosition.getY();
		for(Double X : listEnemyX) {
			int indexX = listEnemyX.indexOf(X);
			Double numberY = listEnemyY.get(indexX);
			if (X==kingX) {
				if (kingY>numberY) {
					setList(false, indexX, numberY + dim); //UP
					setVelocityY(dim);
					game.getBullets().add(new Bullet(listEnemyX.get(indexX), listEnemyY.get(indexX),id.BULLET));
					//saveShoot(X, numberY + (dim*2), DirEnemy.UP);
				}
				else {
					setList(false, indexX, numberY - dim); //DOWN
					setVelocityY(-dim);
					game.getBullets().add(new Bullet(listEnemyX.get(indexX), listEnemyY.get(indexX),id.BULLET));
					//saveShoot(X, numberY - (dim*2), DirEnemy.DOWN);
				}
			}
			else if (numberY==kingY) {
				if (kingX>X) {
					setList(true, indexX, X + dim); //RIGHT
					setVelocityX(dim);
					game.getBullets().add(new Bullet(listEnemyX.get(indexX), listEnemyY.get(indexX),id.BULLET));
					//saveShoot(X + (dim*2), numberY, DirEnemy.RIGHT);
				}
				else {
					setList(true, indexX, X - dim); //LEFT
					setVelocityX(-dim);
					game.getBullets().add(new Bullet(listEnemyX.get(indexX), listEnemyY.get(indexX),id.BULLET));
					//saveShoot(X - (dim*2), numberY, DirEnemy.LEFT);
				}
			}
			else {
				if (kingY>numberY) {
					setList(false, indexX, numberY + dim);
					if (kingX>X) {
						setList(true, indexX, X + dim); //U_R
						setVelocity(dim, dim);
						game.getBullets().add(new Bullet(listEnemyX.get(indexX), listEnemyY.get(indexX),id.BULLET));
						//saveShoot(X + (dim*2), numberY + (dim*2), DirEnemy.U_R);
					}
					else {
						setList(true, indexX, X - dim); //U_L
						setVelocity(dim, -dim);
						game.getBullets().add(new Bullet(listEnemyX.get(indexX), listEnemyY.get(indexX),id.BULLET));
						//saveShoot(X - (dim*2), numberY + (dim*2), DirEnemy.U_L);
					}
				}
				else {
					setList(false, indexX, numberY - dim);
					if (kingX>X) {
						setList(true, indexX, X + dim); //D_R
						setVelocity(-dim, dim);
						game.getBullets().add(new Bullet(listEnemyX.get(indexX), listEnemyY.get(indexX),id.BULLET));
						//saveShoot(X + (dim*2), numberY - (dim*2), DirEnemy.D_R);
					}
					else {
						setList(true, indexX, X - dim); //D_L
						setVelocity(-dim, -dim);
						game.getBullets().add(new Bullet(listEnemyX.get(indexX), listEnemyY.get(indexX),id.BULLET));
						//saveShoot(X - (dim*2), numberY - (dim*2), DirEnemy.D_L);
					}
				}
			}
		}
	}

	@Override
	public void collide(Entity entity) {
		// TODO Auto-generated method stub
		
	}


}
