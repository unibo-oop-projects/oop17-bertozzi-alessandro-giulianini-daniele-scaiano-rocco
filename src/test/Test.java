package test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.util.List;
import java.util.stream.IntStream;

import javax.swing.JPanel;

import controller.Controller;
import game.Entity;
import game.GameImpl;
import game.GameMode;
import game.ID;
import game.Player;
import game.buffs.HighGradeBuff;
import game.buffs.PlayerPowerUp;
import game.buffs.PowerUp;
import game.buffs.PowerUpType;
import utilities.ImageLoader;
import utilities.Pair;
import view.View;

/**
 * Miscellaneous tests for ImageLoader and PowerUps.
 */
public class Test {

    /**
     * 
     */
    @org.junit.Test
    public void testImageManagement() {
        final ImageLoader loader = ImageLoader.getLoader();
        assertNotNull(loader);
        loader.findImages();
        assertFalse(loader.getEntityImages().isEmpty());
    }

    /**
     * 
     */
    @org.junit.Test
    public void testPowerUpBasics() {
        final PlayerPowerUp pu = new PlayerPowerUp(ID.POWER_UP, new Pair<>(0, 0), 1, 1, PowerUpType.SHIELD, new HighGradeBuff());
        pu.update();
        pu.setVelocity(1, 1);
        pu.update();
        pu.setVelocity(1, 1);
        pu.update();
        assertSame(pu.getPosition().getX(), 3);
        assertSame(pu.getPosition().getY(), 3);
        pu.setVelocity(1, 3);
        pu.update();
        pu.setVelocity(1, 3);
        pu.update();
        assertSame(pu.getPosition().getX(), 5);
        assertSame(pu.getPosition().getY(), 9);
        pu.collide(new PlayerPowerUp(ID.POWER_UP, new Pair<>(0, 0), 1, 1, PowerUpType.SHIELD, new HighGradeBuff()));
        assertFalse(pu.isActivated());
        final Player player = new Player(ID.PLAYER, new GameImpl(GameMode.SINGLEPLAYER));
        pu.collide(player);
        assertTrue(player.getShield() > 0);
        assertTrue(pu.isActivated());
        assertNotNull(pu.getEntityToBuff());
        IntStream.range(0, PowerUp.POWER_UP_LIFETIME + 1).forEach(i -> pu.update());
        assertTrue(pu.isDead());
        assertSame(player.getShield(), 0);
    }
}

