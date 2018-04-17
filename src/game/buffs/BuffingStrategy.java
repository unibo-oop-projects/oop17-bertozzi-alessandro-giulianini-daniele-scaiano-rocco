package game.buffs;

/**
 *
 */
public interface BuffingStrategy {
    /**
     * @param effect the effect to multiply
     * @return the multiplied effect
     */
    int multiplyEffect(int effect);
}
