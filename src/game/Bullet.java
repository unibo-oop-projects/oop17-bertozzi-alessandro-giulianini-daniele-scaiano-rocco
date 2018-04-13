package game;

import java.awt.Rectangle;
import java.awt.Window;
import java.awt.geom.Rectangle2D;

import utilities.Pair;
import view.ViewImpl;


public class Bullet extends Entity{
	
	private ID owner;
	private static final int WIDTH = ViewImpl.SCREEN_WIDTH / 40;
	private static final int HEIGHT = ViewImpl.SCREEN_HEIGHT /22;
	
	/**
	 * basic constructor for the class bullet.
	 * @param x
	 * @param y
	 * @param owner
	 */
	public Bullet(final Double x, final Double y, final ID owner) {
		super(new Pair<Double, Double>(x,y),0,-5,ID.BULLET);
		if(owner==ID.PLAYER2) {
			setVelocityY(getVelocity().getY() * -1);
		}
		this.owner=owner;
		setHitbox(new Rectangle2D.Double(this.getPosition().getX() - 20, this.getPosition().getY() - 20, WIDTH, HEIGHT));
	}
	/**
	 * alternative constructor.
	 * @param x
	 * @param y
	 * @param velX
	 * @param velY
	 * @param owner
	 */
	public Bullet(final Double x, final Double y, final float velX, final float velY, final ID owner){
		super(new Pair<Double, Double>(x,y), velX, velY, ID.BULLET);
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
	 * updates the bullet object. if it gets out of the window is set to dead.
	 */
	public void update() {
        getPosition().setX(getPosition().getX() + getVelocity().getX());
        getPosition().setY(getPosition().getY() + getVelocity().getY());
        setHitbox(new Rectangle2D.Double(this.getPosition().getX() - 10, this.getPosition().getY() - 10, 20, 20));	
        if(this.getPosition().getY() == ViewImpl.SCREEN_HEIGHT || this.getPosition().getY() < 0) {
        	this.setDead();
        }
	
}
	/**
	 * returns the current position of the bullet.
	 */
	public Pair<Double, Double> getPosition() {
		return super.getPosition();
	}


	/**
	 *sets the bullet to dead when it collides.
	 */
	public void collide(Entity entity) {
		this.setDead();
		
	}
	/**
	 * returns the owner of the bullet.
	 * @return
	 */
	public ID getOwner() {
		return this.owner;
	}
}