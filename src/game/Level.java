package game;

import java.util.*;

public class Level implements InterfaceLevel{
	
	private final GameImpl game;
	private int level = 1;
	private int nEnemy = 2;
	private int nObstacle = 1;
	private final ObstacleFactory asteroits;
	
	public Level (final GameImpl game) {
		this.game = game;
		asteroits = new ObstacleFactoryImpl();
		createEnemies(nEnemy);
		createObstacles(nObstacle);
	}
	
	@Override
	public void nextLevel() {
		level++;
		nEnemy++;
		nObstacle++;
		createEnemies(nEnemy);
		createObstacles(nObstacle);
		game.getPlayer().get(0).resetPosition();
	}
	
	private void createEnemies(final int nEnemies) {
		for (int i = 0; i < nEnemies; i++) {
			game.getEnemies().get().add(new Enemy(game));
		}
	}
	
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

	@Override
	public int getLevel() {
		return level;
	}

	@Override
	public void resetLevel() {
		level = 0;
		nEnemy = 3;
		nObstacle = 4;
	}
}