package game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

import view.ViewImpl;

/**
 * This class models the spawner of the obstacle in the game. It encapsulates the logic of placing them around the game area. 
 */
public class ObstaclesSpawner {
    enum Level {        //magari questa enum va nel GameImpl
       level_1, level_2, level_3, level_4, level_5, level_6;
    }
    private final Level level;
    private final Random random = new Random(100);    //random instance initialized by seed to get the same sequence around different runs.
    /**
     * @param level current level of the game
     */
    public ObstaclesSpawner(final Level level) { //inizializzato alla creazione del model
        super();
        this.level = level;
    }
    /**
     * This method contains the logic of spawning the obstacles.
     * @return the list obstacles associated to the corresponding level 
     */
    public List<Obstacle> createObstacles() { 
        final List<Obstacle> obstacles = new ArrayList<>();
        switch (level) {
        case level_1: 
            this.addNCopiesOf(3, obstacles, new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation()));
            this.addNCopiesOf(2, obstacles, new ObstacleImpls.MovingObstacle(new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation())));
            this.addNCopiesOf(1, obstacles, new ObstacleImpls.VulnerableObstacle(new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation())));
            break;
        case level_2:
            this.addNCopiesOf(3, obstacles, new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation()));
            this.addNCopiesOf(2, obstacles, new ObstacleImpls.MovingObstacle(new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation())));
            this.addNCopiesOf(3, obstacles, new ObstacleImpls.VulnerableObstacle(new Obstacle.SimpleObstacle(this.getRandomGameSpaceLocation())));
            this.addNCopiesOf(1, obstacles, new ObstacleImpls.MultipleDamageObstacle(new ObstacleImpls.VulnerableObstacle(new ObstacleImpls.MovingObstacle(new Obstacle.SimpleObstacle(getRandomGameSpaceLocation())))));
            break;
        case level_3:
            break;
        case level_4:
            break;
        case level_5:
            break;
        case level_6: 
            break;
        default: break;
        }
        return obstacles;
    }

    private Position getRandomGameSpaceLocation() {
        return new Position(this.random.nextInt(ViewImpl.SCREEN_WIDTH), this.random.nextInt(ViewImpl.HEIGHT));
    }

    private void addNCopiesOf(final int n, final List<Obstacle> list, final Obstacle obstacle) {
        Stream.iterate(0, i -> i + 1).limit(n).forEach(x -> list.add(obstacle));
    }
}
