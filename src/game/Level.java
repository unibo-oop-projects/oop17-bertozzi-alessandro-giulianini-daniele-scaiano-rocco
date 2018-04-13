package game;

import java.util.*;

public class Level implements InterfaceLevel{
	
	private final GameImpl game;
	private int level = 1;
	private int nEnemy = 2;
	private int nObstacle = 1;
	//private int randomNumber;
	//private Random random;
	//private Map<Integer,Boolean> randomMap;
	//private ID id;
	private final ObstacleFactory asteroits;
	
	public Level (final GameImpl game) {
		this.game = game;
		//random = new Random();
		//randomMap = new HashMap<>();
		asteroits = new ObstacleFactoryImpl();
		//completeMap();
		createEnemies(nEnemy);
		createObstacles(nObstacle);
	}
	
	@Override
	public void nextLevel() {
		level++;
		nEnemy ++;
		nObstacle ++;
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
	/*private ID randomObstacles(int level) {
		do {
			randomNumber = random.nextInt(8 + 1);
		} while(randomMap.get(randomNumber));
		doneMap(randomNumber);
		switch(randomNumber) {
		case 1: id = ID.SIM_OBSTACLE;
			break;
		case 2: id = ID.MOV_OBSTACLE;
			break;
		case 3: id = ID.VUL_OBSTACLE;
			break;
		case 4: id = ID.MUL_OBSTACLE;
			break;
		case 5: id = ID.MUL_VUL_OBSTACLE;
			break;
		case 6: id = ID.VUL_MOV_OBSTACLE;
			break;
		case 7: id = ID.MUL_MOV_OBSTACLE;
			break;
		case 8: id = ID.MUL_VUL_MOV_OBSTACLE;
			break;
		default: 
			break;
		}
		return id;
		
	}*/
	
	/*private void completeMap() {
		for (int i = 5; i <= 12; i++) {
			randomMap.put(i, false);
		}
	}
	
	private void doneMap(int i) {
		randomMap.replace(i, true);
	}
	
	private void resetMap() {
		randomMap.clear();
	}*/
}
