package exercises.common.lex;

/**
 * Represents a word token (identifiers or keywords).
 * <p>
 * Extends {@link Token} to include a lexeme string attribute, which stores the
 * actual text of the word.
 * </p>
 */
public class Word extends Token {
    /**
     * The lexeme string (the actual text found in the source code).
     */
    public String lexeme = "";

    /**
     * Constructs a new Word token.
     *
     * @param tag The tag value (e.g., Tag.ID or a specific keyword constant).
     * @param s   The lexeme string.
     */
    public Word(int tag, String s) {
        super(tag);
        lexeme = s;
    }

    /**
     * Returns a string representation of the word token.
     *
     * @return A string in the format {@code <tag, lexeme>}.
     */
    public String toString() {
        return "<" + tag + ", " + lexeme + ">";
    }

    /** Token for 'print' keyword */
    public static final Word t_print = new Word(Tag.PRINT, "print");
    /** Token for 'while' keyword */
    public static final Word t_while = new Word(Tag.WHILE, "while");
    /** Token for 'do' keyword */
    public static final Word t_do = new Word(Tag.DO, "do");
    /** Token for 'conditional' keyword */
    public static final Word t_conditional = new Word(Tag.CONDITIONAL, "conditional");
    /** Token for 'case' keyword */
    public static final Word t_case = new Word(Tag.CASE, "case");
    /** Token for 'break' keyword */
    public static final Word t_break = new Word(Tag.BREAK, "break");
    /** Token for 'default' keyword */
    public static final Word t_default = new Word(Tag.DEFAULT, "default");
    /** Token for 'user' keyword */
    public static final Word t_user = new Word(Tag.USER, "user");
}
