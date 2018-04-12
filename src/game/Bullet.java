package game;

import java.awt.Rectangle;
import java.awt.Window;
import utilities.Pair;


public class Bullet extends Entity{
	
	ID owner;
	static ID id;
	float velX,velY;
	float sizeX,sizeY;
	float x,y;
	Window window;
	GameImpl game;
	
	public Bullet(Double x,Double y,ID owner) {
		super(new Pair<Double, Double>(x,y),0,10,id=ID.BULLET);
		if(owner==ID.PLAYER2) {
			this.velY*=-1;
		}
		this.owner=owner;
	}
	
	public Bullet(Double x,Double y, float velX, float velY, ID owner){
		super(new Pair<Double, Double>(x,y),velX,velY,id=ID.BULLET);
		this.owner=owner;
	}
	
	/**
	 * gets the dimensions from the game windows and scales the player.
	 * this way the player dimension will always be updatable if the
	 * window is scaled.
	 */
	private void calcSize() {
		sizeX=window.getWidth()/16;
		sizeY=sizeX;
	}
	
	/**
	 * reads the window's dimensions and set the velocities.
	 * this way the player will always take the same time to travel from top to bottom of
	 * his play area and from side to side.
	 */
	private void calcVel() {
		velX=window.getWidth()/20;
		velY=velX;
	}
	
	@Override
	public void update() {
		x+=velX;
		y+=velY;	
		if(this.y>=window.getHeight()||this.y<0||this.x>=window.getWidth()||this.x<0) {
			game.getBullets().remove(this);
		}
		
	}

	/*@Override
	public Hitbox getHitbox() {
		return this.hitbox;
	}*/

	@Override
	public Pair<Double, Double> getPosition() {
		return super.getPosition();
	}


	@Override
	public void collide(Entity entity) {
		// TODO Auto-generated method stub
		
	}
	
	public ID getOwner() {
		return this.owner;
	}

	public Rectangle getBounds() {
		return new Rectangle((int)x, (int)y, (int)sizeX, (int)sizeY);
	}

}