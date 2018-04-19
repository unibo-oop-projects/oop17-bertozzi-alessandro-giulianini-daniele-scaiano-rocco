package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.util.stream.IntStream;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import game.GameMode;

/**
 *
 */
public final class EndScreen extends JPanel {
    /**
     * A string identifying this panel.
     */
    public static final String TITLE = "End Screen";
    private static final int MULTIPLAYER_STRING_X_POSITION = ViewImpl.SCREEN_WIDTH / 3;
    private static final int SINGLEPLAYER_STRING_X_POSITION = ViewImpl.SCREEN_WIDTH / 5 * 2;
    private static final int STRING_Y_POSITION = ViewImpl.SCREEN_HEIGHT / 3;
    private final BackgroundAnimator bgAnimator = new BackgroundAnimator(TITLE);
    private final String toDisplay;
    private final int score;
    private final GameMode mode;
    private final JButton backToMenu = new JButton("Back");
    /**
     * @param mode the gameMode played
     * @param player1Won the result of the game
     * @param score 
     * @param view 
     */
    public EndScreen(final GameMode mode, final boolean player1Won, final int score, final View view) {
        this.score = score;
        this.mode = mode;
        if (mode.equals(GameMode.SINGLEPLAYER) && player1Won) {
            this.toDisplay = "You Won";
        } else if (mode.equals(GameMode.SINGLEPLAYER) && !player1Won) {
            this.toDisplay = "You Lost";
        } else if (mode.equals(GameMode.MULTIPLAYER) && player1Won) {
            this.toDisplay = "Player 1 Won";
        } else {
            this.toDisplay = "Player 2 Won";
        }
        this.backToMenu.addActionListener(e -> view.resetToMenu());
        this.setLayout(new GridLayout(6, 5));
        IntStream.range(0,17).forEach(i -> this.add(Box.createRigidArea(new Dimension(0,0))));
        this.add(backToMenu);
        IntStream.range(0,12).forEach(i -> this.add(Box.createRigidArea(new Dimension(0,0))));
    }
    @Override
    public void paintComponent(final Graphics g) {
        super.paintComponent(g);
        this.backToMenu.setFont(new Font("arial", 2, this.getHeight() / 15));
        this.backToMenu.setBorder(BorderFactory.createEmptyBorder());
        this.backToMenu.setBackground(Color.BLACK);
        this.backToMenu.setForeground(Color.WHITE);
        final JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
        g.drawImage(bgAnimator.loadImage(), 0, 0, frame.getWidth(), frame.getHeight() - frame.getInsets().top, this);
        g.setFont(new Font("arial", 2, this.getHeight() / 10));
        g.setColor(Color.BLACK);
        g.drawString(this.toDisplay, this.mode.equals(GameMode.SINGLEPLAYER) ? SINGLEPLAYER_STRING_X_POSITION : MULTIPLAYER_STRING_X_POSITION, STRING_Y_POSITION);
        g.setFont(new Font("arial", 2, this.getHeight() / 25));
        if (this.score > 0) {
            g.drawString("Score : " + Integer.toString(score), this.getWidth() / 12 * 5, this.getHeight() / 12 * 7);
        }
    }
}
