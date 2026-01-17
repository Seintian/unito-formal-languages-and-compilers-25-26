package exercises.common.lex;

/**
 * Represents a token in the source code.
 * <p>
 * A token is a pair consisting of a tag (identifying the token type) and
 * possibly
 * additional attribute values (handled by subclasses like {@link Word} and
 * {@link NumberTok}).
 * This base class represents simple tokens that do not need extra attributes
 * (e.g., operators, punctuation).
 * </p>
 */
public class Token {
    /**
     * The tag identifying the type of this token.
     * 
     * @see Tag
     */
    public final int tag;

    /**
     * Constructs a new Token with the specified tag.
     *
     * @param t The integer tag for this token.
     */
    public Token(int t) {
        tag = t;
    }

    /**
     * Returns a string representation of the token.
     *
     * @return A string in the format {@code <tag>}.
     */
    public String toString() {
        return "<" + tag + ">";
    }

    /** Token for assignment ':=' */
    public static final Token assign = new Token(Tag.ASSIGN);
    /** Token for logical AND '&&' */
    public static final Token and = new Token(Tag.AND);
    /** Token for logical OR '||' */
    public static final Token or = new Token(Tag.OR);
    /** Token for less-than-or-equal '<=' */
    public static final Token le = new Token(Tag.LE);
    /** Token for greater-than-or-equal '>=' */
    public static final Token ge = new Token(Tag.GE);
    /** Token for equal '==' */
    public static final Token eq = new Token(Tag.EQ);
    /** Token for not-equal '!=' */
    public static final Token ne = new Token(Tag.NE);
    /** Token for less-than '<' */
    public static final Token lt = new Token('<');
    /** Token for greater-than '>' */
    public static final Token gt = new Token('>');
    /** Token for left parenthesis '(' */
    public static final Token lpt = new Token('(');
    /** Token for right parenthesis ')' */
    public static final Token rpt = new Token(')');
    /** Token for left brace '{' */
    public static final Token lpg = new Token('{');
    /** Token for right brace '}' */
    public static final Token rpg = new Token('}');
    /** Token for left bracket '[' */
    public static final Token lpq = new Token('[');
    /** Token for right bracket ']' */
    public static final Token rpq = new Token(']');
    /** Token for plus '+' */
    public static final Token plus = new Token('+');
    /** Token for minus '-' */
    public static final Token minus = new Token('-');
    /** Token for multiplication '*' */
    public static final Token mult = new Token('*');
    /** Token for division '/' */
    public static final Token div = new Token('/');
    /** Token for comma ',' */
    public static final Token comma = new Token(',');
    /** Token for semicolon ';' */
    public static final Token semicolon = new Token(';');
}
