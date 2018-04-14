package game;

/**
 * A class with methods to check the position of the enemies, to delete the coordinates's enemies,
 * to add a number to the coordinate's enemies {@link ModelEnemy}
 * @author Rocco Alessandro Scaiano
 *
 */
public interface InterfaceModelEnemy {
	/**
	 * Method to check the number.
	 * @param n2 int number to check.
	 * @return boolean: true if the number exists in the X coordinates's enemies, false otherwise.
	 */
	boolean busyX(final int n2);
	/**
	 * Method to check the number.
	 * @param n2 int number to check.
	 * @return boolean: true if the number exists in the Y coordinates's enemies, false otherwise.
	 */
	boolean busyY(final int n2);
	/**
	 * Method to delete the list of the class. {@link ModelEnemy}
	 */
	void deleteList();
	/**
	 * Method to add a number in a list.
	 * @param list boolean: true if the number is a X coordinate, false otherwise.
	 * @param n int number to add.
	 */
	void addNumber(final boolean list, final int n);
}
