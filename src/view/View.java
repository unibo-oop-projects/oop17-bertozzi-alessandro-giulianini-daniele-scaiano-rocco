package view;

import java.util.List;

import controller.Controller;
import game.Entity;
import game.GameMode;

/**
 * 
 */
public interface View {
    /**
     * Starts the view.
     */
    void start();
    /**
     * Draws the view. Must be called in every cycle of the gameLoop
     * @param gameEntities All the entities currently in the game
     * @param mode the mode of the game
     */
    void draw(List<Entity> gameEntities, GameMode mode);
    /**
     * @return the last input
     */
    List<String> getInput();
    /**
     * @return the controller bound to the view
     */
    Controller getController();
}
