package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import game.GameMode;

/**
 *
 */
public final class EndScreen extends JPanel {
    /**
     * A string identifying this panel.
     */
    public static final String TITLE = "End Screen";
    private static final List<String> NOT_USEFUL = Arrays.asList("You're not that good....", "Try again", 
            "Maybe next time you won't die so miserably", "Why you clicked here?", 
            "Wow, that was a good one.... if you were a monkey", "Looser");
    private static final String SECRET = new String("I HATE SWING!");
    private final BackgroundAnimator bgAnimator = new BackgroundAnimator(TITLE);
    private final JButton backToMenu;
    private final JButton text;
    private final String funnyText;
    /**
     * @param mode the gameMode played
     * @param player1Won the result of the game
     * @param score 
     * @param view 
     */
    public EndScreen(final GameMode mode, final boolean player1Won, final int score, final View view) {
        this.funnyText = generateRandomText();
        this.backToMenu = new JButton("Back");
        if (mode.equals(GameMode.MULTIPLAYER) && player1Won) {
            this.text = new JButton("Player 1 Won");
        } else if (mode.equals(GameMode.MULTIPLAYER) && !player1Won) {
            this.text = new JButton("Player 2 Won");
        } else {
            this.text = new JButton("Score: " + score);
        }
        this.backToMenu.addActionListener(e -> view.resetToMenu());
        this.backToMenu.setBorder(BorderFactory.createEmptyBorder());
        this.backToMenu.setBackground(Color.BLACK);
        this.backToMenu.setForeground(Color.BLACK);
        this.backToMenu.setOpaque(false);
        this.text.setBorder(BorderFactory.createEmptyBorder());
        this.text.setBackground(Color.BLACK);
        this.text.setForeground(Color.BLACK);
        this.text.addActionListener(e -> JOptionPane.showMessageDialog(this, "You're not that good..."));
        this.text.setOpaque(false);
        this.setLayout(new GridLayout(6, 5));
        IntStream.range(0,12).forEach(i -> this.add(Box.createRigidArea(new Dimension(0,0))));
        this.add(this.text);
        IntStream.range(0,4).forEach(i -> this.add(Box.createRigidArea(new Dimension(0,0))));
        this.add(backToMenu);
        IntStream.range(0,12).forEach(i -> this.add(Box.createRigidArea(new Dimension(0,0))));
        this.repaint();
    }
    
    @Override
    public void paintComponent(final Graphics g) {
        super.paintComponent(g);
        this.backToMenu.setFont(new Font("arial", 2, this.getHeight() / 15));
        this.text.setFont(new Font("arial", 2, this.getHeight() / 20));
        g.drawImage(bgAnimator.loadImage(), 0, 0, this.getWidth(), this.getHeight(), this);
    }
    
    private String generateRandomText() {
        Random random = new Random();
        if (random.nextInt(1000) == 4) {
            return SECRET;
        } else {
            return NOT_USEFUL.get(random.nextInt(6));
        }
    }
}
