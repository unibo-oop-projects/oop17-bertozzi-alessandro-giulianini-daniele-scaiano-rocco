package view;

import java.util.List;

import javax.swing.JPanel;

import game.Entity;

/**
 *
 */
public abstract class HeadUpDisplay extends JPanel {
    /**
     * Render the display.
     * @param entity the player/s
     * @param score the current score
     * @param level the current level
     */
    public abstract void render(List<Entity> entity, final int score, final int level);
}
