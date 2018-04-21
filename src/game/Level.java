package game;

import java.util.*;
import game.enemy.*;
import utilities.Pair;

/**
 * 
 *
 */
public class Level extends AbstractLevel implements InterfaceLevel{
	
	private final GameImpl game;
	private int myLevel = 1;
	private int level = 1;
	private int nEnemy = 2;
	private int nObstacle = 1;
	
	/**
	 * Classic constructor for Level Class. {@link Level}
	 * @param game GameImpl
	 */
	public Level (final GameImpl game) {
		super();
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
		myLevel++;
		level++;
		game.getPlayer().get(0).resetPosition();
		if (myLevel <= 5) {
			createSomething();
			System.out.println("SONO DENTRO IL CICLO CON MYLEVEL = " + myLevel);
		}
		else {
			myLevel = 0;
			nEnemy++;
			nObstacle++;
			//createSomething();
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
		return level;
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
	 * Override of the InterfaceLevel's method.
	 */
	@Override
	public void nextLevelMulti() {
		create(nEnemy, ID.BNC_OBSTACLE);
		nEnemy++;
	}
}