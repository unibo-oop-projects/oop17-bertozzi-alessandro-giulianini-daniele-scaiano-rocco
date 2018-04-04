package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import game.GameMode;
import utilities.ImageLoader;

/**
 *
 */
public final class EndScreen extends JPanel {
    /**
     * A string identifying this panel.
     */
    public static final String TITLE = "End Screen";
    private final String toDisplay;
    private final int score;
    /**
     * @param mode the gameMode played
     * @param player1Won the result of the game
     * @param score 
     */
    public EndScreen(final GameMode mode, final boolean player1Won, final int score) {
        this.score = score;
        if (mode.equals(GameMode.SINGLEPLAYER) && player1Won) {
            this.toDisplay = "You Won";
        } else if (mode.equals(GameMode.SINGLEPLAYER) && !player1Won) {
            this.toDisplay = "You Lost";
        } else if (mode.equals(GameMode.MULTIPLAYER) && player1Won) {
            this.toDisplay = "Player 1 Won";
        } else {
            this.toDisplay = "Player 2 Won";
        }
    }
    @Override
    public void paintComponent(final Graphics g) {
        g.drawImage(ImageLoader.loadBackground(TITLE), 0, 0, SwingUtilities.getWindowAncestor(this).getWidth(), SwingUtilities.getWindowAncestor(this).getHeight(), this);
        g.setFont(new Font("arial", 2, this.getHeight() / 10));
        g.setColor(Color.BLACK);
        g.drawString(this.toDisplay, this.getWidth() / 12 * 5, this.getHeight() / 3);
        g.setFont(new Font("arial", 2, this.getHeight() / 25));
        if (this.score > 0) {
            g.drawString("Score : " + Integer.toString(score), this.getWidth() / 12 * 5, this.getHeight() / 12 * 7);
        }
    }
}
