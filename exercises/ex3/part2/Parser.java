package exercises.ex3.part2;

import exercises.common.lex.Lexer;
import exercises.common.lex.Tag;
import exercises.common.lex.Token;
import java.io.*;

/**
 * Recursive Descent Parser with Error Recovery.
 * <p>
 * Implements the same grammar as Part 1 but includes improved error messages
 * and structure.
 * </p>
 */
public class Parser {
    private Lexer lex;
    private BufferedReader pbr;
    private Token look;

    /**
     * Constructs a new Parser.
     *
     * @param l  The Lexer instance.
     * @param br The BufferedReader input.
     */
    public Parser(Lexer l, BufferedReader br) {
        lex = l;
        pbr = br;
        move();
    }

    /**
     * Advances to the next token.
     * <p>
     * Also checks for null token (Lexical error) and reports it.
     * </p>
     */
    void move() {
        look = lex.lexical_scan(pbr);
        System.out.println("token = " + look);
        if (look == null) {
            throw new Error("Lexical error detected");
        }
    }

    /**
     * Reports a syntax error.
     *
     * @param s The error message.
     */
    void error(String s) {
        throw new Error("near line " + Lexer.line + ": " + s);
    }

    /**
     * Helper to get a human-readable description of a tag.
     * 
     * @param tag The tag ID.
     * @return A string description.
     */
    private String tagDescription(int tag) {
        switch (tag) {
            case Tag.NUM:
                return "number";
            case Tag.ID:
                return "identifier";
            case Tag.PRINT:
                return "print";
            case Tag.WHILE:
                return "while";
            case Tag.DO:
                return "do";
            case Tag.CONDITIONAL:
                return "conditional";
            case Tag.CASE:
                return "case";
            case Tag.BREAK:
                return "break";
            case Tag.DEFAULT:
                return "default";
            case Tag.USER:
                return "user";
            case Tag.ASSIGN:
                return ":=";
            case Tag.AND:
                return "&&";
            case Tag.OR:
                return "||";
            case Tag.LE:
                return "<=";
            case Tag.GE:
                return ">=";
            case Tag.EQ:
                return "==";
            case Tag.NE:
                return "!=";
            case Tag.EOF:
                return "EOF";
            default:
                return "'" + (char) tag + "'";
        }
    }

    /**
     * Matches expected token.
     * 
     * @param t Expected tag.
     */
    void match(int t) {
        if (look.tag == t) {
            if (look.tag != Tag.EOF)
                move();
        } else
            error("Syntax error: expected " + tagDescription(t) + ", found " + tagDescription(look.tag) + " (" + look
                    + ")");
    }

    /**
     * Start symbol.
     */
    public void start() {
        statlist();
        match(Tag.EOF);
    }

    private void statlist() {
        stat();
        statlistp();
    }

    private void statlistp() {
        if (look.tag == ';') {
            match(';');
            stat();
            statlistp();
        } else {
            // epsilon
        }
    }

    private void stat() {

        switch (look.tag) {
            case Tag.PRINT:
                match(Tag.PRINT);
                match('[');
                exprlist();
                match(']');
                break;

            case Tag.ID:
                match(Tag.ID);
                match(Tag.ASSIGN);
                if (look.tag == Tag.USER) {
                    match(Tag.USER);
                } else {
                    expr();
                }
                break;

            case Tag.WHILE:
                match(Tag.WHILE);
                match('(');
                bexpr();
                match(')');
                match(Tag.DO);
                stat();
                break;

            case Tag.CONDITIONAL:
                match(Tag.CONDITIONAL);
                match('[');
                caselist();
                match(']');
                match(Tag.DEFAULT);
                stat();
                break;

            case '{':
                match('{');
                statlist();
                match('}');
                break;

            default:
                error("Error in grammar (stat): unexpected token " + look);
        }
    }

    private void caselist() {
        caseitem();
        caselistp();
    }

    private void caselistp() {
        if (look.tag == Tag.CASE) {
            caseitem();
            caselistp();
        } else {
            // epsilon
        }
    }

    private void caseitem() {
        match(Tag.CASE);
        match('(');
        bexpr();
        match(')');
        match(Tag.DO);
        stat();
        if (look.tag == Tag.BREAK) {
            match(Tag.BREAK);
        }
    }

    private void bexpr() {
        switch (look.tag) {
            case Tag.GE:
            case Tag.LE:
            case Tag.EQ:
            case Tag.NE:
            case '>':
            case '<':
                move();
                expr();
                expr();
                break;
            default:
                error("Error in grammar (bexpr): unexpected token " + look);
        }
    }

    private void expr() {

        switch (look.tag) {
            case '+':
                match('+');
                if (look.tag == '[') {
                    match('[');
                    exprlist();
                    match(']');
                } else {
                    expr();
                    expr();
                }
                break;

            case '-':
                match('-');
                expr();
                expr();
                break;

            case '*':
                match('*');
                if (look.tag == '[') {
                    match('[');
                    exprlist();
                    match(']');
                } else {
                    expr();
                    expr();
                }
                break;

            case '/':
                match('/');
                expr();
                expr();
                break;

            case Tag.NUM:
                match(Tag.NUM);
                break;

            case Tag.ID:
                match(Tag.ID);
                break;

            default:
                error("Error in grammar (expr): unexpected token " + look);
        }
    }

    private void exprlist() {
        expr();
        exprlistp();
    }

    private void exprlistp() {
        if (look.tag == ',') {
            match(',');
            expr();
            exprlistp();
        } else {
            // epsilon
        }
    }

    private static void runTest(String fileName) {
        System.out.println("Processing " + fileName + "...");
        Lexer.line = 1;
        Lexer.advance = true;

        Lexer lex = new Lexer();
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            Parser parser = new Parser(lex, br);
            parser.start();
            System.out.println("Input OK");
            br.close();
        } catch (IOException e) {
            System.err.println("IO Error: " + e.getMessage());
        } catch (Error e) {
            System.err.println(e.getMessage());
        }
        System.out.println("-------------------------");
    }

    /**
     * Main method to execute tests.
     * 
     * @param args File list or empty for default tests.
     */
    public static void main(String[] args) {
        if (args.length > 0) {
            for (String arg : args) {
                runTest(arg);
            }
        } else {
            String[] tests = {
                    "exercises/ex3/part2/input.lft",
                    "exercises/ex3/part2/synt_error.lft",
                    "exercises/ex3/part2/lex_error.lft"
            };

            if (!new File(tests[0]).exists()) {
                tests = new String[] {
                        "input.lft",
                        "synt_error.lft",
                        "lex_error.lft"
                };
            }

            for (String test : tests) {
                runTest(test);
            }
        }
    }
}
