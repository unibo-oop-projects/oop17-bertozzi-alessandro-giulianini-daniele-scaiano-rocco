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
	private int hps=100;
	private boolean isDead=false;
	ID id;
	
	GameImpl game;	
	
	public Player(ID id,GameImpl game) {
		super(new Pair <Double, Double> (ViewImpl.SCREEN_WIDTH/2.0,ViewImpl.SCREEN_HEIGHT/4.0),10,10,id);	
		this.game=game;
	}
	
	
	/**
	 * updates the position of the player and checks if it's regular + checks if the player is still alive.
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
		super.setHitbox(getHitbox());
		if(this.hps<=0) {
			this.setDead();
		}
		
	}
	
	
	/*
	public Hitbox getHitbox() {
		//return this.hitbox;
	}*/

	
	
	
	public Pair<Double,Double> getPosition() {
		return super.getPosition();
	}

	
	/**
	 * takes damage if the player collides with an entity.
	 */
	public void collide(Entity entity) {
			this.hps-=game.getLevel()*5;
	}
	
	/**
	 * takes less damage if player collides with a bullet.
	 * @param bullet
	 */
	public void collide (Bullet bullet) {
		if(bullet.getOwner()!=this.getID()) {
			this.hps-=game.getLevel()*2;
		}
	
		
	}
}