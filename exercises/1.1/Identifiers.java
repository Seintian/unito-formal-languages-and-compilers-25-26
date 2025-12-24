public class Identifiers {

    public static boolean scan(String s) {
        int state = 0;
        int i = 0;

        while (state >= 0 && i < s.length()) {
            final char ch = s.charAt(i++);

            switch (state) {
                case 0:
                    if (ch == '_') {
                        state = 1;
                    } else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                        state = 2;
                    } else if ((ch >= '0' && ch <= '9')) { // Starts with digit -> Error
                        state = 3;
                    } else {
                        state = -1; // Invalid character
                    }
                    break;

                case 1:
                    if (ch == '_') {
                        state = 1; // Loop on underscore
                    } else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')) {
                        state = 2; // Transition to valid
                    } else {
                        state = -1;
                    }
                    break;

                case 2:
                    if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9') || ch == '_') {
                        state = 2; // Stay valid
                    } else {
                        state = -1;
                    }
                    break;

                case 3:
                    // Dead state
                    state = 3;
                    break;
            }
        }
        return state == 2;
    }

    public static void main(String[] args) {
        // Testing based on assignment examples and additional cases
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
