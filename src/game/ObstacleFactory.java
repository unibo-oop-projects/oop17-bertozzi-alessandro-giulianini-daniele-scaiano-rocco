package game;

/**
 * 
 */
public interface ObstacleFactory {
    /**
     * 
     * @return {@link Obstacle.SimpleObstacle}
     */
    Obstacle createSimpleObstacle();
    Obstacle createBouncingObstacle();
    Obstacle createAcceleratingObstacle();
    Obstacle createTimeLimitedObstacle();
    Obstacle createAcceleratingBouncingObstacle();
    Obstacle createTimeLimitedAcceleratingObstacle();
    Obstacle createTimeLimitedBouncingObstacle();
    Obstacle createTimeLimitedAcceleratingBouncingObstacle();

}
