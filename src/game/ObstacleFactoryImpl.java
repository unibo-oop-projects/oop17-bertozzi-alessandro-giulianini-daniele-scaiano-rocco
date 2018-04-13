package game;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import utilities.Pair;
import view.ViewImpl;

/**
 * An implementation of {@link ObstacleFactory}.
 */
public class ObstacleFactoryImpl implements ObstacleFactory {
    private final Random rd = new Random(100);
    private static final int MIN_RADIUS = 15;   //ViewImpl.SCREEN_WIDTH / 100;
    private static final int MAX_RADIUS = 30;   //MIN_RADIUS *2;

    private static final double MIN_VELOCITY = -8.0;
    private static final double MAX_VELOCITY = 8.0;

    private final Iterator<Integer> radius = rd.ints(MIN_RADIUS, MAX_RADIUS).iterator();        //non so se perdo la deterministicità
    private final Iterator<Double> velocities = rd.doubles(MIN_VELOCITY, MAX_VELOCITY).iterator();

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
    public Obstacle createAcceleratingObstacle() {
            return new ObstacleDecorator.AcceleratingObstacle(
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
    public Obstacle createAcceleratingBouncingObstacle() {
        return new ObstacleDecorator.AcceleratingObstacle(
                new ObstacleDecorator.BouncingObstacle(
                        new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation(), 
                                                                                this.getRandomVelocity(),
                                                                                this.getRandomVelocity(),
                                                                                this.getRandomRadius())));
    }

    /** {@inheritDoc}*/
    @Override
    public Obstacle createTimeLimitedAcceleratingObstacle() {
        return new ObstacleDecorator.TimeLimitedObstacle(
                        new ObstacleDecorator.AcceleratingObstacle(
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
    public Obstacle createTimeLimitedAcceleratingBouncingObstacle() {
        return new ObstacleDecorator.TimeLimitedObstacle(
                new ObstacleDecorator.AcceleratingObstacle(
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
        final double vx = this.getRandomVelocity();
        final double vy = this.getRandomVelocity();
        final int radius = this.getRandomRadius();
        final Pair<Double, Double> position = this.getRandomGameSpaceLocation();
        final int distance = distanceCoefficient * radius;
        list.add(new ObstacleDecorator.BouncingObstacle(new Obstacle.SimpleObstacle(new Pair<Double, Double>(position.getX(), position.getY()), vx, vy, radius)));      //centro
        list.add(new ObstacleDecorator.BouncingObstacle(new Obstacle.SimpleObstacle(new Pair<Double, Double>(position.getX(), position.getY() + distance), vx, vy, radius)));     //sopra
        list.add(new ObstacleDecorator.BouncingObstacle(new Obstacle.SimpleObstacle(new Pair<Double, Double>(position.getX() - distance, position.getY()), vx, vy, radius)));     //sx
        list.add(new ObstacleDecorator.BouncingObstacle(new Obstacle.SimpleObstacle(new Pair<Double, Double>(position.getX() + distance, position.getY()), vx, vy, radius)));     //dx
        list.add(new ObstacleDecorator.BouncingObstacle(new Obstacle.SimpleObstacle(new Pair<Double, Double>(position.getX(), position.getY() - distance), vx, vy, radius)));     //sotto
        return list;
    }

    private Double getRandomVelocity() {
        return this.velocities.next();
    }

    private int getRandomRadius() {
        return this.radius.next();
    }

    private Pair<Double, Double> getRandomGameSpaceLocation() { //to improve (now it spawns only on the top of the gameArea)
        return new Pair<Double, Double>(new Double(this.rd.nextInt(ViewImpl.SCREEN_WIDTH - 2 * MAX_RADIUS) + 2 * MAX_RADIUS), Double.valueOf(2 * MAX_RADIUS));
    }
}
