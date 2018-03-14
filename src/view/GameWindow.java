package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;

/**
 *
 */
public final class GameWindow extends JPanel {
    /**
     * 
     */
    private static final long serialVersionUID = 7717206657244362707L;
    /**
     * An identifier for the Panel.
     */
    public static final String TITLE = "Game";

    /**
     * 
     */
    public GameWindow() {
        this.setPreferredSize(new Dimension(ViewImpl.SCREEN_WIDTH, ViewImpl.SCREEN_HEIGHT));
        this.setBackground(Color.BLUE);
    }

    @Override
    public void paintComponent(final Graphics g) {
        super.paintComponent(g);
    }
}
