package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import game.Bullet;
import game.Entity;
import game.Game;
import game.GameImpl;
import game.ID;
import game.Player;

public class KeyInput extends KeyAdapter{
	
	private boolean [] keyDownPlayer1 = new boolean[5];
	private boolean [] keyDownPlayer2 = new boolean[5];
	private boolean p1ShotReady = true;
        private boolean p2ShotReady = true;
        private int p1ShotCD = 0;
        private int p2ShotCD = 0;
	private boolean isPaused = false;
	Game game;
	Controller controller;
	
	public KeyInput(Game game, Controller controller) {
		this.game=game;
		this.controller=controller;
		for(int i=0;i<4;i++) {
			keyDownPlayer1[i]=false;
			keyDownPlayer2[i]=false;
		}
	}
	/**
	 * checks if player 1 presses any key.
	 */
	public void keyPressed(KeyEvent e) {
	    int key=e.getKeyCode();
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
	            if(!isPaused) {
	                controller.pauseGameLoop();
	                this.isPaused = true;
	            }
	            else {
	                controller.resumeGameLoop();
	                this.isPaused = false;
	            }
	            break;
	        case KeyEvent.VK_ESCAPE : System.exit(0);
	        }
	}
//	        //key events for player 1.
//	        if(key == KeyEvent.VK_UP) {
//	            keyDownPlayer1[0]=true;
//	        }
//	        if(key == KeyEvent.VK_DOWN) {
//	            tempObject.setVelocityY(8.0);
//	            keyDownPlayer1[1]=true;
//	        }
//	        if(key == KeyEvent.VK_LEFT) {
//	            tempObject.setVelocityX(-8.0);
//	            keyDownPlayer1[2]=true;
//	        }
//	        if(key == KeyEvent.VK_RIGHT) {
//	            tempObject.setVelocityX(8.0);
//	            keyDownPlayer1[3]=true;
//	        }
//	        if(key== KeyEvent.VK_MINUS) {
//	            game.getBullets().add(new Bullet(tempObject.getPosition().getX(),tempObject.getPosition().getY() - (tempObject.getHitbox().getHeight() / 2),tempObject.getID()));
//	        }
//
//	    }
//	    /**
//			 * checks if player 2 presses any key.
//			 */
//			if(tempObject.getID()==ID.PLAYER2) {
//				//key events for player 1.
//				if(key == KeyEvent.VK_W) {
//					tempObject.setVelocityY(-8.0);
//					keyDownPlayer2[0]=true;
//				}
//				if(key == KeyEvent.VK_S) {
//					tempObject.setVelocityY(8.0);
//					keyDownPlayer2[1]=true;
//				}
//				if(key == KeyEvent.VK_A) {
//					tempObject.setVelocityX(-8.0);
//					keyDownPlayer2[2]=true;
//				}
//				if(key == KeyEvent.VK_D) {
//					tempObject.setVelocityX(8.0);
//					keyDownPlayer2[3]=true;
//				}
//				if(key== KeyEvent.VK_SPACE) {
//					game.getBullets().add(new Bullet(tempObject.getPosition().getX(),tempObject.getPosition().getY() + (tempObject.getHitbox().getHeight() / 2),tempObject.getID()));
//				}
//			
//			}
//			if(key==KeyEvent.VK_P) {
//				if(!isPaused) {
//					controller.pauseGameLoop();
//					this.isPaused = true;
//				}
//				else {
//				    controller.resumeGameLoop();
//				    this.isPaused = false;
//				}
//			}
//			
//		}
//		
//		if(key == KeyEvent.VK_ESCAPE) {
//			System.exit(1);
//		}
//	}
	/**
	 * checks if any key is released.
	 */
	public void keyReleased(KeyEvent e) {
	    int key=e.getKeyCode();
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
            }
