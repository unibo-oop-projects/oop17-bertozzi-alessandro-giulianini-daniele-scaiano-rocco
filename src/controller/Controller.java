package controller;

import game.GameState;
import view.View;

/**
 *
 */
public interface Controller {
    /**
     * Sets the window.
     * @param view the GUI of the application
     */
    void setView(View view);
    /**
     * Starts the gameLoop.
     */
    void startGameLoop();
    /**
     * Stops the gameLoop.
     */
    void abortGameLoop();
    /**
     * Pauses the game.
     */
    void pauseGameLoop();
    /**
     * Resumes the game.
     */
    void resumeGameLoop();
    /**
     * Checks if the game is running, paused or ended.
     * @return the state of the game
     */
    GameState checkGameState();
}
