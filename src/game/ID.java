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
     * An enemy.
     */
    BASIC_ENEMY,
    /**
     * An enemy's shot.
     */
    SHOOT,


    /** {@link Obstacle.SimpleObstacle}.*/
    SMP_OBSTACLE,
    /**{@link ObstacleDecorator.BouncingObstacle} {@link Obstacle.SimpleObstacle}.*/
    BNC_OBSTACLE,
    /**{@link ObstacleDecorator.EnlargingObstacle} {@link ObstacleDecorator.BouncingObstacle} {@link Obstacle.SimpleObstacle}.*/
    ENL_BNC_OBSTACLE,
    /**{@link ObstacleDecorator.EnlargingObstacle} {@link Obstacle.SimpleObstacle}.*/
    ENL_OBSTACLE,
    /**{@link ObstacleDecorator.TimeLimitedDamageObstacle} {@link ObstacleDecorator.EnlargingObstacle} {@link ObstacleDecorator.BouncingObstacle} {@link Obstacle.SimpleObstacle}.*/
    TML_ENL_BNC_OBSTACLE,
    /**{@link ObstacleDecorator.TimeLimitedDamageObstacle} {@link ObstacleDecorator.EnlargingObstacle} {@link Obstacle.SimpleObstacle}.*/
    TML_ENL_OBSTACLE,
    /**{@link ObstacleDecorator.TimeLimitedObstacle} {@link ObstacleDecorator.BouncingObstacle} {@link Obstacle.SimpleObstacle}.*/
    TML_BNC_OBSTACLE,
    /**{@link ObstacleDecorator.TimeLimitedObstacle} {@link Obstacle.SimpleObstacle}.*/
    TML_OBSTACLE,
 

    /**
     * What's left after an enemy dies.
     */
    EXPLOSION, 
    /**
     * A powerUp.
     */
    POWER_UP;
}
