package game;

import java.util.*;

import game.buffs.PowerUpSpawner;
import game.enemy.*;
import utilities.Pair;

/**
 * 
 *
 */
public class Level extends AbstractLevel implements InterfaceLevel{

	private final GameImpl game;
	private final PowerUpSpawner puSpawner;
	private int myLevel = 1;
	private int level = 1;
	private int nEnemy = 2;
	private int count = 0;
	private int nObstacle = 1;
	private int nPowerUp = 1;
	
	/**
	 * Classic constructor for Level Class. {@link Level}
	 * @param game GameImpl
	 */
	public Level (final GameImpl game) {
		super();
		puSpawner = new PowerUpSpawner();
		this.game = game;
		setGame(game);
		if (game.getMode() == GameMode.SINGLEPLAYER) {
			createSomething();
		}
		else {
			nextLevelMulti();
		}
	}
	
	/**
	 * Override of the InterfaceLevel's method.
	 */
	@Override
	public void nextLevelSingle() {
		game.getPlayer().get(0).resetPosition();
		level++;
		if (myLevel <= 5) {
			myLevel++;
			createSomething();
			createPowerUps();
		}
		else {
			myLevel = 1;
			nEnemy++;
			nObstacle++;
			createSomething();
		}
	}
	
	/**
	 * Method for create a number of {@link Enemy} and add to the enemies's list in {@link GameImpl}.
	 * @param nEnemies int: Number of enemies to create.
	 */
	private void createSomething() {
		switch(myLevel) {
		case 1: create(nEnemy, ID.BASIC_ENEMY);
			create(nObstacle, ID.SMP_OBSTACLE);
			break;
		case 2: create(nEnemy, ID.FAST_ENEMY);
			create(nObstacle, ID.BNC_OBSTACLE);
			break;
		case 3: create(nEnemy, ID.BIG_ENEMY);
			create(nObstacle, ID.TML_OBSTACLE);
			break;
		case 4: create(nEnemy, ID.SMART_ENEMY);
			create(nObstacle, ID.ENL_BNC_OBSTACLE);
			break;
		case 5: create(1, ID.BOSS_ENEMY);
		   break;
		default:
			break;
		}
	}
	/**
	 * Override of the InterfacemyLevel's method.
	 */
	@Override
	public int getLevel() {
		return this.level;
	}

	/**
	 * Override of the InterfaceLevel's method.
	 */
	@Override
	public void resetLevel() {
		myLevel = 1;
		level = 1;
		nEnemy = 2;
		nObstacle = 1;
	}
	
	/**
	 * Method to create power up. {@link PowerUpSpawner}
	 */
	private void createPowerUps() {
		if (game.getMode() == GameMode.SINGLEPLAYER) {
			game.getPlayerPowerUps().addAll(this.puSpawner.spawnPlayerPowerUps(this.level));
			game.setGlobalPowerUp(this.puSpawner.spawnGlobalPowerUp().orElse(null));
		} else {
			game.getPlayerPowerUps().addAll(this.puSpawner.spawnPlayerPowerUps(this.level));
		}
    }
	
	/**
	 * Override of the InterfaceLevel's method.
	 */
	@Override
	public void nextLevelMulti() {
		if (count == 100) {
			createPowerUps();
			count = 0;
		}
		count++;
	}
}