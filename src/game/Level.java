package game;

import java.util.*;

import game.enemy.*;

/**
 * 
 *
 */
public class Level implements InterfaceLevel{
	
	private final GameImpl game;
	private int level = 1;
	private int nEnemy = 2;
	private int nObstacle = 1;
	private final ObstacleFactory asteroits;
	private final InterfaceBasicEnemy basicEnemy;
	private final InterfaceSmartEnemy smartEnemy;
	private final InterfaceBigEnemy bigEnemy;
	private final InterfaceFastEnemy fastEnemy;
	
	/**
	 * Classic constructor for Level Class. {@link Level}
	 * @param game GameImpl
	 */
	public Level (final GameImpl game) {
		this.game = game;
		asteroits = new ObstacleFactoryImpl();
		basicEnemy = new BasicEnemy(game);
		smartEnemy = new SmartEnemy(game);
		bigEnemy = new BigEnemy(game);
		fastEnemy = new FastEnemy(game);
		createEnemies(nEnemy);
		createObstacles(nObstacle);
	}
	
	/**
	 * Override of the InterfaceLevel's method.
	 */
	@Override
	public void nextLevel() {
		level++;
		nEnemy++;
		nObstacle++;
		createEnemies(nEnemy);
		createObstacles(nObstacle);
		game.getPlayer().get(0).resetPosition();
	}
	
	/**
	 * Method for create a number of {@link Enemy} and add to the enemies's list in {@link GameImpl}.
	 * @param nEnemies int: Number of enemies to create.
	 */
	private void createEnemies(final int nEnemies) {
		switch(level) {
		case 1: 
		}
	}
	
	/**
	 * Method for create a number of {@link Obstacles} and add to the obstacles's list in {@link GameImpl}.
	 * @param nEnemies int: Number of obsacles to create.
	 */
	private void createObstacles(final int nObstacles) {
		for (int i = 0; i < nObstacles; i++) {
			game.getObstacles().add(asteroits.createAcceleratingBouncingObstacle());
			game.getObstacles().addAll(this.asteroits.createObstaclesShower());
			game.getObstacles().add(asteroits.createBouncingObstacle());
//			game.getObstacles().add(asteroits.createBouncingObstacle());
//			game.getObstacles().add(asteroits.createSimpleObstacle());
//			game.getObstacles().add(asteroits.createAcceleratingObstacle());
//			game.getObstacles().add(asteroits.createTimeLimitedAcceleratingBouncingObstacle());
//			game.getObstacles().add(asteroits.createTimeLimitedObstacle());
//			game.getObstacles().add(asteroits.createTimeLimitedBouncingObstacle());
//			game.getObstacles().add(asteroits.createTimeLimitedAcceleratingObstacle());
		}
	}

	/**
	 * Override of the InterfaceLevel's method.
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
		level = 0;
		nEnemy = 3;
		nObstacle = 4;
	}
	
	/*private void createBasicEnemy(int nEnemy) {
		for(int i = 0; i < nEnemy; i++) {
			
		}
	}*/
}