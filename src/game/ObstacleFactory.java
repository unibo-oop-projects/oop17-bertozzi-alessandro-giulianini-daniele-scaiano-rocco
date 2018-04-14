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
     * @return a {@link ObstacleDecorator.AcceleratingObstacle} instance.
     */
    Obstacle createAcceleratingObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.TimeLimitedObstacle} instance.
     */
    Obstacle createTimeLimitedObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.AcceleratingObstacle}-{@link ObstacleDecorator.BouncingObstacle} instance.
     */
    Obstacle createAcceleratingBouncingObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.TimeLimitedObstacle}-{@link ObstacleDecorator.AcceleratingObstacle} instance.
     */
    Obstacle createTimeLimitedAcceleratingObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.TimeLimitedObstacle}-{@link ObstacleDecorator.BouncingObstacle} instance.
     */
    Obstacle createTimeLimitedBouncingObstacle();
    /**
     * 
     * @return a {@link ObstacleDecorator.TimeLimitedObstacle}-{@link ObstacleDecorator.AcceleratingObstacle}-{@link ObstacleDecorator.BouncingObstacle} instance.
     */
    Obstacle createTimeLimitedAcceleratingBouncingObstacle();

    /**
     * @return a list filled with {@link Obstacle} with same velocity, size and type.
     * The aim of them being gathered is to simulate what in astronomical literature is reported as a "Meteor Shower".
     */
    List<Obstacle> createObstaclesShower();
}
