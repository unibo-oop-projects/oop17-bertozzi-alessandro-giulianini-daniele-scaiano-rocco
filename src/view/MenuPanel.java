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
    public static final String title = "Menu";

    enum MenuType {
        Start, Pause;
    }

    public MenuPanel(final View view, final MenuType type) {
        super(view, MenuPanel.title);
        this.type = type;
        this.selectionPlayerScreen = new SelectionPlayerPanel(view);
        this.highScoresScreen = new HighScoresPanel(view);

        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        try {
            ge.registerFont(Font.createFont(Font.TRUETYPE_FONT, new File("res/bgothm.ttf")));
            //col JAR cambia così:
            //InputStream is = ImageLoader.class.getResourceAsStream("/bgothm.ttf");
            //ge.registerFont(Font.createFont(Font.TRUETYPE_FONT, is)))
        } catch (FontFormatException | IOException e1) {
            System.out.println("Error loading font" + e1);
        }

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
                this.getView().getController().resumeGameLoop();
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
                this.getView().getController().abortGameLoop();
                //new EndScreen().display();
            }
            Runtime.getRuntime().exit(0);        //System.exit(0);
        });
        this.add(Box.createVerticalGlue());
    }

    private void displayInstructionPanel() {
        //this.view.getController().getInstructions() ??
        JOptionPane.showMessageDialog(this, "Player 1 will be able to move by pressing " 
                + "the arrow keys." 
                + "\nPlayer 2 will be able to move by pressing" 
                + "the W,A,S,D keys.");
    }

}
