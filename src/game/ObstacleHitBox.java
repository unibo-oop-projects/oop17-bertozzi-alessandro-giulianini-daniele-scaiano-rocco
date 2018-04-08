package game;

import java.awt.Rectangle;
import utilities.Pair;

/**
 * Class used to find collisions between obstacles and other instances of {@link Entity}.
 */
public class ObstacleHitBox extends Rectangle {

    private static final long serialVersionUID = 1L;

    /**
     * Provide a {@link Obstacle}-specific hitBox.
     * @param position position of the {@link Obstacle}.
     * @param sideLength length of the side.
     */
    public ObstacleHitBox(final Pair<java.lang.Double, java.lang.Double> position, final int sideLength) { //must specify java.lang package to distinguish Double from java.awt.geom.Rectangle2d.Double
        super(position.getX().intValue(), position.getY().intValue(), sideLength, sideLength);
    }
}
