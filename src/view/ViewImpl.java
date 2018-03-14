package view;

import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Toolkit;
import java.util.Arrays;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JPanel;

import controller.Controller;
import game.Entity;
import utilities.ImageLoader;
import utilities.Pair;

/**
 *
 */
public final class ViewImpl extends JFrame implements View {
    /**
     * 
     */
    private static final long serialVersionUID = 4682353300719766083L;
    /**
     * The width of the main window. 
     */
    public static final int SCREEN_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().width / 6 * 5;
    /**
     * The height of the main window.
     */
    public static final int SCREEN_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().height / 6 * 5;

    private Controller controller;
    private final JPanel mainPanel;
    private final CardLayout cards = new CardLayout();

    /**
     * Creates the JFrame which will host all the windows of our application.
     */
    public ViewImpl() {
        this.setTitle("SpaceWar 2.0");
        this.setMinimumSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.mainPanel = new JPanel(cards);
        this.add(mainPanel);
        this.mainPanel.add(new Menu(this), Menu.TITLE);
        this.setVisible(true);
    }

    @Override
    public void setController(final Controller controller) {
        this.controller = controller;
    }

    @Override
    public void draw(final List<Entity> gameEntities) {
        final Graphics graphics =  Arrays.stream(this.mainPanel.getComponents())
                                           .filter(comp -> comp.isVisible())
                                           .findFirst()
                                           .get().getGraphics();
        gameEntities.stream().map(e -> new Pair<>(e, ImageLoader.loadImage(e)))
                             .forEach(p -> {
                                 graphics.drawImage(p.getY(), (int) p.getX().getX(), 
                                         (int) p.getX().getY(), 16, 16, null);
                             });
    }

    @Override
    public List<String> getInput() {
        // TODO Auto-generated method stub
        return null;
    }

    /**
     * Adds a new Window to the cardLayout.
     * 
     * @param window the new Window to be added
     * @param title a String identifying the new Window
     */
    public void addWindow(final JPanel window, final String title) {
        this.mainPanel.add(window, title);
    }

    /**
     * Switches the window to another one in the cardLayout.
     * 
     * @param title the String identifying the Window
     */
    public void switchWindow(final String title) {
        this.cards.show(this.mainPanel, title);
    }
}
