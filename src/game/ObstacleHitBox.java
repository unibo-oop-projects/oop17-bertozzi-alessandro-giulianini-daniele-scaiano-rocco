package game;

import java.awt.Rectangle;
import utilities.Pair;

/**
 * Class used to find collisions between obstacles and other instances of {@link Entity}.
 */
public class ObstacleHitBox extends Rectangle {

    private static final long serialVersionUID = 1L;
    private final int sideLength;
    /**
     * Provides a {@link Obstacle}-specific hitBox.
     * @param position position of the {@link Obstacle}.
     * @param sideLength length of the side.
     */
    public ObstacleHitBox(final Pair<java.lang.Double, java.lang.Double> position, final int sideLength) { //must specify java.lang package to distinguish Double from java.awt.geom.Rectangle2d.Double
        super(position.getX().intValue() - sideLength / 2, position.getY().intValue() - sideLength / 2, sideLength, sideLength);
        this.sideLength = sideLength;
    }
    /**
     * Updates the location of the hitBox.
     * @param position new position of the {@link Entity}
     */
    public void updateHitBox(final Pair<java.lang.Double, java.lang.Double> position) {
        this.setLocation(position.getX().intValue() - this.sideLength / 2, position.getY().intValue() - this.sideLength / 2);
    }
}
