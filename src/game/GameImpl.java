package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 */
public final class GameImpl implements Game {

    private GameState state;
    private final GameMode mode;
    private final List<Entity> livingEntities;
    private final List<Entity> deadEntities;
    private int score;
    private int level;
    /**
     * @param mode the gamemode chosen
     */
    public GameImpl(final GameMode mode) {
        this.livingEntities = new ArrayList<>();
        this.deadEntities = new ArrayList<>();
        this.mode = mode;
        this.state = GameState.RUNNING;
        this.level = 0;
        this.score = 0;
    }

    @Override
    public void update() {
        this.livingEntities.forEach(e -> e.update());
        this.livingEntities.stream().filter(e -> e.isDead()).forEach(e -> deadEntities.add(e));
    }
 
    /**
     * Passing from a level to another.
     */
    public void nextLevel() {
        this.level++;
    }

    @Override
    public List<Entity> getEntities() {
        return Collections.unmodifiableList(this.livingEntities);
    }

    @Override
    public GameMode getMode() {
        return this.mode;
    }
    
    public GameState getState() {
        return this.state;
    }

    @Override
    public void checkCollisions() {
    }
}
