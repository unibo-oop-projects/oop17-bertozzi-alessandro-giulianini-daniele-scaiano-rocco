package view;


import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.util.stream.Collectors;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
//import javax.swing.JTextArea;
import javax.swing.JTextPane;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;

import view.MenuPanel.MenuType;

public class HighScoresPanel extends GamePanel {

    private static final long serialVersionUID = 1L;
    public static final String title = "HighScoresScreen";
    private final JTextPane jt = new JTextPane();

    public HighScoresPanel(final View view) {
        super(view, HighScoresPanel.title);

        jt.setEditable(false);

        this.setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));

                final JLabel title = new JLabel("HighScores"); //title
                title.setAlignmentX(CENTER_ALIGNMENT);
                title.setFont(new Font("BankGothic Md BT", Font.BOLD, BUTTON_SIZE.height/2));
                title.setForeground(Color.WHITE);
                this.add(title);

        this.add(Box.createVerticalGlue()); 

        this.add(jt);

        this.add(Box.createVerticalGlue());
        
        SimpleAttributeSet attribs = new SimpleAttributeSet();  
        StyleConstants.setAlignment(attribs , StyleConstants.ALIGN_CENTER);  
        jt.setParagraphAttributes(attribs, true);
        jt.setMaximumSize(new Dimension(ViewImpl.SCREEN_WIDTH/2, ViewImpl.SCREEN_HEIGHT/2));

        jt.setOpaque(true);
        this.prepareButton("Back", this).addActionListener(e -> {
            this.getView().switchWindow(this, MenuPanel.title);
        });
        
        this.add(Box.createVerticalGlue());
        //this.updateHighScorePanel();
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