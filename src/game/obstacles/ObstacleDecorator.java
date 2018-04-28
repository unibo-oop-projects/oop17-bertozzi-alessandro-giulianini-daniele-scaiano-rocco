package game.obstacles;

import java.awt.Rectangle;

import game.GameImpl;
import game.GameObject;
import game.ID;
import game.Player;
import utilities.Pair;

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
    public abstract void collide(GameObject entity);

    /**{@link game.Entity#getPosition()}. */
    @Override
    public Pair<Integer, Integer> getPosition() {
        return this.decorated.getPosition();    //strategy
    }
    /**{@link game.Entity#setVelocity(int velocityX, int velocityY)}. */
    @Override
    public void setVelocity(final int velocityX, final int velocityY) {
        this.decorated.setVelocity(velocityX, velocityY);       //strategy
    }
    /**{@link game.Entity#getVelocity()}. */
    @Override
    public Pair<Integer, Integer> getVelocity() {
        return this.decorated.getVelocity();    //strategy
    }
    /**{@link game.Entity#setHitbox(Rectangle hb)}. */
    @Override
    public void setHitbox(final Rectangle hb) {
        this.decorated.setHitbox(hb);        //strategy
    }
    /**{@link game.Entity#getHitbox()}. */
    @Override
    public Rectangle getHitbox() {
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
    /**{@link Obstacle#updateEntity()}. */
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
        private static final int MAX_VELOCITY = 10;
        /**
         * creates a {@link BouncingObstacle} instance.
         * @param obstacle an obstacle
         */
        public BouncingObstacle(final Obstacle obstacle) {
            super(obstacle, ID.BNC_OBSTACLE);
        }
        @Override
        public void collide(final GameObject entity) {
            this.bounceOnThePlayer(entity);
            this.getDecorated().collide(entity);
        }
        @Override
        public void updateEntity() {
            this.getDecorated().updateEntity();
            this.bounceOnBoundaries();
        }
        private void bounceOnThePlayer(final GameObject entity) {
            if (entity instanceof Player) {
                this.setVelocity((-this.getVelocity().getX() + 2 * entity.getVelocity().getX()) % MAX_VELOCITY,
                        (-this.getVelocity().getY() + 2 * entity.getVelocity().getY()) % MAX_VELOCITY); //supposto massa ostacolo irrilevante rispetto a massa player (total-elastic rebound)
            }
        }
        private void bounceOnBoundaries() {
            if (this.getPosition().getX() + Math.floor(this.getHitbox().getWidth() / 2) > GameImpl.GAMEAREA_WIDTH
                    || this.getPosition().getX() - Math.ceil(this.getHitbox().getWidth() / 2) < 0) {
                this.setVelocity(-this.getVelocity().getX(), this.getVelocity().getY());        //flipX
            }
            if (this.getPosition().getY() + Math.floor(this.getHitbox().getHeight() / 2) > GameImpl.GAMEAREA_HEIGHT
                    || this.getPosition().getY() - Math.ceil(this.getHitbox().getHeight() / 2) < 0) {
                this.setVelocity(this.getVelocity().getX(), -this.getVelocity().getY());       //flipY
            }
        }
    }

    /**
     * Obstacle that gets bigger and bigger (inflating obstacle) as long as time passes.
     */
    public static final class EnlargingObstacle extends ObstacleDecorator {
        private static final int TIME_RATE = 10;
        private int timer;
        /**
         * creates a {@link ObstacleDecorator.EnlargingObstacle} instance.
         * @param obstacle a obstacle
         */
        public EnlargingObstacle(final Obstacle obstacle) {
            super(obstacle, obstacle instanceof SimpleObstacle ? ID.ENL_OBSTACLE : ID.ENL_BNC_OBSTACLE);
            timer = 0;
        }
        @Override
        public void updateEntity() {
            this.getDecorated().updateEntity();
            timer++;
            if (timer % TIME_RATE == 0) {
                this.setHitbox(new ObstacleHitBox(this.getPosition(), (int) this.getHitbox().getHeight() + 1)); 
            }
        }
        @Override
        public void collide(final GameObject entity) {
            this.getDecorated().collide(entity);
        }
    }

    /**
     * Class that model obstacles with a limited range of time before being removed from the game area (dying).
     */
    public static final class TimeLimitedObstacle extends ObstacleDecorator {
        private static final int TIME_LIFE = 500;
        private int timer;
        /**
         * creates a {@link TimeLimitedObstacle} instance.
         * @param obstacle obstacle
         */
        public TimeLimitedObstacle(final Obstacle obstacle) {
            super(obstacle, 
                    obstacle instanceof SimpleObstacle ? ID.TML_OBSTACLE
                            :  obstacle instanceof BouncingObstacle ? ID.TML_BNC_OBSTACLE
                                    : ((ObstacleDecorator) obstacle).getDecorated() instanceof BouncingObstacle ? ID.TML_ENL_BNC_OBSTACLE : ID.TML_ENL_OBSTACLE);
            this.timer = TIME_LIFE;
        }
        @Override
        public void collide(final GameObject entity) {      //it dies immediately after colliding with the player
            this.getDecorated().collide(entity);
            if (entity instanceof Player) { //to try, eventually to remove 
                this.setDead();
            }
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

    /**
     * Class that model obstacles with a limited range of time before being removed from the game area (dying).
     */
    public static final class ArmouredObstacle extends ObstacleDecorator {
        private static final int ARMOUR_INITIAL_LIFE = 2;
        private int armourLife;
        /**
         * creates a {@link TimeLimitedObstacle} instance.
         * @param obstacle obstacle
         */
        public ArmouredObstacle(final Obstacle obstacle) {
            super(obstacle, 
                    obstacle instanceof SimpleObstacle ? ID.TML_OBSTACLE
                            :  obstacle instanceof BouncingObstacle ? ID.TML_BNC_OBSTACLE
                                    : ((ObstacleDecorator) obstacle).getDecorated() instanceof BouncingObstacle ? ID.TML_ENL_BNC_OBSTACLE : ID.TML_ENL_OBSTACLE);
            this.armourLife = ARMOUR_INITIAL_LIFE;
        }
        @Override
        public void collide(final GameObject entity) {
            this.armourLife--;
            if (this.armourLife <= 0) {
                this.getDecorated().collide(entity);
            }
        }
    }

//
//    public static final class CircularMovingVel extends ObstacleDecorator { //per fargli cambiare v bisogna assegnarlo solo ad un simple che non cambia la vlocità
//        private double x=0;
//        Pair<Double, Double> decoratedInitialVelocity;
//        /**
//         * creates a {@link CircularMoving} instance.
//         * @param obstacle a obstacle
//         */
//        public CircularMovingVel(final Obstacle obstacle) {
//            super(obstacle, obstacle instanceof SimpleObstacle ? ID.ACC_BNC_OBSTACLE : ID.ACC_BNC_OBSTACLE/*ID.SMP_OBSTACLE : ID.TML_OBSTACLE*/);
//            this.decoratedInitialVelocity = new Pair<Double, Double>(obstacle.getVelocity().getX(),obstacle.getVelocity().getY());
//        }
//        @Override
//        public void collide(Entity entity) {
//            this.getDecorated().collide(entity);
//        }
//        @Override
//        public void updateEntity() {
//            System.out.println("velocity:" + this.getVelocity());
//            x+=0.1;
//            this.setVelocity(/*Math.round*/Math.round(5*Math.cos(x) ) + this.decoratedInitialVelocity.getX(), /*Math.round*/Math.round(5*Math.sin(x)) + this.decoratedInitialVelocity.getY());
//            this.getDecorated().updateEntity();
//        }
//    }

//    to eventually add..
//    /**
//     * Obstacle class that causes multiple damages during a collision with the player.
//     */
//    public static final class MultipleDamageObstacle extends ObstacleDecorator {
//        /**
//         * creates a {@link MultipleDamageObstacle} instance.
//         * @param obstacle obstacle
//         */
//        public MultipleDamageObstacle(final Obstacle obstacle) {
//            super(obstacle, 
//                    obstacle instanceof SimpleObstacle ? ID.MUL_OBSTACLE
//                    :  obstacle instanceof BouncingObstacle ? ID.MUL_MOV_OBSTACLE
//                    : ((ObstacleDecorator) obstacle).getDecorated() instanceof BouncingObstacle ? ID.MUL_VUL_MOV_OBSTACLE : ID.MUL_VUL_OBSTACLE);
//        }
//        @Override
//        public void collide(final Entity entity) {
//        }
//        @Override
//        public void updateEntity() {
//            this.getDecorated().updateEntity();
//        }
//        /*When the player collides with a MultipleDamageObstacle, it gets multi-damaged by only recognizing its ID. There's no
//         * need to change this class behavior because checkCollision by the player-side is performed by the player itself.*/
//    }
}
