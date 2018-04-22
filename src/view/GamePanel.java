package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.GraphicsEnvironment;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

abstract public class GamePanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private final View view;
    private final String title;
    private final BackgroundAnimator animator = new BackgroundAnimator("Menu");

    //package private should be better
    public static final Dimension BUTTON_SIZE = new Dimension(ViewImpl.SCREEN_WIDTH / 4, ViewImpl.SCREEN_HEIGHT / 7);

    public GamePanel(final View view, final String title) {
        super();
        this.view = view;
        this.title = title;
        this.loadFont();
    }

    public void display() { //title is identifier for CardLayout
        this.view.switchWindow(this, this.title);
    }

    //package private
    protected JButton prepareButton(final String title, final JPanel panel /*,String pathToImage*/) {
        final JButton button = new JButton(title);
        button.setMaximumSize(new Dimension(BUTTON_SIZE.width, BUTTON_SIZE.height / 2));   //to have all equally broad in boxLayout
        button.setPreferredSize(new Dimension(BUTTON_SIZE.width, BUTTON_SIZE.height / 2)); //serve per flow layout
                            //button.setIcon(new ImageIcon(this.loadImage(pathToImage).getScaledInstance(30, 30, java.awt.Image.SCALE_SMOOTH)) );
                            //button.setIcon(new ImageIcon(this.ii.getScaledInstance(30, 30, java.awt.Image.SCALE_SMOOTH)) );
        button.setFont(new Font("BankGothic Md BT", Font.HANGING_BASELINE, BUTTON_SIZE.height / 3));
        button.setBackground(Color.WHITE);
        button.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(button);
        return button;
    }

    @Override
    protected void paintComponent(final Graphics g) { //to draw backGround
        g.drawImage(this.animator.loadImage(), 0, 0, this.getWidth(), this.getHeight(), this);
    }

    //package private
    protected View getView() {
        return this.view;
    }
    
    private void loadFont() {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        try {
            ge.registerFont(Font.createFont(Font.TRUETYPE_FONT, new File("res/bgothm.ttf")));
            //col JAR cambia così:
            //InputStream is = ImageLoader.class.getResourceAsStream("/bgothm.ttf");
            //ge.registerFont(Font.createFont(Font.TRUETYPE_FONT, is)))
        } catch (FontFormatException | IOException e1) {
            System.out.println("Error loading font" + e1);
        }
    }

}
