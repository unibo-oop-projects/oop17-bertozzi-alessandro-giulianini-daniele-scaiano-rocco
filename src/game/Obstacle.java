package game;

/**
 * Class that models obstacles in the game.
 */
public abstract class Obstacle extends Entity {
    /**
     * Constructor used for the SimpleObstacle to be implemented.
     * @param position the starting position of the entity
     * @param velocityX the starting x velocity of the entity
     * @param velocityY the starting y velocity of the entity
     * @param id the id identifying what this entity is
     */
    public Obstacle(final Position position, final double velocityX, final double velocityY, final ID id) {
        super(position, velocityX, velocityY, id);
    }

    /** return a {@link Obstacle}.
     * @param id id.
    */
    protected Obstacle(final ID id) {
        super(id);
    }

    /**
     * Class that models the simplest version of a obstacle: motionless, indestructible.
     */
    public static class SimpleObstacle extends Obstacle {

        private static final double SIMPLE_OBSTACLE_VELOCITY_X = 0;
        private static final double SIMPLE_OBSTACLE_VELOCITY_Y = 0;
        /**Constructor used to place the object in the game area.
         * @param position to place the object.
         */
        public SimpleObstacle(final Position position) {
            super(position, SIMPLE_OBSTACLE_VELOCITY_X, SIMPLE_OBSTACLE_VELOCITY_Y, ID.SIM_OBSTACLE);
        }
        @Override
        public void collide(final Entity entity) {
        } //se collide con nemici/ostacoli o loro proiettili non fa nulla sull'ostacolo, solo sul player produce degli effetti (ma è il player che si diminuirà la vita se ci sbatte)
        @Override
        protected void updateEntity() { 
        }
    }
}
