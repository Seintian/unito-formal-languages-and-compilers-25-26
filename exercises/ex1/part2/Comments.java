package exercises.ex1.part2;

/**
 * DFA implementation for recognizing C-style multi-line comments.
 * <p>
 * This class implements a Deterministic Finite Automaton (DFA) that accepts
 * strings
 * starting with '/*' and ending with the first subsequent '*&#47;'.
 * It is designed to validate the structure of C-style comments.
 * </p>
 */
public class Comments {

    public static final int STATE_INITIAL = 0;
    public static final int STATE_SLASH = 1;
    public static final int STATE_COMMENT_BODY = 2;
    public static final int STATE_STAR = 3;
    public static final int STATE_CLOSED = 4;
    public static final int STATE_ERROR = -1;

    /**
     * Scans the input string to check if it is a valid closed comment.
     *
     * @param s The input string to check.
     * @return {@code true} if the string is a valid comment; {@code false}
     *         otherwise.
     */
    public static boolean scan(String s) {
        int state = STATE_INITIAL;
        int i = 0;

        while (state >= 0 && i < s.length()) {
            final char ch = s.charAt(i++);

            switch (state) {
                case STATE_INITIAL:
                    if (ch == '/')
                        state = STATE_SLASH;
                    else
                        state = STATE_ERROR;
                    break;

                case STATE_SLASH:
                    if (ch == '*')
                        state = STATE_COMMENT_BODY;
                    else
                        state = STATE_ERROR;
                    break;

                case STATE_COMMENT_BODY:
                    if (ch == '*')
                        state = STATE_STAR;
                    else
                        state = STATE_COMMENT_BODY;
                    break;

                case STATE_STAR:
                    if (ch == '/')
                        state = STATE_CLOSED;
                    else if (ch == '*')
                        state = STATE_STAR;
                    else
                        state = STATE_COMMENT_BODY;
                    break;

                case STATE_CLOSED:
                    state = STATE_ERROR;
                    break;
            }
        }

        return state == STATE_CLOSED;
    }

    /**
     * Main method to run automated tests on the Comments DFA.
     *
     * @param args Command line arguments (unused).
     */
    public static void main(String[] args) {
        String[] valid = {
            "/****/", "/*a*a*/", "/*a/**/", "/**a///a/a**/", "/**/", "/*/*/",
            "/*a*/", "/*aa*/", "/**a**/"
        };

        String[] invalid = {
            "/*/", "/**/***/",
            "/*a", "/*", "*/", "a/*a*/", "/*a*/a", "/*******/a", "/**/**/*", "/*/"
        };

        System.out.println("Testing Valid Strings (Should be OK):");
        for (String s : valid) {
            boolean result = scan(s);
            System.out.println("'" + s + "': " + (result ? "OK" : "FAIL") + (result ? "" : " (Expected OK)"));
        }

        System.out.println("\nTesting Invalid Strings (Should be FAIL):");
        for (String s : invalid) {
            boolean result = scan(s);
            System.out.println("'" + s + "': " + (result ? "OK" : "FAIL") + (!result ? "" : " (Expected FAIL)"));
        }
    }
}
