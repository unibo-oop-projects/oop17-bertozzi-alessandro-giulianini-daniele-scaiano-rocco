package game;

import java.awt.Rectangle;


import utilities.Clamp;
import utilities.Pair;
import view.GameWindow;
import view.ViewImpl;

public class Player extends Entity{
	
	
	private float x,y;
	private float sizeX,sizeY;
	private float velX,velY;
	private boolean isDead=false;
	ID id;
	
	GameImpl game;	
	
	public Player(ID id,GameImpl game) {
		super(new Pair <Double, Double> (ViewImpl.SCREEN_WIDTH/2.0,ViewImpl.SCREEN_HEIGHT/4.0),10,10,id);	
		this.game=game;
	}
	
	
	/**
	 * updates the position of the player and checks if it's regular.
	 */
	public void update() {
		x+=velX;
		y+=velY;
		x=(float) Clamp.clamp(x, (float)0, (float)ViewImpl.WIDTH-sizeX);
		if(this.getID()==ID.PLAYER) {
			y=(float) Clamp.clamp(y,(float)ViewImpl.HEIGHT/2,(float)ViewImpl.HEIGHT );
		}
		if(this.getID()==ID.PLAYER2) {
			y=(float) Clamp.clamp(y, (float)0, (float)ViewImpl.HEIGHT/2);
		}
		
	}
	
	
	/*
	public Hitbox getHitbox() {
		//return this.hitbox;
	}*/

	
	
	
	public Pair<Double,Double> getPosition() {
		return super.getPosition();
	}



	
	public Rectangle getBounds() {
		return new Rectangle((int)x, (int)y, (int)sizeX, (int)sizeY);
	}
	
	
	
	public void collide(Entity entity) {
		
		for(int i=0;i<game.getBullets().size();i++) {
			Bullet tempObj=game.getBullets().get(i);
			if(tempObj.getOwner()!=this.getID()) {
				if(getBounds().intersects(tempObj.getBounds())) {
					//do stuff to sign damage.
				}
			}
		}	
	}
}