package exercises.ex1.part0;

/**
 * DFA for recognizing binary strings with at least three contiguous zeros.
 * <p>
 * This class implements a Deterministic Finite Automaton (DFA) that accepts
 * strings over the alphabet {0, 1} containing the substring "000".
 * </p>
 */
public class ThreeZeros {

    public static final int STATE_INITIAL = 0;
    public static final int STATE_ZERO = 1;
    public static final int STATE_ZERO_ZERO = 2;
    public static final int STATE_ACCEPT = 3;
    public static final int STATE_ERROR = -1;

    /**
     * Scans the input string to check if it matches the DFA's language.
     *
     * @param s The input string to check.
     * @return {@code true} if the string contains three consecutive zeros;
     *         {@code false} otherwise.
     */
    public static boolean scan(String s) {
        int state = STATE_INITIAL;
        int i = 0;

        while (state >= 0 && i < s.length()) {
            final char ch = s.charAt(i++);

            switch (state) {
                case STATE_INITIAL:
                    if (ch == '0')
                        state = STATE_ZERO;
                    else if (ch == '1')
                        state = STATE_INITIAL;
                    else
                        state = STATE_ERROR;
                    break;

                case STATE_ZERO:
                    if (ch == '0')
                        state = STATE_ZERO_ZERO;
                    else if (ch == '1')
                        state = STATE_INITIAL;
                    else
                        state = STATE_ERROR;
                    break;

                case STATE_ZERO_ZERO:
                    if (ch == '0')
                        state = STATE_ACCEPT;
                    else if (ch == '1')
                        state = STATE_INITIAL;
                    else
                        state = STATE_ERROR;
                    break;

                case STATE_ACCEPT:
                    if (ch == '0' || ch == '1')
                        state = STATE_ACCEPT;
                    else
                        state = STATE_ERROR;
                    break;
            }
        }

        return state == STATE_ACCEPT;
    }

    /**
     * Main method to test the DFA from the command line.
     *
     * @param args Command line arguments. Expects one argument: the string to test.
     */
    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println(scan(args[0]) ? "YES" : "NO");
        } else {
            System.err.println("Usage: java exercises.ex1.part0.ThreeZeros <string>");
        }
    }
}
