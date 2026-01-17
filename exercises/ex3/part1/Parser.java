package exercises.ex3.part1;

import exercises.common.lex.Lexer;
import exercises.common.lex.Tag;
import exercises.common.lex.Token;
import java.io.*;

/**
 * Recursive Descent Parser for the language.
 * <p>
 * This parser implements the grammar for the language using a recursive descent
 * strategy.
 * This version (Part 1) does not include advanced error recovery.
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
     * {@code <prog> ::= <statlist> EOF}
     * </p>
     */
    public void start() {
        statlist();
        match(Tag.EOF);
    }

    /**
     * Parses a list of statements.
     * <p>
     * {@code <statlist> ::= <stat> <statlistp>}
     * </p>
     */
    private void statlist() {
        stat();
        statlistp();
    }

    /**
     * Parses the continuation of a statement list.
     * <p>
     * {@code <statlistp> ::= ; <stat> <statlistp> | epsilon}
     * </p>
     */
    private void statlistp() {
        if (look.tag == ';') {
            match(';');
            stat();
            statlistp();
        } else {
            // epsilon
        }
    }

    /**
     * Parses a single statement.
     * <p>
     * Productions:
     * <ul>
     * <li>{@code <stat> ::= print [ <exprlist> ]}</li>
     * <li>{@code <stat> ::= ID := <expr>}</li>
     * <li>{@code <stat> ::= ID := user}</li>
     * <li>{@code <stat> ::= while ( <bexpr> ) do <stat>}</li>
     * <li>{@code <stat> ::= conditional [ <caselist> ] default <stat>}</li>
     * <li>{@code <stat> ::= { <statlist> }}</li>
     * </ul>
     * </p>
     */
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
                error("Error in grammar (stat)");
        }
    }

    /**
     * Parses a list of cases in a conditional statement.
     * <p>
     * {@code <caselist> ::= <caseitem> <caselistp>}
     * </p>
     */
    private void caselist() {
        caseitem();
        caselistp();
    }

    /**
     * Parses the continuation of a case list.
     * <p>
     * {@code <caselistp> ::= <caseitem> <caselistp> | epsilon}
     * </p>
     */
    private void caselistp() {
        if (look.tag == Tag.CASE) {
            caseitem();
            caselistp();
        } else {
            // epsilon
        }
    }

    /**
     * Parses a single case item.
     * <p>
     * {@code <caseitem> ::= case ( <bexpr> ) do <stat> [break]}
     * </p>
     */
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

    /**
     * Parses a boolean expression.
     * <p>
     * {@code <bexpr> ::= <relop> <expr> <expr>}
     * </p>
     */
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
                error("Error in grammar (bexpr)");
        }
    }

    /**
     * Parses an arithmetic expression.
     * <p>
     * Productions:
     * <ul>
     * <li>{@code <expr> ::= + <expr> <expr>}</li>
     * <li>{@code <expr> ::= - <expr> <expr>}</li>
     * <li>{@code <expr> ::= * <expr> <expr>}</li>
     * <li>{@code <expr> ::= / <expr> <expr>}</li>
     * <li>{@code <expr> ::= NUM}</li>
     * <li>{@code <expr> ::= ID}</li>
     * </ul>
     * </p>
     */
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
                error("Error in grammar (expr)");
        }
    }

    /**
     * Parses a list of expressions.
     * <p>
     * {@code <exprlist> ::= <expr> <exprlistp>}
     * </p>
     */
    private void exprlist() {
        expr();
        exprlistp();
    }

    /**
     * Parses the continuation of an expression list.
     * <p>
     * {@code <exprlistp> ::= , <expr> <exprlistp> | epsilon}
     * </p>
     */
    private void exprlistp() {
        if (look.tag == ',') {
            match(',');
            expr();
            exprlistp();
        } else {
            // epsilon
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
        String path = "exercises/ex3/part1/input.lft";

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
