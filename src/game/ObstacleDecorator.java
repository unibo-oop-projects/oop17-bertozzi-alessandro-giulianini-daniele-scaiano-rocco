package game;

import java.awt.geom.RectangularShape;

import utilities.Pair;
import view.ViewImpl;

/**
 * Abstract root class common to all {@link Obstacle}-decorators instances.
 */
public abstract class ObstacleDecorator extends Obstacle {
    private final Obstacle decorated;
    /** Constructor used by all {@link ObstacleDecorator} subclasses. Subclasses allow to create a hierarchy of {@link Obstacle}s
     * with different behaviors by simply composing subclasses instances each responsible of one specific feature.
     * @param obstacle a obstacle. 
     * @param id id*/
    public ObstacleDecorator(final Obstacle obstacle, final ID id) {
        super(id);
        this.decorated = obstacle;
    }
    @Override
    public abstract void collide(Entity entity);

    /**{@link game.Entity#getPosition()}. */
    @Override
    public Pair<Double, Double> getPosition() {
        return this.decorated.getPosition();    //strategy
    }
    /**{@link game.Entity#setVelocity()}. */
    @Override
    public void setVelocity(final double velocityX, final double velocityY) {
        this.decorated.setVelocity(velocityX, velocityY);       //strategy
    }
    /**{@link game.Entity#getVelocity()}. */
    @Override
    public Pair<Double, Double> getVelocity() {
        return this.decorated.getVelocity();    //strategy
    }
    /**{@link game.Entity#setHitbox()}. */
    @Override
    public void setHitbox(final RectangularShape hb) {
        this.decorated.setHitbox(hb);        //strategy
    }
    /**{@link game.Entity#getHitbox()}. */
    @Override
    public RectangularShape getHitbox() {
        return this.decorated.getHitbox();      //strategy
    }
    /**{@link game.Entity#isDead()}. */
    @Override
    public boolean isDead() {
        return this.decorated.isDead();         //strategy
    }
    @Override
    /**{@link game.Entity#setDead()}. */
    public void setDead() {
        this.decorated.setDead();       //strategy
    }
    /**{@link game.Entity#updateEntity()}. */
    @Override
    public void updateEntity() {
        this.decorated.updateEntity();      //strategy
    }
    /** @return encapsulated obstacle.*/
    protected Obstacle getDecorated() {
        return this.decorated;
    }


    /**
     * Obstacle able to bounce against the player and the edges of the game area.
     */
    public static final class BouncingObstacle extends ObstacleDecorator {
        /**
         * creates a {@link BouncingObstacle} instance.
         * @param obstacle a obstacle
         */
        public BouncingObstacle(final Obstacle obstacle) {
            super(obstacle, ID.MOV_OBSTACLE);
        }
        @Override
        public void collide(final Entity entity) {
//            if (false/*entity instanceof Player*/) {   //to add when player is done
//              this.setVelocity(-this.getVelocity().getX() + 2 * entity.getVelocity().getX(),
//                               -this.getVelocity().getY() + 2 * entity.getVelocity().getY()); //supposto massa ostacolo irrilevante rispetto a massa player (total-elastic rebound)
//          }
        }
        @Override
        public void updateEntity() {
            this.getDecorated().updateEntity();
            if (this.getPosition().getX() + this.getHitbox().getWidth() / 2 > ViewImpl.SCREEN_WIDTH
                  || this.getPosition().getX() + this.getHitbox().getWidth() / 2 <= 0) {
              this.setVelocity(-this.getVelocity().getX(), this.getVelocity().getY());        //flipX
          }
          if (this.getPosition().getY() + this.getHitbox().getHeight() / 2 > ViewImpl.SCREEN_HEIGHT
                  || this.getPosition().getY() + this.getHitbox().getHeight() / 2 <= 0) {
              this.setVelocity(this.getVelocity().getX(), -this.getVelocity().getY());       //flipY
            }
        }
    }

