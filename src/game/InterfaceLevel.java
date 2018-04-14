package game;

/**
 * A class with methods to get the current level, to reset the level and to set 
 * the level to the next level {@link Level}.
 * @author Rocco Alessandro Scaiano
 * 
 */
public interface InterfaceLevel {
	/**
	 * Method to get the current level.
	 * @return level current of the {@link Level}.
	 */
	int getLevel();
	/**
	 * Method to reset the level.
	 */
	void resetLevel();
	/**
	 * Method to go to the next level.
	 */
	void nextLevel();
	
}
