package game;

/**
 * This class represent the position of an object in a 2D space.
 */
public class Position {
    private double xCoordinate;
    private double yCoordinate;

    /**
     * @param xCoordinate the x coordinate of the position
     * @param yCoordinate the y coordinate of the position
     */
    public Position(final double xCoordinate, final double yCoordinate) {
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
    }

    /**
     * @return the x coordinate
     */
    public double getXCoordinate() {
        return this.xCoordinate;
    }
 
    /**
     * @return the y coordinate
     */
    public double getYCoordinate() {
        return this.yCoordinate;
    }
 
    /**
     * @param xCoordinate the new x coordinate
     */
    public void setXCoordinate(final double xCoordinate) {
        this.xCoordinate = xCoordinate;
    }
 
    /**
     * @param yCoordinate the new y coordinate
     */
    public void setYCoordinate(final double yCoordinate) {
        this.yCoordinate = yCoordinate;
    }
}
