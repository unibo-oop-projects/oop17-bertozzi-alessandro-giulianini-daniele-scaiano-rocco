package view;

import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JPanel;

import controller.Controller;
import game.Entity;
import view.MenuPanel.MenuType;

/**
 * The implementation of the view. We chose to use swing.
 */
public final class ViewImpl extends JFrame implements View {
    /**
     * The width of the main window. 
     */
    public static final int SCREEN_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().width / 6 * 5;
    /**
     * The height of the main window.
     */
    public static final int SCREEN_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().height / 6 * 5;
    private static final int AVERAGE_TITLE_RELATIVE_SIZE = 25;
    private static final int AVERAGE_SIDE_BORDERS_RELATIVE_SIZE = 200;
    private final Controller controller;
    private final JPanel mainPanel;
    private final CardLayout cards = new CardLayout();
    private final List<String> currentCards;

    /**
     * Creates the JFrame which will host all the windows of our application.
     * @param controller the controller of the game
     */
    public ViewImpl(final Controller controller) {
        this.setTitle("SpaceWar 2.0");
        this.controller = controller;
        this.currentCards = new ArrayList<>();
//        this.setMinimumSize(new Dimension(SCREEN_WIDTH + SCREEN_WIDTH / AVERAGE_SIDE_BORDERS_RELATIVE_SIZE, 
//                                            SCREEN_HEIGHT + SCREEN_HEIGHT / AVERAGE_TITLE_RELATIVE_SIZE));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);        //to change
        this.mainPanel = new JPanel(cards);
        this.mainPanel.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.add(mainPanel);
        this.switchWindow(new MenuPanel(this, MenuType.Start), MenuPanel.title);
        this.setSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
//        this.pack();  //to change
        this.setLocationRelativeTo(null);
    }

    @Override
    public void start() {
        this.setVisible(true);
    }

    @Override
    public void draw(final List<Entity> gameEntities, final int score, final int level) {
        final GameWindow window =  (GameWindow) Arrays.stream(this.mainPanel.getComponents())
                                                         .filter(comp -> comp.isVisible())
                                                         .findFirst()
                                                         .get();
        window.render(gameEntities, score, level);
    }
    /**
     * Adds a new Window to the cardLayout.
     * 
     * @param window the new Window to be added
     * @param title a String identifying the new Window
     */
    private void addWindow(final JPanel window, final String title) {
        if (!this.currentCards.contains(title)) {
            this.mainPanel.add(window, title);
            this.currentCards.add(title);
        }
    }

    @Override
    public void switchWindow(final JPanel window, final String title) {
        this.addWindow(window, title);
        this.cards.show(this.mainPanel, title);
    }

    @Override
    public void resetToMenu() {
        Arrays.stream(this.mainPanel.getComponents()).skip(1).forEach(p -> this.mainPanel.remove(p));
        this.currentCards.removeIf(s -> !s.equals(SwingMenu.TITLE));
    }

    @Override
    public Controller getController() {
       return this.controller;
    }
}
