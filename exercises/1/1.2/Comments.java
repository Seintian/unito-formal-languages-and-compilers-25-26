public class Comments {

    public static boolean scan(String s) {
        int state = 0;
        int i = 0;

        while (state >= 0 && i < s.length()) {
            final char ch = s.charAt(i++);

            switch (state) {
                case 0: // Initial
                    if (ch == '/')
                        state = 1;
                    else
                        state = -1;
                    break;

                case 1: // Found /
                    if (ch == '*')
                        state = 2;
                    else
                        state = -1;
                    break;

                case 2: // Inside comment (Body)
                    if (ch == '*')
                        state = 3;
                    else if (ch == '/' || ch == 'a')
                        state = 2;
                    else
                        state = -1; // Invalid char
                    break;

                case 3: // Potential closing
                    if (ch == '/')
                        state = 4;
                    else if (ch == '*')
                        state = 3; // Stay in potential closing
                    else if (ch == 'a')
                        state = 2; // Return to body
                    else
                        state = -1;
                    break;

                case 4: // Closed (Accepted)
                    // Any further input is invalid because we want ONLY ONE occurence of */ at the
                    // end
                    state = -1;
                    break;
            }
        }
        return state == 4;
    }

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
