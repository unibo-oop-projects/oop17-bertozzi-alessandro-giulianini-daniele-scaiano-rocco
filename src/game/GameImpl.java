package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

/**
 *
 */
public final class GameImpl implements Game {

    private GameState state;
    private final GameMode mode;
//    private final Player player1;
//    private final Optional<Player> player2;
//    private final List<Enemy> enemies;
//    private final List<Asteroids> asteroids;
//    private final List<Bullets> bullets;
    private final List<PassiveEntity> deadEntities;
    private int score;
    private int level;
    /**
     * @param mode the gamemode chosen
     */
    public GameImpl(final GameMode mode) {
//        this.livingEntities = new ArrayList<>();
        this.deadEntities = new ArrayList<>();
        this.mode = mode;
        this.state = GameState.RUNNING;
        this.level = 0;
        this.score = 0;
    }

    @Override
    public void update() {
//        this.livingEntities.forEach(e -> e.update());
//        this.livingEntities.stream().filter(e -> e.isDead()).forEach(e -> deadEntities.add(e));
        this.deadEntities.forEach(e -> e.update());
    }
 
    /**
     * Passing from a level to another.
     */
    public void nextLevel() {
        this.level++;
    }

    @Override
    public List<Entity> getEntities() {
        return new LinkedList<>();
//        return Collections.unmodifiableList(this.livingEntities);
    }

    @Override
    public GameMode getMode() {
        return this.mode;
    }

    @Override
    public GameState getState() {
        return this.state;
    }

    @Override
    public void checkCollisions() {
    }

    @Override
    public int getLevel() {
        return this.level;
    }

    @Override
    public int getScore() {
        return this.score;
    }
}
