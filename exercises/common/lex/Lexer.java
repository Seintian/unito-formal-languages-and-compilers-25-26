package exercises.common.lex;

import java.io.*;

/**
 * A Lexical Analyzer (Lexer) for the language.
 * <p>
 * This class reads an input stream (via {@link BufferedReader}) and produces a
 * sequence of {@link Token}s.
 * It handles skipping whitespace, tracking line numbers, and recognizing
 * keywords, identifiers, numbers,
 * operators, and comments (both single-line and multi-line).
 * </p>
 */
public class Lexer {
    /**
     * Current line number of the input file.
     * Used for error reporting.
     */
    public static int line = 1;

    /**
     * Current character read from the input file.
     * Initialized to space to prime the scanning loop.
     */
    private char peek = ' ';

    /**
     * Flag to determine if a new character needs to be read from input at the start
     * of {@link #lexical_scan}.
     * If true, {@code readch()} is called; otherwise, the current {@code peek}
     * value is reused.
     */
    public static boolean advance = true;

    /**
     * Reads the next character from the input buffer into {@link #peek}.
     * <p>
     * If an {@link IOException} occurs, {@link #peek} is set to {@code (char) -1}
     * (EOF).
     * </p>
     *
     * @param br The BufferedReader to read from.
     */
    private void readch(BufferedReader br) {
        try {
            peek = (char) br.read();
        } catch (IOException exc) {
            peek = (char) -1;
        }
    }

    /**
     * Reports a lexical error to {@code System.err}.
     *
     * @param msg The error message to display.
     */
    private void error(String msg) {
        System.err.println("(" + line + "): " + msg);
    }

    /**
     * Scans the input to produce the next token.
     * <p>
     * This method skips whitespace and comments, then identifies and returns the
     * next valid token.
     * It handles:
     * <ul>
     * <li>Whitespace (spaces, tabs, newlines)</li>
     * <li>Single-character operators (e.g., +, -, *, ;)</li>
     * <li>Two-character operators (e.g., <=, >=, ==, !=, &&, ||, :=)</li>
     * <li>Comments (// and /* ... *&#47;)</li>
     * <li>Keywords and Identifiers</li>
     * <li>Numeric literals</li>
     * </ul>
     * </p>
     *
     * @param br The BufferedReader serving as the input source.
     * @return The next {@link Token} object, or {@code null} if a lexical error
     *         occurs (though currently some errors allow continuation).
     *         Returns a Token with {@link Tag#EOF} when the end of input is
     *         reached.
     */
    public Token lexical_scan(BufferedReader br) {
        while (peek == ' ' || peek == '\t' || peek == '\n' || peek == '\r' || advance) {
            readch(br);
            if (peek == '\n')
                line++;
            if (advance)
                advance = false;
            if (peek != ' ' && peek != '\t' && peek != '\n' && peek != '\r') {
                break;
            }
        }

        switch (peek) {
            case '+':
                advance = true;
                return Token.plus;
            case '-':
                advance = true;
                return Token.minus;
            case '*':
                advance = true;
                return Token.mult;
            case '/':
                readch(br);
                if (peek == '/') {
                    while (peek != '\n' && peek != (char) -1) {
                        readch(br);
                    }
                    return lexical_scan(br);
                } else if (peek == '*') {
                    char prev = ' ';
                    readch(br);
                    while (true) {
                        if (peek == (char) -1) {
                            error("Unclosed comment");
                            return null;
                        }
                        if (prev == '*' && peek == '/') {
                            break;
                        }
                        prev = peek;
                        readch(br);
                    }
                    peek = ' ';
                    return lexical_scan(br);
                } else {
                    advance = false;
                    return Token.div;
                }
            case ';':
                advance = true;
                return Token.semicolon;
            case ',':
                advance = true;
                return Token.comma;
            case '(':
                advance = true;
                return Token.lpt;
            case ')':
                advance = true;
                return Token.rpt;
            case '{':
                advance = true;
                return Token.lpg;
            case '}':
                advance = true;
                return Token.rpg;
            case '[':
                advance = true;
                return Token.lpq;
            case ']':
                advance = true;
                return Token.rpq;
            case '<':
                readch(br);
                if (peek == '=') {
                    advance = true;
                    return Token.le;
                } else {
                    return Token.lt;
                }
            case '>':
                readch(br);
                if (peek == '=') {
                    advance = true;
                    return Token.ge;
                } else {
                    return Token.gt;
                }
            case '=':
                readch(br);
                if (peek == '=') {
                    advance = true;
                    return Token.eq;
                } else {
                    error("Erroneous character after = : " + peek);
                    return null;
                }
            case '!':
                readch(br);
                if (peek == '=') {
                    advance = true;
                    return Token.ne;
                } else {
                    error("Erroneous character after ! : " + peek);
                    return null;
                }
            case '&':
                readch(br);
                if (peek == '&') {
                    advance = true;
                    return Token.and;
                } else {
                    error("Erroneous character after & : " + peek);
                    return null;
                }
            case '|':
                readch(br);
                if (peek == '|') {
                    advance = true;
                    return Token.or;
                } else {
                    error("Erroneous character after | : " + peek);
                    return null;
                }
            case ':':
                readch(br);
                if (peek == '=') {
                    advance = true;
                    return Token.assign;
                } else {
                    error("Erroneous character after : : " + peek);
                    return null;
                }
            case (char) -1:
                return new Token(Tag.EOF);
            default:
                if (Character.isLetter(peek) || peek == '_') {
                    String s = "";
                    do {
                        s += peek;
                        readch(br);
                    } while (Character.isDigit(peek) || Character.isLetter(peek) || peek == '_');

                    switch (s) {
                        case "print":
                            return Word.t_print;
                        case "while":
                            return Word.t_while;
                        case "do":
                            return Word.t_do;
                        case "conditional":
                            return Word.t_conditional;
                        case "case":
                            return Word.t_case;
                        case "break":
                            return Word.t_break;
                        case "default":
                            return Word.t_default;
                        case "user":
                            return Word.t_user;
                        default:
                            boolean allUnderscores = true;
                            for (int i = 0; i < s.length(); i++) {
                                if (s.charAt(i) != '_') {
                                    allUnderscores = false;
                                    break;
                                }
                            }
                            if (allUnderscores) {
                                error("Invalid identifier: " + s);
                                return null;
                            }
                            return new Word(Tag.ID, s);
                    }
                } else if (Character.isDigit(peek)) {
                    int v = 0;
                    do {
                        v = 10 * v + Character.digit(peek, 10);
                        readch(br);
                    } while (Character.isDigit(peek));
                    return new NumberTok(Tag.NUM, v);
                } else {
                    error("Erroneous character: " + peek);
                    return null;
                }
        }
    }
}
