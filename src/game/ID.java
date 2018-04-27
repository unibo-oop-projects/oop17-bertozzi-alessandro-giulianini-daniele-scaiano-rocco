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
     * A basic enemy {@link enemy.BasicEnemy}.
     */
    BASIC_ENEMY,

    /**
     * A smart enemy {@link enemy.SmartEnemy}.
     */
    SMART_ENEMY,

    /**
     * A big enemy {@link enemy.BigEnemy}.
     */
    BIG_ENEMY,

    /**
     * A fast enemy {@link enemy.FastEnemy}.
     */
    FAST_ENEMY,

    /**
     * A boss enemy {@link enemy.BossEnemy}.
     */
    BOSS_ENEMY,

    /**
     * An enemy's shot {@link enemy.ShootEnemy}.
     */
    SHOOT,

    /** {@link Obstacle.SimpleObstacle}.*/
    SMP_OBSTACLE,

    /**{@link obstacles.ObstacleDecorator.BouncingObstacle} {@link obstacles.Obstacle.SimpleObstacle}.*/
    BNC_OBSTACLE,

    /**{@link obstacles.ObstacleDecorator.EnlargingObstacle} {@link obstacles.ObstacleDecorator.BouncingObstacle} {@link obstacles.Obstacle.SimpleObstacle}.*/
    ENL_BNC_OBSTACLE,

    /**{@link obstacles.ObstacleDecorator.EnlargingObstacle} {@link obstacles.Obstacle.SimpleObstacle}.*/
    ENL_OBSTACLE,

    /**{@link obstacles.ObstacleDecorator.TimeLimitedDamageObstacle} {@link obstacles.ObstacleDecorator.EnlargingObstacle} {@link obstacles.ObstacleDecorator.BouncingObstacle} {@link obstacles.Obstacle.SimpleObstacle}.*/
    TML_ENL_BNC_OBSTACLE,

    /**{@link obstacles.ObstacleDecorator.TimeLimitedDamageObstacle} {@link obstacles.ObstacleDecorator.EnlargingObstacle} {@link obstacles.Obstacle.SimpleObstacle}.*/
    TML_ENL_OBSTACLE,

    /**{@link obstacles.ObstacleDecorator.TimeLimitedObstacle} {@link obstacles.ObstacleDecorator.BouncingObstacle} {@link obstacles.Obstacle.SimpleObstacle}.*/
    TML_BNC_OBSTACLE,

    /**{@link obstacles.ObstacleDecorator.TimeLimitedObstacle} {@link obstacles.Obstacle.SimpleObstacle}.*/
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
