package view;

import java.util.List;

import game.Entity;
import game.GameMode;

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
     * @param state the mode of the game
     */
    public void render(final List<Entity> entity, final GameMode state) {
        if (state.equals(GameMode.SINGLEPLAYER)) {
        } else {
        }
    }
}
