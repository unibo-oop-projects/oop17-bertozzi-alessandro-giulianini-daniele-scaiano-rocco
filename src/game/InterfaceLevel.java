package game;

/**
 * A class with methods to get the current level, to reset the level and to set 
 * the level to the next level {@link Level}.
 * @author Rocco Alessandro Scaiano
 * 
 */
public interface InterfaceLevel {
	/**
	 * 
	 * @return level current of the {@link Level}.
	 */
	int getLevel();
	/**
	 * 	
	 */
	void resetLevel();
	/**
	 * 
	 */
	void nextLevel();
	/**
	 * 
	 */
}
