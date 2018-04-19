package game.enemy;

import java.util.*;

/**
 * 
 *
 */
public class ModelEnemy implements InterfaceModelEnemy{
	private List<Integer> listEnemyX;
	private List<Integer> listEnemyY;
	private int HIT;
	
	/**
	 * Classic constructor of the ModelEnemy Class.
	 */
	public ModelEnemy(final int HIT) {
		this.HIT = HIT;
		listEnemyX = new LinkedList<>();
		listEnemyY = new LinkedList<>();
	}

	/**
	 * @Override of the InterfaceModelEnemy's method.
	 */
	@Override
	public boolean busyX(final int n2) {
		for (int x : listEnemyX) {
			if (x == n2 || (x >= n2 - HIT && x <= n2 + HIT )){
				return true;
			}
		}
		return false;
	}

	/**
	 * @Override of the InterfaceModelEnemy's method.
	 */
	@Override
	public boolean busyY(final int n2) {
		for (int x : listEnemyY) {
			if (x == n2 || (x >= n2 - HIT && x <= n2 + HIT ))
				return true;
		}
		return false;
	}

	/**
	 * @Override of the InterfaceModelEnemy's method.
	 */
	@Override
	public void deleteList() {
		listEnemyX.clear();
		listEnemyY.clear();
	}

	/**
	 * @Override of the InterfaceModelEnemy's method.
	 */
	@Override
	public void addNumber(boolean list, int n) {
		if (list) {
			listEnemyX.add(n);
		}
		else {
			listEnemyY.add(n);
		}
	}

}
