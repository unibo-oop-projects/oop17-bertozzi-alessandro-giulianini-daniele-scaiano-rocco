package game;

import game.enemy.*;

/**
 * 
 *
 */
public abstract class AbstractLevel {

	private GameImpl game;
	private ObstacleFactory obstacles;
	private InterfaceEnemy basicEnemy;
	private InterfaceEnemy fastEnemy;
	private InterfaceEnemy bigEnemy;
	private InterfaceEnemy smartEnemy;
	private InterfaceEnemy bossEnemy;
	
	/**
	 * 
	 */
	public AbstractLevel() {
		obstacles = new ObstacleFactoryImpl();
	}
	
	/**
	 * 
	 * @param game
	 */
	protected void setGame(final GameImpl game) {
		this.game = game;
		basicEnemy = new BasicEnemy(game);
		fastEnemy = new FastEnemy(game);
		bigEnemy = new BigEnemy(game);
		smartEnemy = new SmartEnemy(game);
		bossEnemy = new BossEnemy(game);
	}
	
	/**
	 * 
	 * @param number
	 * @param id
	 */
	protected void create(final int number, final ID id) {
		switch(id) {
		case BASIC_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(basicEnemy.createThisEnemy());
		}
			break;
		case FAST_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(fastEnemy.createThisEnemy());
		}
			break;
		case BIG_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(bigEnemy.createThisEnemy());
		}
			break;
		case SMART_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(smartEnemy.createThisEnemy());
		}
			break;
		case BOSS_ENEMY: game.getEnemies().get().add(bossEnemy.createThisEnemy());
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
