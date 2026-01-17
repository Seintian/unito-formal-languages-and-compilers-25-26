package exercises.ex2.part2;

import exercises.common.lex.Lexer;
import exercises.common.lex.Tag;
import exercises.common.lex.Token;
import java.io.*;

/**
 * Runner for Exercise 2.2.
 * <p>
 * Demonstrates the Lexer's capability to handle comments and other tokens
 * using the common {@link Lexer} logic.
 * </p>
 */
public class Main {
    /**
     * Main method to execute the lexer test.
     *
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        Lexer lex = new Lexer();
        String path = "exercises/ex2/part2/input.lft";

        File f = new File(path);
        if (!f.exists()) {
            path = "input.lft";
        }

        System.out.println("Lexing file: " + path);
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            Token tok;
            do {
                tok = lex.lexical_scan(br);
                if (tok != null) {
                    System.out.println("Scan: " + tok);
                }
            } while (tok != null && tok.tag != Tag.EOF);
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
