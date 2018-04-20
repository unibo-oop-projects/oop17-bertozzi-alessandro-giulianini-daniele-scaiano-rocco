package view;


import java.util.stream.Collectors;

//import javax.swing.JTextArea;
import javax.swing.JTextPane;

public class HighScoresPanel extends GamePanel {

    private static final long serialVersionUID = 1L;
    public static final String title = "HighScoresScreen";
    private final JTextPane jt = new JTextPane();

    public HighScoresPanel(final View view) {
        super(view, "HighScoresScreen");
        this.add(jt);
        jt.setEditable(false);
//        this.updateHighScorePanel();
    }

    private void updateHighScorePanel() {
        this.jt.setText(this.getView().getController().getHighscoreManager().getHighscores().stream()
                                                                                            .collect(Collectors.joining("\n"))); 
    }

    @Override
    public void display() {
        this.updateHighScorePanel();
        this.getView().switchWindow(this, HighScoresPanel.title);
    }
}