//		int key=e.getKeyCode();
//		for(int i=0;i<game.getPlayer().size();i++) {
//			Entity tempObject=game.getPlayer().get(i);
//			if(tempObject.getID()==ID.PLAYER) {
//				//key events for player 1.
//				if(key == KeyEvent.VK_UP) {
//					keyDownPlayer1[0]=false;
//				}
//				if(key == KeyEvent.VK_DOWN) {
//					keyDownPlayer1[1]=false;
//				}
//				if(key == KeyEvent.VK_LEFT) {
//					keyDownPlayer1[2]=false;
//				}
//				if(key == KeyEvent.VK_RIGHT) {
//					keyDownPlayer1[3]=false;
//				}
//				if(!keyDownPlayer1[0]&&!keyDownPlayer1[1]) {
//					tempObject.setVelocityY(0.0);
//				}
//				if(!keyDownPlayer1[2]&&!keyDownPlayer1[3]) {
//					tempObject.setVelocityX(0.0);
//				}
//			
//			}
//			
//			if(tempObject.getID()==ID.PLAYER2) {
//				//key events for player 1.
//				if(key == KeyEvent.VK_W) {
//					keyDownPlayer2[0]=false;
//				}
//				if(key == KeyEvent.VK_S) {
//					keyDownPlayer2[1]=false;
//				}
//				if(key == KeyEvent.VK_A) {
//					keyDownPlayer2[2]=false;
//				}
//				if(key == KeyEvent.VK_D) {
//					keyDownPlayer2[3]=false;
//				}
//				if(!keyDownPlayer2[0]&&!keyDownPlayer2[1]) {
//					tempObject.setVelocityY(0.0);
//				}
//				if(!keyDownPlayer2[2]&&!keyDownPlayer2[3]) {
//					tempObject.setVelocityX(0.0);
//				}
//				
//			}
//			
//		}
	}
    public void update() {
        final Player player1 = game.getPlayer().get(0);
        if ((this.keyDownPlayer1[0] && this.keyDownPlayer1[1]) || (!this.keyDownPlayer1[0] && !this.keyDownPlayer1[1])) {
            player1.setVelocityY(0.0);
        } else if (this.keyDownPlayer1[1]) {
            player1.setVelocityY(8.0);
        } else {
            player1.setVelocityY(-8.0);
        }
        if ((this.keyDownPlayer1[2] && this.keyDownPlayer1[3]) || (!this.keyDownPlayer1[2] && !this.keyDownPlayer1[3])) {
            player1.setVelocityX(0.0);
        } else if (this.keyDownPlayer1[3]) {
            player1.setVelocityX(8.0);
        } else {
            player1.setVelocityX(-8.0);
        }
        if (this.keyDownPlayer1[4]) {
            if(p1ShotReady) {
                game.getBullets().add(new Bullet(player1.getPosition().getX(),player1.getPosition().getY() - (player1.getHitbox().getHeight() / 2),player1.getID()));
                p1ShotReady=false;
                p1ShotCD = 1;
            }
        }
        if (game.getPlayer().size() >= 2) {
            final Player player2 = game.getPlayer().get(1);
            if ((this.keyDownPlayer2[0] && this.keyDownPlayer2[1]) || (!this.keyDownPlayer2[0] && !this.keyDownPlayer2[1])) {
                player2.setVelocityY(0.0);
            } else if (this.keyDownPlayer2[1]) {
                player2.setVelocityY(8.0);
            } else {
                player2.setVelocityY(-8.0);
            }
            if ((this.keyDownPlayer2[2] && this.keyDownPlayer2[3]) || (!this.keyDownPlayer2[2] && !this.keyDownPlayer2[3])) {
                player2.setVelocityX(0.0);
            } else if (this.keyDownPlayer2[3]) {
                player2.setVelocityX(8.0);
            } else {
                player2.setVelocityX(-8.0);
            }
            if (this.keyDownPlayer2[4]) {
                if(p2ShotReady) {
                    game.getBullets().add(new Bullet(player2.getPosition().getX(),player2.getPosition().getY() + (player2.getHitbox().getHeight() / 2),player2.getID()));                    
                    p2ShotReady=false;
                    p2ShotCD = 20;
                }
            }
        }
        if(!p1ShotReady) {
            p1ShotCD--;
            if(p1ShotCD<=0) {
                p1ShotReady=true;
            }
        }
        if(!p2ShotReady) {
            p2ShotCD--;     
            if(p2ShotCD<=0) {
                p2ShotReady=true;
            }
        }
//        Player player2 = game.getPlayer().size() > 1 ? game.getPlayer().get(1) : null;
    }
}