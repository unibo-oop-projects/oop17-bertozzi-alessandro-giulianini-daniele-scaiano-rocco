package game;

import java.util.*;

import game.buffs.PowerUpSpawner;
import utilities.Pair;

/**
 * 
 * @author Rocco Alessandro Scaiano
 *
 */
public class Level implements InterfaceLevel{
	
	private final GameImpl game;
	private int level = 1;
	private int nEnemy = 2;
	private int nObstacle = 1;
	private final ObstacleFactory asteroits;
	private final PowerUpSpawner puSpawner;
	
	/**
	 * Classic constructor for Level Class. {@link Level}
	 * @param game GameImpl
	 */
	public Level (final GameImpl game) {
		this.game = game;
		this.puSpawner = new PowerUpSpawner();
		asteroits = new ObstacleFactoryImpl();
//		createEnemies(nEnemy);
		createObstacles(nObstacle);
//		createPowerUps();
	}
	
	/**
	 * Override of the InterfaceLevel's method.
	 */
	@Override
	public void nextLevel() {
		level++;
		nEnemy++;
		nObstacle++;
//		createEnemies(nEnemy);
		createObstacles(nObstacle);
//		createPowerUps();
		game.getPlayer().get(0).resetPosition();
	}
	
	private void createPowerUps() {
            game.getPlayerPowerUps().addAll(this.puSpawner.spawnPlayerPowerUps(this.level));
            game.setGlobalPowerUp(this.puSpawner.spawnGlobalPowerUp().orElse(null));
        }
	
	/**
	 * Method for create a number of {@link Enemy} and add to the enemies's list in {@link GameImpl}.
	 * @param nEnemies int: Number of enemies to create.
	 */
	private void createEnemies(final int nEnemies) {
		for (int i = 0; i < nEnemies; i++) {
			game.getEnemies().get().add(new Enemy(game));
		}
	}
	
	/**
	 * Method for create a number of {@link Obstacles} and add to the obstacles's list in {@link GameImpl}.
	 * @param nEnemies int: Number of obsacles to create.
	 */
	private void createObstacles(final int nObstacles) {
		for (int i = 0; i < nObstacles; i++) {
//			game.getObstacles().add(asteroits.createBouncingObstacle());
//		    game.getObstacles().add(asteroits.createSimpleObstacle());
//		    game.getObstacles().addAll(asteroits.createObstaclesShower());
			game.getObstacles().add(asteroits.createEnlargingBouncingObstacle());
//			game.getObstacles().add(asteroits.createBouncingObstacle());
//			game.getObstacles().add(asteroits.createSimpleObstacle());
//			game.getObstacles().add(asteroits.createTimeLimitedObstacle());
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
}