package game.buffs;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import game.ID;
import game.Level;
import utilities.Clamp;
import utilities.Pair;
import view.ViewImpl;

/**
 * The class used to spawn powerUps.
 */
public final class PowerUpSpawner {

    private final int spawnNuke;
    private final int spawnFreeze;

    /**
     * 
     */
    public PowerUpSpawner() {
        final Random random = new Random();
        this.spawnNuke = random.nextInt(100);
        this.spawnFreeze = random.nextInt(100);
    }

    /**
     * @param level the current level
     * @return a list of randomly generated powerUps
     */
    public List<PlayerPowerUp> spawnPlayerPowerUps(final Level level) {
        final List<PlayerPowerUp> list = new ArrayList<>();
        final Random random = new Random();
        final BuffingStrategy strategy = level.getLevel() < 5 ? new LowGradeBuff() : level.getLevel() < 10 ? new BasicBuff() : new HighGradeBuff();
        int randomNumber;
        PowerUpType type;
        int numberOfPowerUpsToSpawn = random.nextInt(3) + 1;
        while (numberOfPowerUpsToSpawn > 0) {
            randomNumber = random.nextInt(800);
            switch (randomNumber) {
            case 0 : type = PowerUpType.HEALTH_RECOVERY;
            break;
            case 1 : type = PowerUpType.SPEED_BOOST;
            break;
            case 2 : type = PowerUpType.FIRE_RATE_BOOST;
            break;
            default : type = PowerUpType.SHIELD;
            }
            list.add(new PlayerPowerUp(ID.POWER_UP, this.generateRandomPosition(), this.generateRandomVelocity(), this.generateRandomVelocity(), type, strategy));
            numberOfPowerUpsToSpawn--;
        }
        return list;
    }

    /**
     * @return a new random generated position
     */
    private Pair<Integer, Integer> generateRandomPosition() {
        final Random random = new Random();
        final int xPosition = Clamp.clamp(random.nextInt(ViewImpl.SCREEN_WIDTH), 0 + PowerUp.WIDTH / 2, ViewImpl.SCREEN_WIDTH - PowerUp.WIDTH / 2);
        final int yPosition = Clamp.clamp(random.nextInt(ViewImpl.SCREEN_HEIGHT), 0 + PowerUp.HEIGHT / 2, ViewImpl.SCREEN_HEIGHT - PowerUp.HEIGHT / 2);
        return new Pair<Integer, Integer>(xPosition, yPosition);
    }

    /**
     * @return a new random generated velocity
     */
    private int generateRandomVelocity() {
        final Random random = new Random();
        return random.nextInt(10) + 1;
    }

    /**
     * @param level the current level
     * @return and optional which could contain a GlobalPowerUp or nothing
     */
    public Optional<GlobalPowerUp> spawnGlobalPowerUp(final Level level) {
        final Random random = new Random();
        final int randomNumber;
        final PowerUpType type;
        randomNumber = random.nextInt(100);
        if (randomNumber == this.spawnNuke) {
            type = PowerUpType.NUKE;
        } else if (randomNumber == this.spawnFreeze) {
            type = PowerUpType.FREEZE;
        } else {
            return Optional.empty();
        }
        return Optional.of(new GlobalPowerUp(ID.POWER_UP, this.generateRandomPosition(), this.generateRandomVelocity(), this.generateRandomVelocity(), type));
    }
}
