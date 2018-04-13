package game;

import java.awt.Rectangle;
import java.awt.Window;
import java.awt.geom.Rectangle2D;

import utilities.Pair;
import view.ViewImpl;


public class Bullet extends Entity{
	
	ID owner;
	static ID id;
	float sizeX,sizeY;
	float x,y;
	GameImpl game;
	
	public Bullet(Double x,Double y,ID owner) {
		super(new Pair<Double, Double>(x,y),0,-5,id=ID.BULLET);
		if(owner==ID.PLAYER2) {
			setVelocityY(getVelocity().getY() * -1);
		}
		this.owner=owner;
		setHitbox(new Rectangle2D.Double(this.getPosition().getX() - 20, this.getPosition().getY() - 20, 20, 20));
	}
	
	public Bullet(Double x,Double y, float velX, float velY, ID owner){
		super(new Pair<Double, Double>(x,y),velX,velY,id=ID.BULLET);
		this.owner=owner;
	}
	
	/**
	 * reads the window's dimensions and set the velocities.
	 * this way the player will always take the same time to travel from top to bottom of
	 * his play area and from side to side.
	 */
	private void calcVel() {
		this.setVelocity(ViewImpl.SCREEN_HEIGHT/8, ViewImpl.SCREEN_HEIGHT/8);
	}
	
	
	/**
	 * updates the bullet object.
	 */
	public void update() {
	    getPosition().setX(getPosition().getX() + getVelocity().getX());
	    getPosition().setY(getPosition().getY() + getVelocity().getY());
	    setHitbox(new Rectangle2D.Double(this.getPosition().getX() - 10, this.getPosition().getY() - 10, 20, 20));	
	    if(this.getPosition().getY()==ViewImpl.SCREEN_HEIGHT||this.getPosition().getY()<0) {
	        this.setDead();
//	        game.getBullets().remove(this);
	    }
	}
	@Override
	public Pair<Double, Double> getPosition() {
		return super.getPosition();
	}


	/**
	 * 
	 */
	public void collide(Entity entity) {
		this.setDead();
		
	}
	
	public ID getOwner() {
		return this.owner;
	}
}