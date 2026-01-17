import java.io.*;

public class Translator {
    private Lexer lex;
    private BufferedReader pbr;
    private Token look;

    SymbolTable st = new SymbolTable();
    CodeGenerator code = new CodeGenerator();
    int count = 0;

    public Translator(Lexer l, BufferedReader br) {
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
            if (look.tag != Tag.EOF)
                move();
        } else
            error("syntax error");
    }

    public void prog() {
        int lnext_prog = code.newLabel();
        statlist(lnext_prog);
        code.emitLabel(lnext_prog);
        match(Tag.EOF);
        try {
            code.toJasmin();
        } catch (java.io.IOException e) {
            System.out.println("IO error\n");
        }
    }

    public void statlist(int lnext) {
        stat(lnext);
        statlistp(lnext);
    }

    public void statlistp(int lnext) {
        if (look.tag == ';') {
            match(';');
            stat(lnext);
            statlistp(lnext);
        }
    }

    public void stat(int lnext) {
        switch (look.tag) {
            case Tag.PRINT:
                match(Tag.PRINT);
                match('[');
                exprlist(OpCode.invokestatic);
                match(']');
                break;

            case Tag.ID:
                int id_addr = st.lookupAddress(((Word) look).lexeme);
                if (id_addr == -1) {
                    id_addr = count;
                    st.insert(((Word) look).lexeme, count++);
                }
                match(Tag.ID);
                match(Tag.ASSIGN);
                if (look.tag == Tag.USER) {
                    match(Tag.USER);
                    code.emit(OpCode.invokestatic, 0); // read
                    code.emit(OpCode.istore, id_addr);
                } else {
                    expr();
                    code.emit(OpCode.istore, id_addr);
                }
                break;

            case Tag.WHILE:
                match(Tag.WHILE);
                int loop_start = code.newLabel();
                code.emitLabel(loop_start);
                match('(');
                int true_label = code.newLabel();
                int after_while = code.newLabel();
                bexpr(true_label, after_while);
                match(')');
                code.emitLabel(true_label);
                match(Tag.DO);
                stat(loop_start); // instruction inside while should loop back
                code.emit(OpCode.GOto, loop_start);
                code.emitLabel(after_while);
                break;

            case Tag.CONDITIONAL:
                match(Tag.CONDITIONAL);
                match('[');
                int after_cond = code.newLabel();
                caselist(after_cond);
                match(']');
                match(Tag.DEFAULT);
                stat(lnext);
                code.emitLabel(after_cond);
                break;

            case '{':
                match('{');
                statlist(lnext);
                match('}');
                break;

            default:
                error("Error in grammar (stat)");
        }
    }

    private void caselist(int lnext) {
        int next_case = code.newLabel();
        caseitem(lnext, next_case);
        code.emitLabel(next_case);
        caselistp(lnext);
    }

    private void caselistp(int lnext) {
        if (look.tag == Tag.CASE) {
            int next_case = code.newLabel();
            caseitem(lnext, next_case);
            code.emitLabel(next_case);
            caselistp(lnext);
        }
    }

    private void caseitem(int lnext, int next_case) {
        match(Tag.CASE);
        match('(');
        int true_label = code.newLabel();
        bexpr(true_label, next_case);
        match(')');
        code.emitLabel(true_label);
        match(Tag.DO);
        stat(lnext);

        if (look.tag == Tag.BREAK) {
            match(Tag.BREAK);
            code.emit(OpCode.GOto, lnext);
        }
    }

    private void bexpr(int ltrue, int lfalse) {
        if (look.tag == Tag.AND) {
            match(Tag.AND);
            int lnext = code.newLabel();
            bexpr(lnext, lfalse);
            code.emitLabel(lnext);
            bexpr(ltrue, lfalse);
        } else if (look.tag == Tag.OR) {
            match(Tag.OR);
            int lnext = code.newLabel();
            bexpr(ltrue, lnext);
            code.emitLabel(lnext);
            bexpr(ltrue, lfalse);
        } else if (look.tag == Tag.GE || look.tag == Tag.LE || look.tag == Tag.EQ ||
                look.tag == Tag.NE || look.tag == '>' || look.tag == '<') {

            OpCode op = relop();
            expr();
            expr();
            code.emit(op, ltrue);
            code.emit(OpCode.GOto, lfalse);
        } else {
            error("Error in grammar (bexpr) with " + look);
        }
    }

    private OpCode relop() {
        switch (look.tag) {
            case Tag.GE:
                match(Tag.GE);
                return OpCode.if_icmpge;
            case Tag.LE:
                match(Tag.LE);
                return OpCode.if_icmple;
            case Tag.EQ:
                match(Tag.EQ);
                return OpCode.if_icmpeq;
            case Tag.NE:
                match(Tag.NE);
                return OpCode.if_icmpne;
            case '>':
                match('>');
                return OpCode.if_icmpgt;
            case '<':
                match('<');
                return OpCode.if_icmplt;
            default:
                error("Error in grammar (relop)");
                return null;
        }
    }

    private void expr() {
        switch (look.tag) {
            case '+':
                match('+');
                if (look.tag == '[') {
                    match('[');
                    exprlist(OpCode.iadd);
                    match(']');
                } else {
                    expr();
                    expr();
                    code.emit(OpCode.iadd);
                }
                break;
            case '-':
                match('-');
                expr();
                expr();
                code.emit(OpCode.isub);
                break;
            case '*':
                match('*');
                if (look.tag == '[') {
                    match('[');
                    exprlist(OpCode.imul);
                    match(']');
                } else {
                    expr();
                    expr();
                    code.emit(OpCode.imul);
                }
                break;
            case '/':
                match('/');
                expr();
                expr();
                code.emit(OpCode.idiv);
                break;
            case Tag.NUM:
                code.emit(OpCode.ldc, ((NumberTok) look).value);
                match(Tag.NUM);
                break;
            case Tag.ID:
                int id_addr = st.lookupAddress(((Word) look).lexeme);
                if (id_addr == -1)
                    error("Undefined variable " + ((Word) look).lexeme);
                code.emit(OpCode.iload, id_addr);
                match(Tag.ID);
                break;
            default:
                error("Error in grammar (expr)");
        }
    }

    // Customized exprlist to handle n-ary operations or printing
    // Usage:
    // print [ exprlist ] -> exprlist(OpCode.invokestatic) (assuming 1 for print)
    // + [ exprlist ] -> exprlist(OpCode.iadd)
    // The grammar says <exprlist> ::= <expr> <exprlistp>
    private void exprlist(OpCode op) {
        expr();
        if (op == OpCode.invokestatic) {
            code.emit(OpCode.invokestatic, 1); // print
        }
        exprlistp(op);
    }

    private void exprlistp(OpCode op) {
        if (look.tag == ',') {
            match(',');
            expr();
            if (op == OpCode.invokestatic) {
                code.emit(OpCode.invokestatic, 1); // print
            } else {
                code.emit(op);
            }
            exprlistp(op);
        }
    }

    public static void main(String[] args) {
        Lexer lex = new Lexer();
        String path = "logic_test.lft"; // Default file
        if (args.length > 0)
            path = args[0];
        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            Translator translator = new Translator(lex, br);
            translator.prog();
            System.out.println("Input OK, Output.j generated");
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
