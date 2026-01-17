package exercises.ex1.part1;

/**
 * DFA for recognizing valid identifiers.
 * <p>
 * This class implements a Deterministic Finite Automaton (DFA) that recognizes
 * identifiers
 * conforming to the following rules:
 * <ul>
 * <li>Must start with a letter (lowercase or uppercase) or an underscore.</li>
 * <li>Can contain alphanumeric characters (letters and digits) and
 * underscores.</li>
 * <li>Must contain at least one alphanumeric character if it starts with an
 * underscore,
 * preventing identifiers composed solely of underscores (e.g., "_",
 * "___").</li>
 * </ul>
 * </p>
 */
public class Identifiers {

    public static final int STATE_INITIAL = 0;
    public static final int STATE_UNDERSCORE = 1;
    public static final int STATE_VALID = 2;
    public static final int STATE_SINK_ERROR = 3;
    public static final int STATE_ERROR = -1;

    /**
     * Scans the input string to check if it is a valid identifier.
     *
     * @param s The input string to check.
     * @return {@code true} if the string is a valid identifier; {@code false}
     *         otherwise.
     */
    public static boolean scan(String s) {
        int state = STATE_INITIAL;
        int i = 0;

        while (state >= 0 && i < s.length()) {
            final char ch = s.charAt(i++);

            switch (state) {
                case STATE_INITIAL:
                    if (ch == '_') {
                        state = STATE_UNDERSCORE;
                    } else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                        state = STATE_VALID;
                    } else if ((ch >= '0' && ch <= '9')) {
                        state = STATE_SINK_ERROR;
                    } else {
                        state = STATE_ERROR;
                    }
                    break;

                case STATE_UNDERSCORE:
                    if (ch == '_') {
                        state = STATE_UNDERSCORE;
                    } else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')) {
                        state = STATE_VALID;
                    } else {
                        state = STATE_ERROR;
                    }
                    break;

                case STATE_VALID:
                    if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9') || ch == '_') {
                        state = STATE_VALID;
                    } else {
                        state = STATE_ERROR;
                    }
                    break;

                case STATE_SINK_ERROR:
                    state = STATE_SINK_ERROR;
                    break;
            }
        }
        return state == STATE_VALID;
    }

    /**
     * Main method to run automated tests on the Identifier DFA.
     *
     * @param args Command line arguments (unused).
     */
    public static void main(String[] args) {
        String[] valid = {
                "x", "flag1", "x2y2", "x_1", "lft_lab", "_temp", "x_1_y_2", "x___", "__5",
                "Algorithm_1", "_result", "MAX_VALUE", "i", "tmp_", "a_b_c", "_1"
        };
        String[] invalid = {
                "5", "221B", "123", "9_to_5", "___",
                "_", "__", "7eleven", "123_abc", "identifier@", "null!"
        };

        System.out.println("Testing Valid Strings (Should all be OK):");
        for (String s : valid) {
            boolean result = scan(s);
            System.out.println("'" + s + "': " + (result ? "OK" : "FAIL") + (result ? "" : " (Expected OK)"));
        }

        System.out.println("\nTesting Invalid Strings (Should all be FAIL):");
        for (String s : invalid) {
            boolean result = scan(s);
            System.out.println("'" + s + "': " + (result ? "OK" : "FAIL") + (!result ? "" : " (Expected FAIL)"));
        }
    }
}
