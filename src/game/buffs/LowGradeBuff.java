package game.buffs;

/**
 *
 */
public final class LowGradeBuff implements BuffingStrategy {

    @Override
    public int multiplyEffect(final int effect) {
        return effect;
    }

}
