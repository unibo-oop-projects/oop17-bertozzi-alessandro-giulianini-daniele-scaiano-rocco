package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import game.Bullet;
import game.Entity;
import game.GameImpl;
import game.ID;

public class KeyInput extends KeyAdapter{
	
	private boolean [] keyDownPlayer1=new boolean[5];
	private boolean [] keyDownPlayer2=new boolean[5];
	private boolean isPaused=false;
	GameImpl game;
	ControllerImpl controller;
	
	public KeyInput(GameImpl game, ControllerImpl controller) {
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
		for(int i=0;i<game.getPlayer().size();i++) {
			Entity tempObject=game.getPlayer().get(i);
			if(tempObject.getID()==ID.PLAYER) {
				//key events for player 1.
				if(key == KeyEvent.VK_UP) {
					tempObject.setVelocityY(-8.0);
					keyDownPlayer1[0]=true;
				}
				if(key == KeyEvent.VK_DOWN) {
					tempObject.setVelocityY(8.0);
					keyDownPlayer1[1]=true;
				}
				if(key == KeyEvent.VK_LEFT) {
					tempObject.setVelocityX(-8.0);
					keyDownPlayer1[2]=true;
				}
				if(key == KeyEvent.VK_RIGHT) {
					tempObject.setVelocityX(8.0);
					keyDownPlayer1[3]=true;
				}
				if(key== KeyEvent.VK_MINUS) {
					game.getBullets().add(new Bullet(tempObject.getPosition().getX(),tempObject.getPosition().getY(),tempObject.getID()));
				}
			
			}
			/**
			 * checks if player 2 presses any key.
			 */
			if(tempObject.getID()==ID.PLAYER2) {
				//key events for player 1.
				if(key == KeyEvent.VK_W) {
					tempObject.setVelocityY(-8.0);
					keyDownPlayer1[0]=true;
				}
				if(key == KeyEvent.VK_S) {
					tempObject.setVelocityY(8.0);
					keyDownPlayer1[1]=true;
				}
				if(key == KeyEvent.VK_A) {
					tempObject.setVelocityX(-8.0);
					keyDownPlayer1[2]=true;
				}
				if(key == KeyEvent.VK_D) {
					tempObject.setVelocityX(8.0);
					keyDownPlayer1[3]=true;
				}
				if(key== KeyEvent.VK_SPACE) {
					game.getBullets().add(new Bullet(tempObject.getPosition().getX(),tempObject.getPosition().getY(),tempObject.getID()));
				}
			
			}
			if(key==KeyEvent.VK_P) {
				if(!isPaused) {
					controller.pauseGameLoop();
				}
				else controller.resumeGameLoop();
			}
			
		}
		
		if(key == KeyEvent.VK_ESCAPE) {
			System.exit(1);
		}
	}
	/**
	 * checks if any key is released.
	 */
	public void keyReleased(KeyEvent e) {
		int key=e.getKeyCode();
		for(int i=0;i<game.getPlayer().size();i++) {
			Entity tempObject=game.getPlayer().get(i);
			if(tempObject.getID()==ID.PLAYER) {
				//key events for player 1.
				if(key == KeyEvent.VK_UP) {
					keyDownPlayer1[0]=false;
				}
				if(key == KeyEvent.VK_DOWN) {
					keyDownPlayer1[1]=false;
				}
				if(key == KeyEvent.VK_LEFT) {
					keyDownPlayer1[2]=false;
				}
				if(key == KeyEvent.VK_RIGHT) {
					keyDownPlayer1[3]=false;
				}
				if(!keyDownPlayer1[0]&&!keyDownPlayer1[1]) {
					tempObject.setVelocityY(0.0);
				}
				if(!keyDownPlayer1[2]&&!keyDownPlayer1[3]) {
					tempObject.setVelocityX(0.0);
				}
			
			}
			
			if(tempObject.getID()==ID.PLAYER2) {
				//key events for player 1.
				if(key == KeyEvent.VK_W) {
					keyDownPlayer2[1]=false;
				}
				if(key == KeyEvent.VK_S) {
					keyDownPlayer2[2]=false;
				}
				if(key == KeyEvent.VK_A) {
					keyDownPlayer2[3]=false;
				}
				if(key == KeyEvent.VK_D) {
					keyDownPlayer2[4]=false;
				}
				if(!keyDownPlayer2[0]&&!keyDownPlayer2[1]) {
					tempObject.setVelocityY(0.0);
				}
				if(!keyDownPlayer2[2]&&!keyDownPlayer2[3]) {
					tempObject.setVelocityX(0.0);
				}
				
			}
			
		}
	}
}