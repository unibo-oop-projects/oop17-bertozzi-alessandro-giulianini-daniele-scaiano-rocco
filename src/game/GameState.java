package game;

/**
 * Current state of the game.
 */
public enum GameState {
    /**
     * Game running in SinglePlayer mode.
     */
    SINGLEPLAYER,
    /**
     * Game running in MultiPlayer mode.
     */
    MULTIPLAYER,
    /**
     * Game won.
     */
    WON,
    /**
     * Game lost.
     */
    LOST;
}
