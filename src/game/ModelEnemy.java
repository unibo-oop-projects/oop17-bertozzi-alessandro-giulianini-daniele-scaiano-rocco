package game;

import java.util.*;

public class ModelEnemy implements InterfaceModelEnemy{
	
	private List<Double> listEnemyX;
	private List<Double> listEnemyY;
	private final static Double sizePitcure = 12.0;
	
	public ModelEnemy() {
		listEnemyX = new LinkedList<>();
		listEnemyY = new LinkedList<>();
	}

	@Override
	public boolean busyX(Double n2) {
		for (Double x : listEnemyX) {
			if (x == n2 || (x >= n2 - sizePitcure && x <= n2 + sizePitcure ))
				return true;
		}
		return false;
	}

	@Override
	public boolean busyY(Double n2) {
		for (Double x : listEnemyX) {
			if (x == n2 || (x >= n2 - sizePitcure && x <= n2 + sizePitcure ))
				return true;
		}
		return false;
	}

}
