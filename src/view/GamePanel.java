package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

//classe che contiene tutti gli aspetti comuni fra i vari screen:
//stili dei caratteri, background e dimensioni


abstract public class GamePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private final ViewImpl view;      //DA CAMBIARE a View (interfaccia)
    private final String title;
    private BufferedImage background;

    //package private should be better
    public static final Dimension BUTTON_SIZE = new Dimension(ViewImpl.SCREEN_WIDTH / 4, ViewImpl.SCREEN_HEIGHT / 7);

    public GamePanel(final ViewImpl view, final String title) {
        super();
        this.view = view;
        this.title = title;
        this.loadBackGround();
    }

    public void display() { //title is identifier for CardLayout
        this.view.switchWindow(this, this.title);
    }

    //package private
    protected JButton prepareButton(final String title, final JPanel panel /*,String pathToImage*/) {//solo qui indicherò il font e l'allineamento/contiene: testo del bottone, layout position, font e aggiunta al pannello ed eventualmente la icona
        final JButton button = new JButton(title);
        button.setMaximumSize(new Dimension(BUTTON_SIZE.width,BUTTON_SIZE.height / 2));   //to have all  equals borad(width) in boxLayout
        //button.setPreferredSize(new Dimension(BUTTON_SIZE.width,BUTTON_SIZE.height/2) );        //serve per flow layout
                            //button.setIcon(new ImageIcon(this.loadImage(pathToImage).getScaledInstance(30, 30, java.awt.Image.SCALE_SMOOTH)) );
                            //button.setIcon(new ImageIcon(this.ii.getScaledInstance(30, 30, java.awt.Image.SCALE_SMOOTH)) );
        button.setFont(new Font("BankGothic Md BT", Font.HANGING_BASELINE, BUTTON_SIZE.height/3)); 
        button.setBackground(Color.WHITE);
        button.setAlignmentX(CENTER_ALIGNMENT);             
        panel.add(button);
        return button;
    }
    
    @Override
    protected void paintComponent(final Graphics g) { //to draw backGround
        g.drawImage(this.background, 0, 0, this.getWidth(), this.getHeight(), this);
    }
    
    private void loadBackGround() {
        try {
            this.background = ImageIO.read(new File("res/space-1728314_1920.jpg"));
        } catch (IOException e1) {
            JOptionPane.showMessageDialog(this, "error in loading image");
        }
    }
    
    //package private
    protected ViewImpl getView() {    //to change ViewImpl in View
        return this.view;
    }
    
}
