package controller;

import game.GameMode;
import game.GameState;
import view.View;

/**
 * The basic methods the controller needs to have.
 */
public interface Controller {
    /**
     * Sets the window.
     * @param view the GUI of the application
     */
    void setView(View view);

    /**
     * Starts the gameLoop.
     * @param mode the gamemode chosen
     */
    void startGame(GameMode mode);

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

    /**
     * @return the HighscoreManager
     */
    HighscoreManager getHighscoreManager();
}
