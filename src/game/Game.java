package game;

import java.util.List;

/**
 *
 */
public interface Game {
    /**
     * Updates all the entities in game.
     */
    void update();
    /**
     * @return all the entities currently in game
     */
    List<Entity> getEntities();
    /**
     * @return the game mode
     */
    GameMode getMode();
}
