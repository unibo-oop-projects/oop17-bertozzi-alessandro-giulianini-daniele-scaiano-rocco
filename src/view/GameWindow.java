package view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import game.Entity;
import game.GameMode;
import game.ID;
import utilities.ImageLoader;
import utilities.Pair;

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
    private final HeadUpDisplay hud;

    /**
     * @param mode the game mode chosen
     */
    public GameWindow(final GameMode mode) {
        this.hud = mode.equals(GameMode.SINGLEPLAYER) ? new SinglePlayerDisplay() : new MultiPlayerDisplay();
        this.setPreferredSize(new Dimension(ViewImpl.SCREEN_WIDTH, ViewImpl.SCREEN_HEIGHT));
        this.add(this.hud);
        final JButton test = new JButton("Test");
        test.addActionListener(e -> hud.render(null, 20, 2));
        this.add(test);
    }

    /**
     * @param entities all the entities in the game at the moment
     * @param score the current score
     * @param level the current level
     */
    public void render(final List<Entity> entities, final int score, final int level) {
        entities.stream().map(e -> new Pair<>(e, ImageLoader.loadImage(e)))
                         .forEach(p -> {
                             this.getGraphics().drawImage(p.getY(), 
                                     (int) p.getX().getPosition().getXCoordinate(), 
                                     (int) p.getX().getPosition().getYCoordinate(), 
                                     p.getX().getHitbox().getWidth(), 
                                     p.getX().getHitbox().getHeight(), null);
        });
        hud.render(entities.stream().filter(e -> e.getID().equals(ID.PLAYER) || e.getID().equals(ID.PLAYER2))
                         .collect(Collectors.toList()), score, level);
    }

    @Override
    public void paintComponent(final Graphics g) {
        super.paintComponent(g);
        g.drawImage(ImageLoader.loadBackground(GameWindow.TITLE), 0, 0, SwingUtilities.getWindowAncestor(this).getWidth(), SwingUtilities.getWindowAncestor(this).getHeight(),this);
    }
}