    /**
     * Obstacle that changes its velocity applying an acceleration that constantly changes.
     */
    public static final class AcceleratingObstacle extends ObstacleDecorator {       //deve essere il terminale perché non può settare da sotto la hitBox del decoratore
        private static final int ACCELLERATION_CORRECTION_FACTOR = 5000;
        private double x;
        /**
         * creates a {@link AcceleratingObstacle} instance.
         * @param obstacle a obstacle
         */
        public AcceleratingObstacle(final Obstacle obstacle) {
            super(obstacle, obstacle instanceof SimpleObstacle ? ID.VUL_OBSTACLE : ID.VUL_MOV_OBSTACLE);
            x = 0;
        }
        @Override
        public void update() {
            x++;
            this.setVelocity(this.getVelocity().getX() + Math.tan(x) / ACCELLERATION_CORRECTION_FACTOR / 2, this.getVelocity().getY() + Math.tan(x) / ACCELLERATION_CORRECTION_FACTOR);
            this.getPosition().setX(this.getPosition().getX() + this.getVelocity().getX()/**dt*/);
            this.getPosition().setY(this.getPosition().getY() + this.getVelocity().getY()/**dt*/);
            this.updateEntity();
        }
        @Override
        public void collide(final Entity entity) {
            this.getDecorated().collide(entity);
        }
    }

    /**
     * Class that model obstacles with a limited range of time before being removed from the game area (dying).
     */
    public static final class TimeLimitedObstacle extends ObstacleDecorator {
        private static final int TIME_LIFE = 20;
        private int timer;
        /**
         * creates a {@link TimeLimitedObstacle} instance.
         * @param obstacle obstacle
         */
        public TimeLimitedObstacle(final Obstacle obstacle) { //oppure time immune
            super(obstacle, 
                    obstacle instanceof SimpleObstacle ? ID.MUL_OBSTACLE
                            :  obstacle instanceof BouncingObstacle ? ID.MUL_MOV_OBSTACLE
                                    : ((ObstacleDecorator) obstacle).getDecorated() instanceof BouncingObstacle ? ID.MUL_VUL_MOV_OBSTACLE : ID.MUL_VUL_OBSTACLE); //MUL_MOV_VUL_OBSTACLE, //MUL_VUL_OBSTACLE);
            this.timer = TIME_LIFE;
        }
        @Override
        public void collide(final Entity entity) {      //it dies immediately after colliding with the player
//            if (false/*entity instanceof Player*/) {  //to add when player is done
//                this.setDead();
//            }
        }
        @Override
        public void updateEntity() {
            this.getDecorated().updateEntity();
            timer--;
            if (timer <= 0) {
                this.setDead();
            }
        }
    }

//    to eventually add..
//    /**
//     * Obstacle class that causes multiple damages during a collision with the player.
//     */
//    public static final class MultipleDamageObstacle extends ObstacleDecorator {
//        private static final double V = 0.012;
//        /**
//         * creates a {@link MultipleDamageObstacle} instance.
//         * @param obstacle obstacle
//         */
//        public MultipleDamageObstacle(final Obstacle obstacle) {
//            super(obstacle, 
//                    obstacle instanceof SimpleObstacle ? ID.MUL_OBSTACLE
//                    :  obstacle instanceof BouncingObstacle ? ID.MUL_MOV_OBSTACLE
//                    : ((ObstacleDecorator) obstacle).getDecorated() instanceof BouncingObstacle ? ID.MUL_VUL_MOV_OBSTACLE : ID.MUL_VUL_OBSTACLE);
//            this.setVelocity(V, V); //se voglio attribuire una velocità tipica della classe, altrimenti non c'è bisogno
//        }
//        @Override
//        public void collide(final Entity entity) {      //fa tutto il player
//        }
//        @Override
//        public void updateEntity() {
//            this.getDecorated().updateEntity();
//        }
//        /*When the player collides with a MultipleDamageObstacle, it gets multi-damaged by only recognizing its ID. There's no
//         * need to change this class behavior because checkCollision by the player-side is performed by the player itself.*/
//    }
}
