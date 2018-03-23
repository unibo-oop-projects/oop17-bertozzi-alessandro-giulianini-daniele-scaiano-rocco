package view;

import java.util.List;

import javax.swing.JPanel;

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
    /**
     * Switches the window to another one in the cardLayout.
     * 
     * @param window the window to be added or switched to
     * @param title the String identifying the Window
     */
    void switchWindow(JPanel window, String title);
}
