package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import game.Player;

/**
 * Head-up-display it displays health-bar and score both for singlePlayer and MultiPlayer.
 */
public final class SinglePlayerDisplay extends HeadUpDisplay {
 
    private static final int HEALTH_BAR_MAX_VALUE = 100;
    private static final int HEALTH_BAR_MIN_VALUE = 0; 
    private final JProgressBar pBar;
    private final JTextField score;
    private final JTextField level;
    /**
     *
     */
    public SinglePlayerDisplay() {
        final GroupLayout group = new GroupLayout(this);
        this.setLayout(group);
        this.setOpaque(false);
        this.pBar = new JProgressBar(HEALTH_BAR_MIN_VALUE, HEALTH_BAR_MAX_VALUE);
        this.pBar.setMinimumSize(new Dimension(ViewImpl.SCREEN_WIDTH / 4, ViewImpl.SCREEN_HEIGHT / 25));
        this.pBar.setValue(100);
        this.pBar.setBackground(Color.BLACK);
        this.pBar.setForeground(Color.GREEN);
        this.score = this.setTextFieldProperties();
        this.level = this.setTextFieldProperties();
        group.setAutoCreateContainerGaps(true);
        group.setHorizontalGroup(group.createSequentialGroup()
                .addContainerGap()
                .addComponent(this.pBar)
                .addGap(ViewImpl.SCREEN_WIDTH / 2)
                .addGroup(group.createParallelGroup(Alignment.TRAILING)
                    .addComponent(this.score)
                    .addComponent(this.level))
                );
        group.setVerticalGroup(group.createSequentialGroup()
                .addGroup(group.createParallelGroup(Alignment.BASELINE)
                        .addComponent(this.pBar)
                        .addComponent(this.score))
                .addComponent(this.level)
                );
    }
 
    @Override
    public void render(final List<Player> entity, final int score, final int level) {
        this.level.setText("Level " + level);
        this.score.setText(Integer.toString(score));
        if (entity.get(0).getShield() > 0) {
            this.pBar.setValue(entity.get(0).getShield());
            this.pBar.setForeground(Color.BLUE);
        } else {
            this.pBar.setValue(entity.get(0).getHealth());
            this.pBar.setForeground(new Color((255 * (100 - this.pBar.getValue()))/100, 255 * this.pBar.getValue()/100, 0));
        }
    }

    /**
     * @return a new JTextField with specific properties
     */
    private JTextField setTextFieldProperties() {
        final JTextField text = new JTextField(10);
        text.setFont(new Font("arial", 2, ViewImpl.SCREEN_HEIGHT / 25));
        text.setEditable(false);
        text.setBorder(BorderFactory.createEmptyBorder());
        text.setOpaque(false);
        text.setForeground(Color.WHITE);
        text.setHorizontalAlignment(SwingConstants.RIGHT);
        return text;
    }
    @Override
    public void paintComponent(final Graphics g) {
    }
}
