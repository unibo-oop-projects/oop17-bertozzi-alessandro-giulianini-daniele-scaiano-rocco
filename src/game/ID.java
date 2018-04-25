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
     * A basic enemy {@link BasicEnemy}.
     */
    BASIC_ENEMY,

    /**
     * A smart enemy {@link SmartEnemy}.
     */
    SMART_ENEMY,

    /**
     * A big enemy {@link BigEnemy}.
     */
    BIG_ENEMY,

    /**
     * A fast enemy {@link FastEnemy}.
     */
    FAST_ENEMY,

    /**
     * A boss enemy {@link BossEnemy}.
     */
    BOSS_ENEMY,

    /**
     * An enemy's shot {@link ShootEnemy}.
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
     * An effect, for example an explosion.
     */
    EFFECT,

    /**
     * A powerUp.
     */
    POWER_UP;
}
