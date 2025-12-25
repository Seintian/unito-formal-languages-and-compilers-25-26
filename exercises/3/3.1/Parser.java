import java.io.*;

public class Parser {
    private Lexer lex;
    private BufferedReader pbr;
    private Token look;

    public Parser(Lexer l, BufferedReader br) {
        lex = l;
        pbr = br;
        move();
    }

    void move() {
        look = lex.lexical_scan(pbr);
        System.out.println("token = " + look);
    }

    void error(String s) {
        throw new Error("near line " + Lexer.line + ": " + s);
    }

    void match(int t) {
        if (look.tag == t) {
            if (look.tag != Tag.EOF) move();
        } else error("syntax error");
    }

    public void start() {
        // <prog> ::= <statlist> EOF
        statlist();
        match(Tag.EOF);
    }

    private void statlist() {
        // <statlist> ::= <stat> <statlistp>
        stat();
        statlistp();
    }

    private void statlistp() {
        // <statlistp> ::= ; <stat> <statlistp> | epsilon
        if (look.tag == ';') {
            match(';');
            stat();
            statlistp();
        } else {
            // epsilon
        }
    }

    private void stat() {
        // <stat> ::= print [ <exprlist> ]
        //          | ID := <expr>
        //          | ID := user
        //          | while ( <bexpr> ) do <stat>
        //          | conditional [ <caselist> ] default <stat>
        //          | { <statlist> }

        switch(look.tag) {
            case Tag.PRINT:
                match(Tag.PRINT);
                match('[');
                exprlist();
                match(']');
                break;

            case Tag.ID:
                match(Tag.ID);
                match(Tag.ASSIGN);
                // Check if next token is 'user'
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

    private void caselist() {
        // <caselist> ::= <caseitem> <caselistp>
        caseitem();
        caselistp();
    }

    private void caselistp() {
        // <caselistp> ::= <caseitem> <caselistp> | epsilon
        if (look.tag == Tag.CASE) {
            caseitem();
            caselistp();
        } else {
            // epsilon
        }
    }

    private void caseitem() {
        // <caseitem> ::= case ( <bexpr> ) do <stat> break 
        //              | case ( <bexpr> ) do <stat>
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
        // <bexpr> ::= <relop> <expr> <expr>
        // <relop> ::= >= | <= | == | > | < | !=
        switch(look.tag) {
            case Tag.GE:
            case Tag.LE:
            case Tag.EQ:
            case Tag.NE:
            case '>':
            case '<':
                // All relops are terminals, just advance
                move();
                expr();
                expr();
                break;
            default:
                error("Error in grammar (bexpr)");
        }
    }

    private void expr() {
        // <expr> ::= + <expr> <expr> | - <expr> <expr>
        //          | * <expr> <expr> | / <expr> <expr>
        //          | +[ <exprlist> ] | *[ <exprlist> ]
        //          | NUM | ID

        switch(look.tag) {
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

    private void exprlist() {
        // <exprlist> ::= <expr> <exprlistp>
        expr();
        exprlistp();
    }

    private void exprlistp() {
        // <exprlistp> ::= , <expr> <exprlistp> | epsilon
        if (look.tag == ',') {
            match(',');
            expr();
            exprlistp();
        } else {
            // epsilon
        }
    }

    public static void main(String[] args) {
        Lexer lex = new Lexer();
        String path = "input.lft";
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            Parser parser = new Parser(lex, br);
            parser.start();
            System.out.println("Input OK");
            br.close();
        } catch (IOException e) {e.printStackTrace();}
    }
}
