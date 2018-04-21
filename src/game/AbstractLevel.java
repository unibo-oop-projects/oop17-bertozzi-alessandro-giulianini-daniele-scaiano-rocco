package game;

import game.enemy.*;

/**
 * 
 *
 */
public abstract class AbstractLevel {

	private GameImpl game;
	private ObstacleFactory obstacles;
	private InterfaceEnemy boss;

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
		boss = new BossEnemy(game);
	}
	
	/**
	 * 
	 * @param number
	 * @param id
	 */
	protected void create(final int number, final ID id) {
		switch(id) {
		case BASIC_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(new BasicEnemy(game).createThisEnemy());
		}
			break;
		case FAST_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(new FastEnemy(game).createThisEnemy());
		}
			break;
		case BIG_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(new BigEnemy(game).createThisEnemy());
		}
			break;
		case SMART_ENEMY: for (int i = 0; i < number; i++) {
			game.getEnemies().get().add(new SmartEnemy(game).createThisEnemy());
		}
			break;
		case BOSS_ENEMY: game.getEnemies().get().add(boss.createThisEnemy());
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
