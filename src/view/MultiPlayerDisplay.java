package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import game.GameObject;
import game.Player;

import javax.swing.GroupLayout.Alignment;


/**
 *
 */
public final class MultiPlayerDisplay extends HeadUpDisplay {

    private final JProgressBar pBar1;
    private final JProgressBar pBar2;
    private final JTextField player1;
    private final JTextField player2;
    /**
     *
     */
    public MultiPlayerDisplay() {
        final GroupLayout group = new GroupLayout(this);
        this.setLayout(group);
        this.setBackground(Color.BLACK);
        this.setOpaque(false);
        this.player1 = this.setTextField();
        this.player1.setText("Player 1");
        this.player2 = this.setTextField();
        this.player2.setText("Player 2");
        this.pBar1 = this.setProgressBar();
        this.pBar2 = this.setProgressBar();
        group.setAutoCreateContainerGaps(true);
        group.setHorizontalGroup(group.createSequentialGroup()
                .addContainerGap()
                .addGroup(group.createParallelGroup(Alignment.TRAILING)
                        .addComponent(this.player1)
                        .addComponent(this.pBar1))
                .addGap(ViewImpl.SCREEN_WIDTH / 3)
                .addGroup(group.createParallelGroup(Alignment.TRAILING)
                        .addComponent(this.player2)
                        .addComponent(this.pBar2))
                );
        group.setVerticalGroup(group.createSequentialGroup()
                .addGroup(group.createParallelGroup(Alignment.BASELINE)
                        .addComponent(this.player1)
                        .addComponent(this.player2))
                .addGroup(group.createParallelGroup(Alignment.BASELINE)
                        .addComponent(this.pBar1)
                        .addComponent(this.pBar2))
                );
    }

    @Override
    public void render(final List<Player> entity, final int score, final int level) { 
        this.pBar1.setValue(entity.get(0).getHealth());
        this.pBar1.setForeground(new Color((255 * (100 - pBar1.getValue()))/100, 255 * pBar1.getValue()/100, 0));
        this.pBar2.setValue(entity.get(1).getHealth());
        this.pBar2.setForeground(new Color((255 * (100 - pBar2.getValue()))/100, 255 * pBar2.getValue()/100, 0));
    }
 
    /**
     * @return a new JProgressBar with specific properties
     */
    private JProgressBar setProgressBar() {
        final JProgressBar temp = new JProgressBar(0, 100);
        temp.setMinimumSize(new Dimension(ViewImpl.SCREEN_WIDTH / 4, ViewImpl.SCREEN_HEIGHT / 25));
        temp.setValue(100);
        temp.setBackground(Color.BLACK);
        temp.setForeground(Color.GREEN);
        return temp;
    }

    /**
     * @return a new JTextField with specific properties
     */
    private JTextField setTextField() {
        final JTextField text = new JTextField(20);
        text.setFont(new Font("arial", 2, ViewImpl.SCREEN_HEIGHT / 35));
        text.setEditable(false);
        text.setForeground(Color.WHITE);
        text.setBorder(BorderFactory.createEmptyBorder());
        text.setOpaque(false);
        text.setHorizontalAlignment(SwingConstants.CENTER);
        return text;
    }

    @Override
    public void paintComponent(final Graphics g) {
        super.paintComponent(g);
    }
}
