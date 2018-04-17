package view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import controller.KeyInput;
import game.GameMode;
import game.GameObject;
import game.ID;
import game.Player;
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
     * An identifier for the panel.
     */
    public static final String TITLE = "Game";
    private final HeadUpDisplay hud;
    private List<Pair<GameObject, Image>> objects;

    /**
     * @param mode the game mode chosen
     * @param input the class that will catch the input from keyboard
     */
    public GameWindow(final GameMode mode, final KeyInput input) {
        this.objects = Collections.synchronizedList(new LinkedList<>());
        this.setFocusable(true);
        this.setDoubleBuffered(true);
        this.hud = mode.equals(GameMode.SINGLEPLAYER) ? new SinglePlayerDisplay() : new MultiPlayerDisplay();
        this.setPreferredSize(new Dimension(ViewImpl.SCREEN_WIDTH, ViewImpl.SCREEN_HEIGHT));
        this.add(this.hud);
        this.addKeyListener(input);
    }

    /**
     * @param gameEntities all the entities in the game at the moment
     * @param score the current score
     * @param level the current level
     */
    public void render(final List<GameObject> gameEntities, final int score, final int level) {
        this.objects.clear();
        gameEntities.stream().filter(e -> e.getHitbox() != null).map(e -> new Pair<>(e, ImageLoader.loadImage(e)))
        .forEach(p -> this.objects.add(p));
        this.repaint();
        hud.render(gameEntities.stream().filter(e -> e.getID().equals(ID.PLAYER) || e.getID().equals(ID.PLAYER2))
                         .map(e -> (Player) e).collect(Collectors.toList()), score, level);
    }

    @Override
    public void paintComponent(final Graphics g) {
        super.paintComponent(g);
        final JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
        g.drawImage(ImageLoader.loadBackground(GameWindow.TITLE), 0, 0, frame.getWidth(), frame.getHeight() - frame.getInsets().top, this);
        this.objects.forEach(p -> {
            g.drawImage(p.getY(), 
            (int) p.getX().getHitbox().getMinX(),
            (int) p.getX().getHitbox().getMinY(), 
            (int) p.getX().getHitbox().getWidth(), 
            (int) p.getX().getHitbox().getHeight(), null);
        });
    }
}
