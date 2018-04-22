package view;

import java.util.List;

import javax.swing.JPanel;

import game.Player;

/**
 *
 */
public abstract class HeadUpDisplay extends JPanel {
    /**
     * 
     */
    private static final long serialVersionUID = -4247922448727764774L;

    /**
     * Render the display.
     * @param list the player/s
     * @param score the current score
     * @param level the current level
     */
    public abstract void render(List<Player> list, int score, int level);
}
