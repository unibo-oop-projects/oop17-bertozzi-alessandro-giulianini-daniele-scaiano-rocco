package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import game.GameMode;

/**
 * The start menu, first interaction with the user before beginning the game.
 **/
public final class SwingMenu extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final Dimension BUTTON_SIZE = new Dimension(ViewImpl.SCREEN_WIDTH / 5, ViewImpl.SCREEN_HEIGHT / 8);

    /**
     * title of the menu.
     */
    public static final String TITLE = "Menu";

    private final View view;

    /**
     * @param view
     *          the view of the game, that gets this menu displayed.
     */
    public SwingMenu(final ViewImpl view) {
        this.view = view;

        this.setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        this.setBackground(Color.BLACK);                //decorations
        final JLabel title = new JLabel("SPACE WAR");
        title.setAlignmentX(CENTER_ALIGNMENT);
        title.setFont(new Font("Arial", Font.PLAIN, BUTTON_SIZE.height));
        title.setForeground(Color.WHITE);
        this.add(title);
        this.add(Box.createRigidArea(BUTTON_SIZE));

        this.prepareButton("Play", this).addActionListener(e -> {
            this.createSelectionPlayerPanel();
        });
        this.prepareButton("Close", this).addActionListener(e -> {
            this.view.getController().abortGameLoop();
            Runtime.getRuntime().exit(0);       //System.exit(0); to avoid spotbugs warning
        });
        this.prepareButton("Instructions", this).addActionListener(e -> {
            this.createInstructionsPanel();
        });
        this.prepareButton("High Scores", this).addActionListener(e -> {
            this.createHighScoresPanel();
            //to add
        });
    }

    private void createSelectionPlayerPanel() { //me le decoro come voglio
        final JPanel choosep = new JPanel();
        choosep.setBackground(Color.BLACK);
        final ActionListener al = e -> {
            this.view.getController().startGame(GameMode.valueOf(GameMode.class, ((JButton) (e.getSource())).getText()));
        };
        this.prepareButton(GameMode.SINGLEPLAYER.name(), choosep).addActionListener(al);
        this.prepareButton(GameMode.MULTIPLAYER.name(), choosep).addActionListener(al);
        this.prepareButton("back", choosep).addActionListener(e -> {
            this.view.switchWindow(this, TITLE);
        });
        this.display(choosep, "ChoosePlayers");
    }

    private void createHighScoresPanel() {
    }

    private void createInstructionsPanel() {
        //this.view.getController().getInstructions() ..to add
        JOptionPane.showMessageDialog(this, "Player 1 will be able to move by pressing " 
                + "the arrow keys." 
                + "\nPlayer 2 will be able to move by pressing" 
                + "the W,A,S,D keys."
                + "\nIn singlePlayer press \"-\" to make the player shoot."
                + "\nIn MultiPlayer it shoots by pressing spacetab.");
    }

    private JButton prepareButton(final String title, final JPanel panel) { //solo qui indicherò il font e l'allineamento/contiene: testo del bottone, layout position, font e aggiunta al pannello
        final JButton button = new JButton(title);
        button.setSize(BUTTON_SIZE);
        button.setFont(new Font("Arial", Font.PLAIN, BUTTON_SIZE.height / 3));
        button.setBackground(Color.WHITE);
        button.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(button);
        return button;
    }

    private void display(final JPanel jp, final String title) {     //title is identifier for CardLayout
        //this.view.addWindow(jp, title);
        this.view.switchWindow(jp, title);
    }
}
