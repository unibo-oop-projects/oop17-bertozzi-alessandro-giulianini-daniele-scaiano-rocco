package view;

import java.util.List;
import controller.Controller;
import game.Entity;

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
     * Draws the view. Must be called in every cycle of the gameLoop
     * @param gameEntities All the entities currently in the game
     */
    void draw(List<Entity> gameEntities);
    /**
     * @return the last input
     */
    List<String> getInput();
}
