
package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import game.Bullet;
import game.Game;
import game.Player;
import view.ViewImpl;

/**
 * creating the class that manages the keyInput.
 *
 */
public class KeyInput extends KeyAdapter {
	
	private static final int NUMBER_OF_KEY_EACH_PLAYER_CAN_PRESS = 5;
	private boolean [] keyDownPlayer1 = new boolean[NUMBER_OF_KEY_EACH_PLAYER_CAN_PRESS];
	private boolean [] keyDownPlayer2 = new boolean[NUMBER_OF_KEY_EACH_PLAYER_CAN_PRESS];
	private final int VELOCITY = ViewImpl.SCREEN_WIDTH / 150;
	
	private boolean p1ShotReady = true;
        private boolean p2ShotReady = true;
        private int velocity;
	private boolean isPaused = false;
	private Game game;
	private Controller controller;
	
	/**
	 * standard constructor for the KeyInput.
	 * @param game {@link game.GameImpl}.
	 * @param controller {@link Controller}.
	 */
	public KeyInput(final Game game, final Controller controller) {
		this.game = game;
		this.controller = controller;
		for (int i = 0; i < 4; i++) {
			keyDownPlayer1[i] = false;
			keyDownPlayer2[i] = false;
		}
		calcVelocity();
	}
	
	private void calcVelocity() {
		
	}
	
	
	
	/**
	 * checks if any player presses any key and saves it in the appropriate slot in the boolean array.
	 * @param e event.
	 */
	public void keyPressed(final KeyEvent e) {
	    int key = e.getKeyCode();
	        switch (key) {
	        case KeyEvent.VK_UP : keyDownPlayer1[0] = true;
	        break;
	        case KeyEvent.VK_DOWN : keyDownPlayer1[1] = true;
	        break;
	        case KeyEvent.VK_LEFT : keyDownPlayer1[2] = true;
	        break;
	        case KeyEvent.VK_RIGHT : keyDownPlayer1[3] = true;
	        break;
	        case KeyEvent.VK_MINUS : keyDownPlayer1[4] = true;
	        break;
	        case KeyEvent.VK_W : keyDownPlayer2[0] = true;
	        break;
	        case KeyEvent.VK_S : keyDownPlayer2[1] = true;
	        break;
	        case KeyEvent.VK_A : keyDownPlayer2[2] = true;
	        break;
	        case KeyEvent.VK_D : keyDownPlayer2[3] = true;
	        break;
	        case KeyEvent.VK_SPACE : keyDownPlayer2[4] = true;
	        break;
	        case KeyEvent.VK_P : 
	            controller.pauseGameLoop();
//	            if (!isPaused) {
//	                controller.pauseGameLoop();
//	                this.isPaused = true; 
//	                }
//	            else {
//	                controller.resumeGameLoop();
//	                this.isPaused = false;
//	            }
	            break;
	        case KeyEvent.VK_ESCAPE : System.exit(0);
			default:
				break;
	        }
	}

	/**
	 * checks if any key is released.
	 * @param e event.
	 */
	public void keyReleased(final KeyEvent e) {
	    int key = e.getKeyCode();
            switch (key) {
            case KeyEvent.VK_UP : keyDownPlayer1[0] = false;
            break;
            case KeyEvent.VK_DOWN : keyDownPlayer1[1] = false;
            break;
            case KeyEvent.VK_LEFT : keyDownPlayer1[2] = false;
            break;
            case KeyEvent.VK_RIGHT : keyDownPlayer1[3] = false;
            break;
            case KeyEvent.VK_MINUS : keyDownPlayer1[4] = false;
            break;
            case KeyEvent.VK_W : keyDownPlayer2[0] = false;
            break;
            case KeyEvent.VK_S : keyDownPlayer2[1] = false;
            break;
            case KeyEvent.VK_A : keyDownPlayer2[2] = false;
            break;
            case KeyEvent.VK_D : keyDownPlayer2[3] = false;
            break;
            case KeyEvent.VK_SPACE : keyDownPlayer2[4] = false;
			default:
				break;
            }
	}
	
	
	/**
	 * updates players' input based on what is pressed.
	 */
    public void update() {
        final Player player1 = game.getPlayer().get(0);
        if ((this.keyDownPlayer1[0] && this.keyDownPlayer1[1]) || (!this.keyDownPlayer1[0] && !this.keyDownPlayer1[1])) {
            player1.setVelocity(0, 0);
        } else if (this.keyDownPlayer1[1]) {
            player1.setVelocity(0, VELOCITY);
        } else {
            player1.setVelocity(0, -VELOCITY);
        }
        if ((this.keyDownPlayer1[2] && this.keyDownPlayer1[3]) || (!this.keyDownPlayer1[2] && !this.keyDownPlayer1[3])) {
            player1.setVelocity(0, player1.getVelocity().getY());
        } else if (this.keyDownPlayer1[3]) {
            player1.setVelocity(VELOCITY, player1.getVelocity().getY());
        } else {
            player1.setVelocity(-VELOCITY, player1.getVelocity().getY());
        }
        if (this.keyDownPlayer1[4]) {
            if (p1ShotReady) {
                game.getBullets().add(new Bullet(player1.getPosition().getX(), player1.getPosition().getY() - (player1.getHitbox().height / 2), player1.getID()));
                p1ShotReady = false;
                player1.setShotReadyIn(player1.getShotCD());
            }
        }
        if (game.getPlayer().size() >= 2) {
            final Player player2 = game.getPlayer().get(1);
            if ((this.keyDownPlayer2[0] && this.keyDownPlayer2[1]) || (!this.keyDownPlayer2[0] && !this.keyDownPlayer2[1])) {
                player2.setVelocity(0, 0);
            } else if (this.keyDownPlayer2[1]) {
                player2.setVelocity(0, VELOCITY);
            } else {
                player2.setVelocity(0, -VELOCITY);
            }
            if ((this.keyDownPlayer2[2] && this.keyDownPlayer2[3]) || (!this.keyDownPlayer2[2] && !this.keyDownPlayer2[3])) {
                player2.setVelocity(0, player2.getVelocity().getY());
            } else if (this.keyDownPlayer2[3]) {
                player2.setVelocity(VELOCITY, player2.getVelocity().getY());
            } else {
                player2.setVelocity(-VELOCITY, player2.getVelocity().getY());
            }
            if (this.keyDownPlayer2[4]) {
                if (p2ShotReady) {
                    game.getBullets().add(new Bullet(player2.getPosition().getX(), player2.getPosition().getY() + (player2.getHitbox().height / 2), player2.getID()));                    
                    p2ShotReady = false;
                    player2.setShotReadyIn(player2.getShotCD());
                }
            }
            if (!p2ShotReady) {
            	player2.setShotReadyIn(player2.getShotReadyIn() - 1);  
                if (player2.getShotReadyIn() <= 0) {
                    p2ShotReady = true;
                }
            }
        }
        if (!p1ShotReady) {
            player1.setShotReadyIn(player1.getShotReadyIn() - 1);
            if (player1.getShotReadyIn() <= 0) {
                p1ShotReady = true;
            }
        }
    }
}
