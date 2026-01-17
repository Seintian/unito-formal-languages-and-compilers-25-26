package exercises.ex3.part0;

import exercises.common.lex.Lexer;
import exercises.common.lex.Tag;
import exercises.common.lex.Token;
import java.io.*;

/**
 * Recursive Descent Parser for Arithmetic Expressions (Example 3.1).
 * <p>
 * This class implements a recursive descent parser for simple arithmetic
 * expressions
 * involving addition, subtraction, multiplication, and division of non-negative
 * integers.
 * It follows the grammar:
 * <ul>
 * <li>&lt;start&gt; ::= &lt;expr&gt; EOF</li>
 * <li>&lt;expr&gt; ::= &lt;term&gt; &lt;exprp&gt;</li>
 * <li>&lt;exprp&gt; ::= + &lt;term&gt; &lt;exprp&gt; | - &lt;term&gt;
 * &lt;exprp&gt; | &epsilon;</li>
 * <li>&lt;term&gt; ::= &lt;fact&gt; &lt;termp&gt;</li>
 * <li>&lt;termp&gt; ::= * &lt;fact&gt; &lt;termp&gt; | / &lt;fact&gt;
 * &lt;termp&gt; | &epsilon;</li>
 * <li>&lt;fact&gt; ::= ( &lt;expr&gt; ) | NUM</li>
 * </ul>
 * </p>
 */
public class Parser {
    private Lexer lex;
    private BufferedReader pbr;
    private Token look;

    /**
     * Constructs a new Parser.
     *
     * @param l  The Lexer instance to use.
     * @param br The BufferedReader input source.
     */
    public Parser(Lexer l, BufferedReader br) {
        lex = l;
        pbr = br;
        move();
    }

    /**
     * Advances the input by one token.
     * <p>
     * Reads the next token from the lexer and prints it to standard output.
     * </p>
     */
    void move() {
        look = lex.lexical_scan(pbr);
        System.out.println("token = " + look);
    }

    /**
     * Reports a syntax error and stops parsing.
     *
     * @param s The error message.
     */
    void error(String s) {
        throw new Error("near line " + Lexer.line + ": " + s);
    }

    /**
     * Matches the current token against the expected tag.
     * <p>
     * If the current token matches {@code t}, advances to the next token.
     * Otherwise, reports a syntax error.
     * </p>
     *
     * @param t The expected tag value.
     */
    void match(int t) {
        if (look.tag == t) {
            if (look.tag != Tag.EOF)
                move();
        } else
            error("syntax error");
    }

    /**
     * Start symbol for the grammar.
     * <p>
     * {@code <start> ::= <expr> EOF}
     * </p>
     */
    public void start() {
        switch (look.tag) {
            case '(':
            case Tag.NUM:
                expr();
                match(Tag.EOF);
                break;
            default:
                error("Error in grammar (start)");
        }
    }

    /**
     * Parses an expression.
     * <p>
     * {@code <expr> ::= <term> <exprp>}
     * </p>
     */
    private void expr() {
        switch (look.tag) {
            case '(':
            case Tag.NUM:
                term();
                exprp();
                break;
            default:
                error("Error in grammar (expr)");
        }
    }

    /**
     * Parses the continuation of an expression.
     * <p>
     * {@code <exprp> ::= + <term> <exprp> | - <term> <exprp> | epsilon}
     * </p>
     */
    private void exprp() {
        switch (look.tag) {
            case '+':
                match('+');
                term();
                exprp();
                break;
            case '-':
                match('-');
                term();
                exprp();
                break;
            case ')':
            case Tag.EOF:
                break;
            default:
                error("Error in grammar (exprp)");
        }
    }

    /**
     * Parses a term.
     * <p>
     * {@code <term> ::= <fact> <termp>}
     * </p>
     */
    private void term() {
        switch (look.tag) {
            case '(':
            case Tag.NUM:
                fact();
                termp();
                break;
            default:
                error("Error in grammar (term)");
        }
    }

    /**
     * Parses the continuation of a term.
     * <p>
     * {@code <termp> ::= * <fact> <termp> | / <fact> <termp> | epsilon}
     * </p>
     */
    private void termp() {
        switch (look.tag) {
            case '*':
                match('*');
                fact();
                termp();
                break;
            case '/':
                match('/');
                fact();
                termp();
                break;
            case '+':
            case '-':
            case ')':
            case Tag.EOF:
                break;
            default:
                error("Error in grammar (termp)");
        }
    }

    /**
     * Parses a factor.
     * <p>
     * {@code <fact> ::= ( <expr> ) | NUM}
     * </p>
     */
    private void fact() {
        switch (look.tag) {
            case '(':
                match('(');
                expr();
                match(')');
                break;
            case Tag.NUM:
                match(Tag.NUM);
                break;
            default:
                error("Error in grammar (fact)");
        }
    }

    /**
     * Main method to run the parser.
     *
     * @param args Command line arguments (expects input file path or defaults to
     *             {@code input.lft}).
     */
    public static void main(String[] args) {
        Lexer lex = new Lexer();
        String path = "exercises/ex3/part0/input.lft";
        File f = new File(path);
        if (!f.exists()) {
            path = "input.lft";
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            Parser parser = new Parser(lex, br);
            parser.start();
            System.out.println("Input OK");
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
