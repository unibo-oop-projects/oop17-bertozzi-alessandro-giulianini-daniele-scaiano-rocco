package game;

import java.util.Random;

import utilities.Pair;
import view.ViewImpl;

/**
 * An implementation of {@link ObstacleFactory}.
 */
public class ObstacleFactoryImpl implements ObstacleFactory {
    private final Random rd = new Random(100);
    private static final int MIN_RADIUS = 20; //ViewImpl.SCREEN_WIDTH / 100;

    private static final double MAX_VELOCITY_SIMPLE_OBSTACLE = 0.1;      //da aggiustare con il gameLoop
    private static final int MAX_SIMPLE_OBSTACLE_RADIUS = 10; //MIN_RADIUS /2;

    private static final double MAX_VELOCITY_BOUNCING_OBSTACLE = 0.3;
    private static final int MAX_BOUNCING_OBSTACLE_RADIUS = 10; //MIN_RADIUS /2;

    private static final double MAX_VELOCITY_ACCELERATING_OBSTACLE = 0.5;
    private static final int MAX_ACCELERATING_OBSTACLE_RADIUS = 10;

    private static final double MAX_VELOCITY_TIMELIMITED_OBSTACLE = 0.6;
    private static final int MAX_TIMELIMITED_OBSTACLE_RADIUS = 10;

    /** {@inheritDoc}*/
    @Override
    public Obstacle createSimpleObstacle() {
        return new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                this.rd.nextDouble() % MAX_VELOCITY_SIMPLE_OBSTACLE, 
                this.rd.nextDouble() % MAX_VELOCITY_SIMPLE_OBSTACLE, 
                this.rd.nextInt(MAX_SIMPLE_OBSTACLE_RADIUS));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createBouncingObstacle() {
        return new ObstacleDecorator.BouncingObstacle(
                        new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                this.rd.nextDouble() % MAX_VELOCITY_BOUNCING_OBSTACLE, 
                                                                                this.rd.nextDouble() % MAX_VELOCITY_BOUNCING_OBSTACLE, 
                                                                                this.rd.nextInt(MAX_BOUNCING_OBSTACLE_RADIUS) + MIN_RADIUS));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createAcceleratingObstacle() {
            return new ObstacleDecorator.AcceleratingObstacle(
                    new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                this.rd.nextDouble() % MAX_VELOCITY_ACCELERATING_OBSTACLE, 
                                                                                this.rd.nextDouble() % MAX_VELOCITY_ACCELERATING_OBSTACLE, 
                                                                                this.rd.nextInt(MAX_ACCELERATING_OBSTACLE_RADIUS + MIN_RADIUS)));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createTimeLimitedObstacle() {
        return new ObstacleDecorator.TimeLimitedObstacle(
                new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                this.rd.nextDouble() % MAX_VELOCITY_TIMELIMITED_OBSTACLE, 
                                                                                this.rd.nextDouble() % MAX_VELOCITY_TIMELIMITED_OBSTACLE, 
                                                                                this.rd.nextInt(MAX_TIMELIMITED_OBSTACLE_RADIUS + MIN_RADIUS)));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createAcceleratingBouncingObstacle() {
        return new ObstacleDecorator.AcceleratingObstacle(
                new ObstacleDecorator.BouncingObstacle(
                        new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                        this.rd.nextDouble() % MAX_VELOCITY_ACCELERATING_OBSTACLE, 
                                                                                        this.rd.nextDouble() % MAX_VELOCITY_ACCELERATING_OBSTACLE, 
                                                                                        this.rd.nextInt(MAX_ACCELERATING_OBSTACLE_RADIUS) + MIN_RADIUS)));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createTimeLimitedAcceleratingObstacle() {
        return new ObstacleDecorator.TimeLimitedObstacle(
                        new ObstacleDecorator.AcceleratingObstacle(
                            new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                            this.rd.nextDouble() % MAX_VELOCITY_TIMELIMITED_OBSTACLE, 
                                                                                            this.rd.nextDouble() % MAX_VELOCITY_TIMELIMITED_OBSTACLE, 
                                                                                            this.rd.nextInt(MAX_TIMELIMITED_OBSTACLE_RADIUS) + MIN_RADIUS)));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createTimeLimitedBouncingObstacle() {
        return new ObstacleDecorator.TimeLimitedObstacle(
                new ObstacleDecorator.BouncingObstacle(
                        new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                        this.rd.nextDouble() % MAX_VELOCITY_TIMELIMITED_OBSTACLE, 
                                                                                        this.rd.nextDouble() % MAX_VELOCITY_TIMELIMITED_OBSTACLE, 
                                                                                        this.rd.nextInt(MAX_TIMELIMITED_OBSTACLE_RADIUS) + MIN_RADIUS)));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createTimeLimitedAcceleratingBouncingObstacle() {
        return new ObstacleDecorator.TimeLimitedObstacle(
                new ObstacleDecorator.AcceleratingObstacle(
                        new ObstacleDecorator.BouncingObstacle(
                                new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                        this.rd.nextDouble() % MAX_VELOCITY_TIMELIMITED_OBSTACLE, 
                                                                                        this.rd.nextDouble() % MAX_VELOCITY_TIMELIMITED_OBSTACLE, 
                                                                                        this.rd.nextInt(MAX_TIMELIMITED_OBSTACLE_RADIUS) + MIN_RADIUS))));
    }

    private Pair<Double, Double> getRandomGameSpaceLocation() { //to improve
        return new Pair<Double, Double>(new Double(this.rd.nextInt(ViewImpl.SCREEN_WIDTH - 2 * MAX_SIMPLE_OBSTACLE_RADIUS) + 2 * MAX_SIMPLE_OBSTACLE_RADIUS), Double.valueOf(2 * MAX_SIMPLE_OBSTACLE_RADIUS));
    }
}
