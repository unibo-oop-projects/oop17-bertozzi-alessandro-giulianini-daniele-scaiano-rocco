package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * Menu of the game.
 */
public final class Menu extends JPanel {
    /**
     * 
     */
    private static final long serialVersionUID = -6083177546472946728L;
    /**
     * The title of the panel used to know what the view is displaying.
     */
    public static final String TITLE = "Menu";
    private static final Dimension BUTTON_SIZE = new Dimension(ViewImpl.SCREEN_WIDTH / 5, 
                                                                 ViewImpl.SCREEN_HEIGHT / 8);
    private static final int BUTTON_X_POSITION = ViewImpl.SCREEN_WIDTH / 5 * 2;
    private static final int BUTTON_Y_POSITION = ViewImpl.SCREEN_HEIGHT / 3;
    private static final int MENU_X_POSITION = ViewImpl.SCREEN_WIDTH / 5 * 2;
    private static final int MENU_Y_POSITION = ViewImpl.SCREEN_HEIGHT / 4;
    private final JButton play;

    /**
     * @param view the view where the menu is displayed
     */
    public Menu(final ViewImpl view) {
        this.setPreferredSize(new Dimension(ViewImpl.SCREEN_WIDTH, ViewImpl.SCREEN_HEIGHT));
        this.setBackground(Color.BLACK);
        this.play = new JButton("Play");
        this.play.setOpaque(false);
        this.play.setContentAreaFilled(false);
        this.play.addActionListener(e -> {
            view.addWindow(new GameWindow(ViewImpl.SCREEN_WIDTH, ViewImpl.SCREEN_HEIGHT), GameWindow.TITLE);
            view.switchWindow(GameWindow.TITLE);
        });
        this.add(play);
    }

    @Override
    public void paintComponent(final Graphics g) {
        super.paintComponent(g);
        final Font fnt = new Font("arial", 2, Math.min(this.getHeight(), this.getWidth()) / 5);
        final Font fnt2 = new Font("times new roman", 2, Math.min(this.getHeight(), this.getWidth()) / 8);

        g.setFont(fnt);
        g.setColor(Color.WHITE);
        g.drawString("Menu", MENU_X_POSITION, MENU_Y_POSITION);

        this.play.setFont(fnt2);
        this.play.setForeground(Color.WHITE);
        this.play.setLocation(BUTTON_X_POSITION, BUTTON_Y_POSITION);
        this.play.setSize(BUTTON_SIZE);
        }
}
