package game;

/**
 * Every entity in the game has its id to be distinguishable from others.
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
     * An enemy's shoot
     */
    SHOOT,


    /** {@link SimpleObstacle}.*/
    SIM_OBSTACLE,
    /**{@link MovingObstacle}.*/
    MOV_OBSTACLE,
    /**{@link VulnerableObstacle} {@link MovingObstacle}.*/
    VUL_MOV_OBSTACLE,
    /**{@link VulnerableObstacle}.*/
    VUL_OBSTACLE,
    /**{@link MultipleDamageObstacle} {@link VulnerableObstacle} {@link MovingObstacle}.*/
    MUL_VUL_MOV_OBSTACLE,
    /**{@link MultipleDamageObstacle} {@link VulnerableObstacle}.*/
    MUL_VUL_OBSTACLE,
    /**{@link MultipleDamageObstacle} {@link MovingObstacle}.*/
    MUL_MOV_OBSTACLE,
    /**{@link MultipleDamageObstacle}.*/
    MUL_OBSTACLE,
 
    /**
     * What's left after an enemy or player dies.
     */
    EXPLOSION;

}
