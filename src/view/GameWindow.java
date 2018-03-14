package view;

import java.awt.Color;
import java.awt.Dimension;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JPanel;

import game.Entity;
import game.GameState;
import game.ID;
import utilities.ImageLoader;
import utilities.Pair;

/**
 *
 */
public final class GameWindow extends JPanel implements ActiveWindow {
    /**
     * 
     */
    private static final long serialVersionUID = 7717206657244362707L;
    /**
     * An identifier for the Panel.
     */
    public static final String TITLE = "Game";
    private final HUD hud;

    /**
     * 
     */
    public GameWindow() {
        this.hud = new HUD();
        this.setPreferredSize(new Dimension(ViewImpl.SCREEN_WIDTH, ViewImpl.SCREEN_HEIGHT));
        this.setBackground(Color.BLUE);
    }

    @Override
    public void render(final List<Entity> entities, final GameState state) {
        entities.stream().map(e -> new Pair<>(e, ImageLoader.loadImage(e)))
                         .forEach(p -> {
                             this.getGraphics().drawImage(p.getY(), (int) p.getX().getX(), 
                                     (int) p.getX().getY(), 16, 16, null);
        });
        hud.render(entities.stream().filter(e -> e.getID().equals(ID.PLAYER) || e.getID().equals(ID.PLAYER2))
                         .collect(Collectors.toList()), state);
    }
}
