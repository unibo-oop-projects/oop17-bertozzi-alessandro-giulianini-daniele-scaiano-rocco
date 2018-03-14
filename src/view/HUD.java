package view;

import java.util.List;

import game.Entity;
import game.GameState;

/**
 * Heads-up-display it displays health-bar and score both for singlePlayer and MultiPlayer.
 */
public final class HUD {
    /**
     *
     */
    public HUD() { }
    /**
     * @param entity the player or one of them
     * @param state the state of the game
     */
    public void render(final List<Entity> entity, final GameState state) {
        if (state.equals(GameState.SINGLEPLAYER)) {
        } else {
        }
    }
}
