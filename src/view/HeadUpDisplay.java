package view;

import java.util.List;

import javax.swing.JPanel;

import game.GameObject;

/**
 *
 */
public abstract class HeadUpDisplay extends JPanel {
    /**
     * Render the display.
     * @param list the player/s
     * @param score the current score
     * @param level the current level
     */
    public abstract void render(List<GameObject> list, int score, int level);
}
