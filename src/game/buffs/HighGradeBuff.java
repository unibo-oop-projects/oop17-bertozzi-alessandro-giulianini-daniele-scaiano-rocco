package game.buffs;

/**
 * The power of a high level buff.
 */
public final class HighGradeBuff implements BuffingStrategy {

    private static final int MULTIPLIER = 2;

    @Override
    public int multiplyEffect(final int effect) {
        return effect * MULTIPLIER;
    }
}
