package exercises.common.lex;

/**
 * Represents a numeric token.
 * <p>
 * Extends {@link Token} to include an integer value attribute.
 * </p>
 */
public class NumberTok extends Token {
    /**
     * The integer value of the number.
     */
    public int value;

    /**
     * Constructs a new NumberTok.
     *
     * @param tag The tag value (typically {@link Tag#NUM}).
     * @param v   The integer value.
     */
    public NumberTok(int tag, int v) {
        super(tag);
        value = v;
    }

    /**
     * Returns a string representation of the numeric token.
     *
     * @return A string in the format {@code <tag, value>}.
     */
    public String toString() {
        return "<" + tag + ", " + value + ">";
    }
}
