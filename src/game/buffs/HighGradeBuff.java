package game.buffs;

/**
 *
 */
public final class HighGradeBuff implements BuffingStrategy {

    private static final int MULTIPLIER = 2;

    @Override
    public int multiplyEffect(final int effect) {
        return effect * MULTIPLIER;
    }

}
