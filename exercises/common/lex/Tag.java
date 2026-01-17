package exercises.common.lex;

/**
 * Defines the constants for the tokens used in the lexical analysis.
 * <p>
 * This class contains integer constants representing the various token types
 * recognized by the language's lexer. Constants are divided into
 * single-character
 * ASCII values (implicit) and multi-character/special tokens (explicitly
 * defined > 255).
 * </p>
 */
public class Tag {
    /**
     * Constant representing the End Of File (EOF).
     */
    public final static int EOF = -1;

    /**
     * Constant representing a numeric literal.
     */
    public final static int NUM = 256;

    /**
     * Constant representing an identifier (variable name, etc.).
     */
    public final static int ID = 257;

    /**
     * Constant representing the 'print' keyword.
     */
    public final static int PRINT = 258;

    /**
     * Constant representing the 'while' keyword.
     */
    public final static int WHILE = 259;

    /**
     * Constant representing the 'do' keyword.
     */
    public final static int DO = 260;

    /**
     * Constant representing the 'conditional' keyword.
     */
    public final static int CONDITIONAL = 261;

    /**
     * Constant representing the 'case' keyword.
     */
    public final static int CASE = 262;

    /**
     * Constant representing the 'break' keyword.
     */
    public final static int BREAK = 263;

    /**
     * Constant representing the 'default' keyword.
     */
    public final static int DEFAULT = 264;

    /**
     * Constant representing the 'user' keyword.
     */
    public final static int USER = 265;

    /**
     * Constant representing the assignment operator ':='.
     */
    public final static int ASSIGN = 266;

    /**
     * Constant representing the logical AND operator '&&'.
     */
    public final static int AND = 267;

    /**
     * Constant representing the logical OR operator '||'.
     */
    public final static int OR = 268;

    /**
     * Constant representing the less-than-or-equal relational operator '<='.
     */
    public final static int LE = 269;

    /**
     * Constant representing the greater-than-or-equal relational operator '>='.
     */
    public final static int GE = 270;

    /**
     * Constant representing the equality relational operator '=='.
     */
    public final static int EQ = 271;

    /**
     * Constant representing the inequality relational operator '!='.
     */
    public final static int NE = 272;
}
