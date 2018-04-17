package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import game.GameMode;

public class SelectionPlayerPanel extends GamePanel {

    private static final long serialVersionUID = 1L;

    public SelectionPlayerPanel(final ViewImpl view) {
        super(view, "SelectionPlayerScreen");
        
        this.setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        
        this.add(Box.createRigidArea(BUTTON_SIZE));
        
        final JLabel title = new JLabel("Select player Mode");
        title.setAlignmentX(CENTER_ALIGNMENT);
        title.setFont(new Font("BankGothic Md BT", Font.BOLD, BUTTON_SIZE.height*2/3)); //oppure /2
        title.setForeground(Color.WHITE);
        
        this.add(title);
        
        this.add(Box.createRigidArea(new Dimension(BUTTON_SIZE.width, BUTTON_SIZE.height*4/3)));
        
        final JPanel modes = new JPanel();    //def flowLayout
        modes.setMaximumSize(new Dimension((int)(BUTTON_SIZE.getWidth()*3),  (int)(BUTTON_SIZE.getHeight()*2)));
        modes.setOpaque(false);

        this.add(modes);
        
        final ActionListener al = e -> {
            //this.getView().getController().startGameLoop(GameMode.valueOf(GameMode.class, ((JButton)(e.getSource())).getText()));
        };
        this.prepareButton(GameMode.SINGLEPLAYER.name(), modes).addActionListener(al);
        this.prepareButton(GameMode.MULTIPLAYER.name(), modes).addActionListener(al);
        this.prepareButton("back", this).addActionListener(e -> {
            this.getView().switchWindow(this, "Menu");     //questo è il titolo che ho messo nel costruttore del Menu
        });
    }
}
