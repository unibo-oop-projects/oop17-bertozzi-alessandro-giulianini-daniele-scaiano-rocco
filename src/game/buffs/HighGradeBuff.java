package game.buffs;

/**
 *
 */
public final class HighGradeBuff implements BuffingStrategy {

    @Override
    public int multiplyEffect(final int effect) {
        return effect * 5;
    }

}
