package game.buffs;

/**
 *
 */
public final class BasicBuff implements BuffingStrategy {

    @Override
    public int multiplyEffect(final int effect) {
        return effect * 2;
    }
}
