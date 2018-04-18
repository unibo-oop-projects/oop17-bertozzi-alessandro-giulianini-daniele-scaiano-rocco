package game;

/**
 * Every object in the game has its id to be distinguishable from others.
 */
public enum ID {
    /**
     * First player.
     */
    PLAYER,
    /**
     * Second player.
     */
    PLAYER2,
    /**
     * A bullet.
     */
    BULLET,
    /**
     * A basic enemy.
     */
    BASIC_ENEMY,
    /**
     * A smart enemy,
     */
    SMART_ENEMY,
    /**
     * A big enemy,
     */
    BIG_ENEMY,
    /**
     * A fast enemy,
     */
    FAST_ENEMY,
    /**
     * An enemy's shot.
     */
    SHOOT,


    /** {@link Obstacle.SimpleObstacle}.*/
    SMP_OBSTACLE,
    /**{@link BouncingObstacle} {@link Obstacle.SimpleObstacle}.*/
    BNC_OBSTACLE,
    /**{@link AcceleratingObstacle} {@link BouncingObstacle} {@link Obstacle.SimpleObstacle}.*/
    ACC_BNC_OBSTACLE,
    /**{@link AcceleratingObstacle} {@link Obstacle.SimpleObstacle}.*/
    ACC_OBSTACLE,
    /**{@link TimeLimitedDamageObstacle} {@link AcceleratingObstacle} {@link BouncingObstacle} {@link Obstacle.SimpleObstacle}.*/
    TML_ACC_BNC_OBSTACLE,
    /**{@link TimeLimitedDamageObstacle} {@link AcceleratingObstacle} {@link Obstacle.SimpleObstacle}.*/
    TML_ACC_OBSTACLE,
    /**{@link TimeLimitedObstacle} {@link BouncingObstacle} {@link Obstacle.SimpleObstacle}.*/
    TML_BNC_OBSTACLE,
    /**{@link TimeLimitedObstacle} {@link Obstacle.SimpleObstacle}.*/
    TML_OBSTACLE,
 

    /**
     * What's left after an enemy dies.
     */
    EXPLOSION;

}
