package view;

import java.util.List;
import game.Entity;
import game.GameMode;

/**
 *
 */
public interface ActiveWindow {
    /**
     * Render the window.
     * @param entities all the entities in game
     * @param mode the mode of the game
     */
    void render(List<Entity> entities, GameMode mode);
}
