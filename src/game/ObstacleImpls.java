package game;

import java.util.Random;

import view.ViewImpl;

/**
 * Abstract root class common to all obstacle-decorators implementations.
 */
public abstract class ObstacleImpls extends Obstacle {
    private final Obstacle decorated;
    /** @param obstacle a obstacle. 
     * @param id id*/
    public ObstacleImpls(final Obstacle obstacle, final ID id) {
        super(id);
        this.decorated = obstacle;
    }
    @Override
    public abstract void collide(Entity entity);
    /** update.*/
    @Override
    public void updateEntity() {
        this.decorated.updateEntity();      //strategy
    }
    /** @return encapsulated obstacle.*/
    protected Obstacle getDecorated() {
        return this.decorated;
    }
    /** @return position of the obstacle. */
    @Override
    public Position getPosition() {
        return this.decorated.getPosition();    //strategy
    }


    /**
     * Obstacle able to move around the game area.
     */
    public static final class MovingObstacle extends ObstacleImpls {
        private final Random rd = new Random(100);
        private static final int MAX_VELOCITY_BOUND = 10;        //così: da -5 a 5
        private static final int MIN_VELOCITY_BOUND = 5;
        /**
         * creates a {@link MovingObstacle} instance.
         * @param obstacle a obstacle
         */
        public MovingObstacle(final Obstacle obstacle) {
            super(obstacle, ID.MOV_OBSTACLE);
            this.getDecorated().setVelocityX(rd.nextInt(MAX_VELOCITY_BOUND) - MIN_VELOCITY_BOUND);
            this.getDecorated().setVelocityY(rd.nextInt(MAX_VELOCITY_BOUND) - MIN_VELOCITY_BOUND);
        }
        @Override
        public void collide(final Entity entity) {
            //if (entity instanceof Player) {   //to add
                this.setVelocityX(-this.getVelocityX() + 2 * entity.getVelocityX());
                this.setVelocityY(-this.getVelocityY() + 2 * entity.getVelocityY()); //supposto massa ostacolo irrilevante rispetto a massa player (total-elastic rebound)
           // }
        }
        @Override
        public void updateEntity() {
            if (this.getPosition().getXCoordinate() + this.getHitbox().getWidth() / 2 > ViewImpl.SCREEN_WIDTH) {
                this.setVelocityX(-this.getVelocityX());
            }
            if (this.getPosition().getXCoordinate() + this.getHitbox().getWidth() / 2 > ViewImpl.SCREEN_WIDTH) {
                this.setVelocityX(-this.getVelocityY());
            }
        }
    }

    /**
     * Obstacle that gets damaged after every collision with the player.
     */
    public static final class VulnerableObstacle extends ObstacleImpls {
        private static final int OBSTACLE_LIFE = 10;
        private int life = OBSTACLE_LIFE;
        /**
         * creates a {@link VulnerableObstacle} instance.
         * @param obstacle a obstacle
         */
        public VulnerableObstacle(final Obstacle obstacle) {
            super(obstacle, obstacle instanceof SimpleObstacle ? ID.VUL_OBSTACLE : ID.VUL_MOV_OBSTACLE);
        }
        @Override
        public void collide(final Entity entity) {
            this.getDecorated().collide(entity);
            --this.life;
            if (this.life <= 0) {
                this.setDead();
            }
        }
    }

    /**
     * Obstacle class that causes multiple damages during a collision with the player.
     */
    public static final class MultipleDamageObstacle extends ObstacleImpls {
        /**
         * creates a {@link MultipleDamageObstacle} instance.
         * @param obstacle obstacle
         */
        public MultipleDamageObstacle(final Obstacle obstacle) {
            super(obstacle, 
                    obstacle instanceof SimpleObstacle ? ID.MUL_OBSTACLE
                    :  obstacle instanceof MovingObstacle ? ID.MUL_MOV_OBSTACLE
                    : ((ObstacleImpls) obstacle).getDecorated() instanceof MovingObstacle ? ID.MUL_VUL_MOV_OBSTACLE : ID.MUL_VUL_OBSTACLE); //MUL_MOV_VUL_OBSTACLE, //MUL_VUL_OBSTACLE);
        }
        @Override
        public void collide(final Entity entity) {
        }
        /*When the player collides with a MultipleDamageObstacle, it gets multi-damaged by only recognizing its ID. There's no
         * need to change this class behavior because checkCollision by the player-side is performed by the player itself.*/
    }
}
