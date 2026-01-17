package exercises.ex2.part1;

import exercises.common.lex.Lexer;
import exercises.common.lex.Tag;
import exercises.common.lex.Token;
import java.io.*;

/**
 * Runner for Exercise 2.1 (Lexical Analysis).
 * <p>
 * This class uses the common {@link Lexer} to scan the {@code input.lft} file
 * and print the recognized tokens to standard output.
 * </p>
 */
public class Main {
    /**
     * Main method to execute the lexer test.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        Lexer lex = new Lexer();
        String path = "exercises/ex2/part1/input.lft";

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
