package game;

import java.util.List;

/**
 * A class with methods to create all the implementations of {@link Obstacle}.
 */
public interface ObstacleFactory {
    /**
     * 
     * @return a {@link Obstacle.SimpleObstacle} instance.
     */
    Obstacle createSimpleObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.BouncingObstacle} instance.
     */
    Obstacle createBouncingObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.InflatingObstacle} instance.
     */
    Obstacle createInflatingObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.TimeLimitedObstacle} instance.
     */
    Obstacle createTimeLimitedObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.InflatingObstacle}-{@link ObstacleDecorator.BouncingObstacle} instance.
     */
    Obstacle createInflatingBouncingObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.TimeLimitedObstacle}-{@link ObstacleDecorator.InflatingObstacle} instance.
     */
    Obstacle createTimeLimitedInflatingObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.TimeLimitedObstacle}-{@link ObstacleDecorator.BouncingObstacle} instance.
     */
    Obstacle createTimeLimitedBouncingObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.TimeLimitedObstacle}-{@link ObstacleDecorator.InflatingObstacle}-{@link ObstacleDecorator.BouncingObstacle} instance.
     */
    Obstacle createTimeLimitedInflatingBouncingObstacle();

    /**
     * @return a list filled with {@link Obstacle} with same velocity, size and type.
     * The aim of them being gathered is to simulate what in astronomical literature is reported as a "Meteor Shower".
     */
    List<Obstacle> createObstaclesShower();
}
