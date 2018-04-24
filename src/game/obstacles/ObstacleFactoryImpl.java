package game.obstacles;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import game.GameImpl;
import utilities.Pair;

/**
 * An implementation of {@link ObstacleFactory}.
 */
public class ObstacleFactoryImpl implements ObstacleFactory {
    private final Random rd = new Random(100);
    private static final int MIN_SIDE_LENGTH = 40;
    private static final int MAX_SIDE_LENGTH = 80;

    private static final int MIN_VELOCITY = 0; //negative cause they spawns at the top 
    private static final int MAX_VELOCITY = 8;

    private final Iterator<Integer> radius = rd.ints(MIN_SIDE_LENGTH, MAX_SIDE_LENGTH).iterator();
    private final Iterator<Integer> velocities = rd.ints(MIN_VELOCITY, MAX_VELOCITY).iterator();

//    private static final double MAX_VELOCITY_SIMPLE_OBSTACLE = 0.9;      //da aggiustare con il gameLoop
//    private static final int MAX_SIMPLE_OBSTACLE_RADIUS = 10; //MIN_RADIUS /2;
//
//    private static final double MAX_VELOCITY_BOUNCING_OBSTACLE = 2.5;
//    private static final int MAX_BOUNCING_OBSTACLE_RADIUS = 10; //MIN_RADIUS /2;
//
//    private static final double MAX_VELOCITY_ACCELERATING_OBSTACLE = 10.5;
//    private static final int MAX_ACCELERATING_OBSTACLE_RADIUS = 10;
//
//    private static final double MAX_VELOCITY_TIMELIMITED_OBSTACLE = 0.6;
//    private static final int MAX_TIMELIMITED_OBSTACLE_RADIUS = 10;

    /** {@inheritDoc}*/
    @Override
    public Obstacle createSimpleObstacle() {
        return new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                    this.getRandomVelocity(),
                                                                                    this.getRandomVelocity(),
                                                                                    this.getRandomRadius());
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createBouncingObstacle() {
        return new ObstacleDecorator.BouncingObstacle(
                        new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                this.getRandomVelocity(),
                                                                                this.getRandomVelocity(),
                                                                                this.getRandomRadius()));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createEnlargingObstacle() {
            return new ObstacleDecorator.EnlargingObstacle(
                    new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                this.getRandomVelocity(),
                                                                                this.getRandomVelocity(),
                                                                                this.getRandomRadius()));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createTimeLimitedObstacle() {
        return new ObstacleDecorator.TimeLimitedObstacle(
                new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                this.getRandomVelocity(),
                                                                                this.getRandomVelocity(),
                                                                                this.getRandomRadius()));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createEnlargingBouncingObstacle() {
        return new ObstacleDecorator.EnlargingObstacle(
                new ObstacleDecorator.BouncingObstacle(
                        new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                this.getRandomVelocity(),
                                                                                this.getRandomVelocity(),
                                                                                this.getRandomRadius())));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createTimeLimitedEnlargingObstacle() {
        return new ObstacleDecorator.TimeLimitedObstacle(
                        new ObstacleDecorator.EnlargingObstacle(
                            new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                            this.getRandomVelocity(),
                                                                                            this.getRandomVelocity(),
                                                                                            this.getRandomRadius())));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createTimeLimitedBouncingObstacle() {
        return new ObstacleDecorator.TimeLimitedObstacle(
                new ObstacleDecorator.BouncingObstacle(
                        new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                            this.getRandomVelocity(),
                                                                                            this.getRandomVelocity(),
                                                                                            this.getRandomRadius())));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createTimeLimitedEnlargingBouncingObstacle() {
        return new ObstacleDecorator.TimeLimitedObstacle(
                new ObstacleDecorator.EnlargingObstacle(
                        new ObstacleDecorator.BouncingObstacle(
                                new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                        this.getRandomVelocity(),
                                                                                        this.getRandomVelocity(),
                                                                                        this.getRandomRadius()))));
    }

    /** {@inheritDoc} */
    public List<Obstacle> createObstaclesShower() {
        final int distanceCoefficient = 5;
        final List<Obstacle> list = new ArrayList<>();
        final int vx = this.getRandomVelocity();
        final int vy = this.getRandomVelocity();
        final int radius = this.getRandomRadius();
        final Pair<Integer, Integer> position = this.getRandomGameSpaceLocation();
        final int distance = distanceCoefficient * radius;
        list.add(new ObstacleDecorator.BouncingObstacle(new Obstacle.SimpleObstacle(new Pair<Integer, Integer>(position.getX(), position.getY()), vx, vy, radius)));      //centro
        list.add(new ObstacleDecorator.BouncingObstacle(new Obstacle.SimpleObstacle(new Pair<Integer, Integer>(position.getX(), position.getY() + distance), vx, vy, radius)));     //sopra
        list.add(new ObstacleDecorator.BouncingObstacle(new Obstacle.SimpleObstacle(new Pair<Integer, Integer>(position.getX() - distance, position.getY()), vx, vy, radius)));     //sx
        list.add(new ObstacleDecorator.BouncingObstacle(new Obstacle.SimpleObstacle(new Pair<Integer, Integer>(position.getX() + distance, position.getY()), vx, vy, radius)));     //dx
        list.add(new ObstacleDecorator.BouncingObstacle(new Obstacle.SimpleObstacle(new Pair<Integer, Integer>(position.getX(), position.getY() - distance), vx, vy, radius)));     //sotto
        return list;
    }

    private Integer getRandomVelocity() {
        return this.velocities.next();
    }

    private int getRandomRadius() {
        return this.radius.next();
    }

    private Pair<Integer, Integer> getRandomGameSpaceLocation() { //to improve (now it spawns only on the top of the gameArea)
//        return new Pair<Integer, Integer>(this.rd.nextInt(ViewImpl.SCREEN_WIDTH - 2 * MAX_SIDE_LENGTH) + MAX_SIDE_LENGTH, MAX_SIDE_LENGTH);
        return new Pair<Integer, Integer>(this.rd.nextInt(GameImpl.GAMEAREA_WIDTH - 2 * MAX_SIDE_LENGTH) + MAX_SIDE_LENGTH, MAX_SIDE_LENGTH);

    }
}
