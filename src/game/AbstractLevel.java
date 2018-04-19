package game;

import game.enemy.*;

/**
 * 
 *
 */
public abstract class AbstractLevel {

	private GameImpl game;
	private final ObstacleFactory obstacles;
	private final InterfaceBasicEnemy basicEnemy;
	private final InterfaceFastEnemy fastEnemy;
	private final InterfaceBigEnemy bigEnemy;
	private final InterfaceSmartEnemy smartEnemy;
	
	/**
	 * 
	 * @param game
	 */
	public AbstractLevel(final GameImpl game) {
		this.game = game;
		obstacles = new ObstacleFactoryImpl();
		basicEnemy = new BasicEnemy(game);
		fastEnemy = new FastEnemy(game);
		bigEnemy = new BigEnemy(game);
		smartEnemy = new SmartEnemy(game);
	}
	
	/**
	 * 
	 * @param game
	 */
	protected void setGame(final GameImpl game) {
		this.game = game;
	}
	
	/**
	 * 
	 * @param number
	 * @param id
	 */
	protected void create(final int number, final ID id) {
		switch(id) {
		case BASIC_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(basicEnemy.createBasicEnemy());
		}
			break;
		case FAST_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(fastEnemy.createFastEnemy());
		}
			break;
		case BIG_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(bigEnemy.createBigEnemy());
		}
			break;
		case SMART_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(smartEnemy.createSmartEnemy());
		}
			break;
		case SMP_OBSTACLE: for (int i = 0; i < number; i++) {
			game.getObstacles().add(obstacles.createSimpleObstacle());
		}
			break;
		case BNC_OBSTACLE: for (int i = 0; i < number; i++) {
			game.getObstacles().add(obstacles.createBouncingObstacle());
		}
			break;
		case ENL_BNC_OBSTACLE: for (int i = 0; i < number; i++) {
			game.getObstacles().add(obstacles.createEnlargingBouncingObstacle());
		}
			break;
		case ENL_OBSTACLE: for (int i = 0; i < number; i++) {
			game.getObstacles().add(obstacles.createEnlargingObstacle());
		}
			break;
		case TML_ENL_BNC_OBSTACLE: for (int i = 0; i < number; i++) {
			game.getObstacles().add(obstacles.createTimeLimitedEnlargingBouncingObstacle());
		}
			break;
		case TML_ENL_OBSTACLE: for (int i = 0; i < number; i++) {
			game.getObstacles().add(obstacles.createTimeLimitedEnlargingObstacle());
		}
			break;
		case TML_BNC_OBSTACLE: for (int i = 0; i < number; i++) {
			game.getObstacles().add(obstacles.createTimeLimitedBouncingObstacle());
		}
			break;
		case TML_OBSTACLE: for (int i = 0; i < number; i++) {
			game.getObstacles().add(obstacles.createTimeLimitedObstacle());
		}
			break;
			//ADD POWER UP
		default: 
			break;
		}
	}
}
