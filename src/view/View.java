package view;

import java.util.List;
import controller.Controller;
import game.Entity;
import game.GameState;

/**
 * 
 */
public interface View {
    /**
     * Sets the controller of the application.
     * @param controller the controller of the application
     */
    void setController(Controller controller);
    /**
     * Starts the view.
     */
    void start();
    /**
     * Draws the view. Must be called in every cycle of the gameLoop
     * @param gameEntities All the entities currently in the game
     * @param state the state of the game
     */
    void draw(List<Entity> gameEntities, GameState state);
    /**
     * @return the last input
     */
    List<String> getInput();
}
