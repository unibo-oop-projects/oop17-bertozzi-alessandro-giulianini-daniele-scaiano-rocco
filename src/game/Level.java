package game;

public class Level implements InterfaceLevel{
	
	private GameImpl game;
	private int level = 0;
	private Player player;
	private int nEnemy = 3;
	private int nObstacle = 4;
	
	public Level (GameImpl game, Player player) {
		this.game = game;
		this.player = player;
		createEnemies(nEnemy);
		//createObstacles(nObstacles);
	}
	
	public void nextLevel() {
		level++;
		nEnemy += nEnemy;
		nObstacle += nObstacle;
		createEnemies(nEnemy);
		//createObstacles(nObstacles);
	}
	
	private void createEnemies(int nEnemies) {
		for (int i = 0; i < nEnemies; i++) {
			game.getEnemies().get().add(new Enemy(player, game));
		}
	}
	
	/*private void createObstacles(int nObstacles) {
		for (int i = 0; i < nObstacles; i++) {
			game.getObstacles().add(new Obstacles());
		}
	}*/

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
