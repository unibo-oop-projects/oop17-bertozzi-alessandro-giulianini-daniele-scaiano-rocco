package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.io.IOException;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class MenuPanel extends GamePanel {
    private static final long serialVersionUID = 1L;
    private final GamePanel selectionPlayerScreen;
    private final GamePanel highScoresScreen;
    private final MenuType type;
    public static final String TITLE = "Menu";

    enum MenuType {
        Start, Pause;
    }

    public MenuPanel(final View view, final MenuType type) {
        super(view, MenuPanel.TITLE);
        this.type = type;
        this.selectionPlayerScreen = new SelectionPlayerPanel(view);
        this.highScoresScreen = new HighScoresPanel(view);

        this.setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));

        this.add(Box.createVerticalGlue());

        final JLabel title = new JLabel("SPACE WAR"); //title
        title.setAlignmentX(CENTER_ALIGNMENT);
        title.setFont(new Font("BankGothic Md BT", Font.BOLD, BUTTON_SIZE.height));
        title.setForeground(Color.WHITE);
        this.add(title);

        this.add(Box.createVerticalGlue());

        if (this.type == MenuType.Pause) {
            this.prepareButton("Back To Game", this).addActionListener(e -> {
                this.getView().getObserver().notify(this, ViewState.RESUME);
            });
        }
        this.prepareButton("New Game", this).addActionListener(e -> {
            this.selectionPlayerScreen.display();
        });
        this.prepareButton("Instructions", this).addActionListener(e -> {
            this.displayInstructionPanel();
        });
        this.prepareButton("High Scores", this).addActionListener(e -> {
            this.highScoresScreen.display();
        });
        this.prepareButton("Close", this).addActionListener(e -> {
            if (this.type == MenuType.Pause) {
                this.getView().getObserver().notify(this, ViewState.ABORT);
                //new EndScreen().display();
            }
            Runtime.getRuntime().exit(0);        //System.exit(0);
        });
        this.add(Box.createVerticalGlue());
    }

    private void displayInstructionPanel() {
        //this.view.getController().getInstructions() ??
        JOptionPane.showMessageDialog(this, "Singleplayer:"
                + "\nPlayer moves by pressing arrow keys. " 
                + "\nPlayer shots by pressing -."
                + "\n\nMultiplayer:"
                + "\nPlayer 1 moves by pressing arrow keys and shots by pressing -. " 
                + "\nPlayer 2 moves by pressing W, A, S, D keys and shots by pressing the spacebar."
                + "\n\nYou can also pause by pressing P");
    }

}
