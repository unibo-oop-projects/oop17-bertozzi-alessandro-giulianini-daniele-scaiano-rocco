package game.enemy;

/**
 * Class for the public method of {@link BasicEnemy}, {@link SmartEnemy}, {@link BigEnemy},
 * {@link BasicEnemy}, {@link BossEnemy}.
 */
public interface InterfaceEnemy {
	/**
	 * Method for create the enemies.
	 */
	AbstractEnemy createThisEnemy();
	
	/**
	 * Method for the enemies's random moviment.
	 */
	DirEnemy randomMoviment();
	
	/**
	 * Method to follow the player.
	 */
	void followPlayer();
}
