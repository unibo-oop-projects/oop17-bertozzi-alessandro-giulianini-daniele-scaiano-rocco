package view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import game.GameMode;
import game.GameObject;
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
    }

    /**
     * @param gameEntities all the entities in the game at the moment
     * @param score the current score
     * @param level the current level
     */
    public void render(final List<GameObject> gameEntities, final int score, final int level) {
        //DEVO USARE UNA STRONZA BUFFEREDIMAGE O QUELLE STUPIDE ENTITY SARANNO BLOCCATE ALLA DIMENSIONE SCELTA INIZIALMENTE FUCK!
        //CON UNA BUFFEREDIMAGE E MOLTO SUDORE POSSO FAR SI CHE QUANDO FACCIO RENDER CONTROLLO SE LA DIMENSIONE DELLO SCHERMO E VARIATA
        //E IN CASO AFFERMATIVO, GRAZIE ALLE PROPORZIONI RIDIMENSIONARE LE ENTITY SENZA MODIFICARLE. IL RIDIMENSIONAMENTO é SOLO GRAFICO
        // NON SO QUANTO IMPATTERA' SULLE PRESTAZIONI. LASCEREI QUESTO COME ULTIMO ASPETTO NEL CASO IN CUI CI SIA TEMPO. LA GUI SE LA BECCANO NON RESIZABLE MA
        //ADATTABILE AD OGNI SCHERMO (IN TEORIA);
        //CERCHIAMO DI RENDERE IL TUTTO PIU' "LIBERO" COSi' CHE RENDERE RESIZABLE SIA MENO FATICOSO POSSIBILE(SWING....)
        gameEntities.stream().map(e -> new Pair<>(e, ImageLoader.loadImage(e)))
                         .forEach(p -> {
                             this.getGraphics().drawImage(p.getY(), 
                                     p.getX().getPosition().getX().intValue(), 
                                     p.getX().getPosition().getY().intValue(), 
                                     (int) p.getX().getHitbox().getCenterX(), 
                                     (int) p.getX().getHitbox().getCenterY(), null);
        });
        hud.render(gameEntities.stream().filter(e -> e.getID().equals(ID.PLAYER) || e.getID().equals(ID.PLAYER2))
                         .collect(Collectors.toList()), score, level);
    }

    @Override
    public void paintComponent(final Graphics g) {
        super.paintComponent(g);
        final JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
        g.drawImage(ImageLoader.loadBackground(GameWindow.TITLE), 0, 0, frame.getWidth(), frame.getHeight() - frame.getInsets().top, this);
    }
}
