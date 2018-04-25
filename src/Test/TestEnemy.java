package test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import game.GameImpl;
import game.GameMode;
import game.ID;
import game.Player;
import game.enemy.SmartEnemy;
import game.enemy.FastEnemy;
import game.enemy.BasicEnemy;
import game.enemy.BigEnemy;
import game.enemy.BossEnemy;
import game.enemy.AbstractEnemy;
import utilities.Pair;

/**
 * Class to test the enemy and their shots, {@link BasicEnemy}, {@link FastEnemy}, {@link BigEnemy}, {@link SmartEnemy}, {@link BossEnemy} and {@link Shoot}.
 *
 */
public class TestEnemy {

    /**
     * 
     */
    @org.junit.Test
    public void testBasicEnemy() {
        final GameImpl game = new GameImpl(GameMode.SINGLEPLAYER);
        final AbstractEnemy basic = new BasicEnemy(game);
        basic.createThisEnemy();
        assertNotNull(basic);
        final Pair<Integer, Integer> position = basic.getPosition();
        assertTrue(position != new Player(ID.PLAYER, game).getPosition());
        assertFalse(position == new Pair<Integer, Integer>(0, 0));
    }
    /**
     * 
     */
    @org.junit.Test
    public void testFastEnemy() {
        final GameImpl game = new GameImpl(GameMode.SINGLEPLAYER);
        final AbstractEnemy fast = new FastEnemy(game);
        fast.createThisEnemy();
        assertNotNull(fast);
        final Pair<Integer, Integer> position = fast.getPosition();
        assertTrue(position != new Player(ID.PLAYER, game).getPosition());
        assertFalse(position == new Pair<Integer, Integer>(0, 0));
    }
    /**
     * 
     */
    @org.junit.Test
    public void testBigEnemy() {
        final GameImpl game = new GameImpl(GameMode.SINGLEPLAYER);
        final AbstractEnemy big = new BigEnemy(game);
        big.createThisEnemy();
        assertNotNull(big);
        final Pair<Integer, Integer> position = big.getPosition();
        assertTrue(position != new Player(ID.PLAYER, game).getPosition());
        assertFalse(position == new Pair<Integer, Integer>(0, 0));
    }
    /**
     * 
     */
    @org.junit.Test
    public void testSmartEnemy() {
        final GameImpl game = new GameImpl(GameMode.SINGLEPLAYER);
        final AbstractEnemy smart = new SmartEnemy(game);
        smart.createThisEnemy();
        assertNotNull(smart);
        final Pair<Integer, Integer> position = smart.getPosition();
        assertTrue(position != new Player(ID.PLAYER, game).getPosition());
        assertFalse(position == new Pair<Integer, Integer>(0, 0));
    }
    /**
     * 
     */
    @org.junit.Test
    public void testBossEnemy() {
        final GameImpl game = new GameImpl(GameMode.SINGLEPLAYER);
        final AbstractEnemy boss = new BossEnemy(game);
        boss.createThisEnemy();
        assertNotNull(boss);
        final Pair<Integer, Integer> position = boss.getPosition();
        assertTrue(position != new Player(ID.PLAYER, game).getPosition());
        assertFalse(position == new Pair<Integer, Integer>(0, 0));
    }
}
