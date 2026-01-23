# Lexical Analysis (Scanning) — Deep Dive

This document covers lexical analysis theory and maps it to the repository's implementation (`exercises/common/lex`). It explains token classes, lexer DFA behavior, longest-match, comment handling, and error reporting

_File: `exercises/common/lex/Lexer.java`, `exercises/common/lex/Token.java`, `exercises/common/lex/Word.java`_

---

## Enhanced study notes

Learning objectives:

- Describe longest-match and keyword/identifier differentiation succinctly.
- Explain how multi-character operators are implemented with lookahead.
- Identify where the lexer tracks line numbers and how errors are reported.

Quick exercises:

1. Add a new keyword (`repeat`) to the keyword table and verify token output.  
2. Feed an unterminated `/*` to `Lexer.lexical_scan()` and capture the diagnostic; propose a small fix.  
3. Write test inputs that exercise each multi-char operator (`==`, `!=`, `:=`) and log token tags.

References and pointers:

- `exercises/common/lex/Lexer.java`, `Token.java`, `Word.java`  
- Example inputs: `ex2/part1/input.lft`

Back to index: [STUDY_BRIEF.md](../STUDY_BRIEF.md)

## Theory — What lexical analysis does

- Lexical analysis (scanning) converts a raw input character stream into a stream of tokens (terminal symbols) used by the parser.
- Tokens consist of a tag (token type) and, optionally, an attribute (lexeme string, numeric value).
- Lexing is a regular-language task: token classes are describable by regular expressions and can be recognized by finite automata (NFA → DFA).
- Key lexer responsibilities:
  - Remove insignificant whitespace and comments.
  - Recognize identifiers, keywords, literals (numbers, strings), operators, and punctuation.
  - Produce a longest-match token for ambiguous prefixes (e.g., `==` vs `=`).
  - Attach semantic attributes (e.g., numeric value for `NUM`, string for `ID`).

## Token model and classes (repo mapping)

- Token abstraction in repo:
  - `Token` (base class) — generic token representation.
  - `Word` — identifiers and keywords (stores lexeme, tag).
  - `NumberTok` or `Num` — numeric literal token with parsed integer value.
  - `Tag` — constants enumerating token numeric codes (e.g., `NUM=256`, `ID=257`) and keyword tags.
- Why separate `Word` and `Token`?
  - `Word` carries the lexeme string needed to differentiate identifiers from keywords and to populate the symbol table.
  - `NumberTok` carries the numeric attribute for code generation or semantic checks.

## DFA behavior and implementation patterns

- A lexer implements DFA-like scanning. In hand-coded lexers this appears as a linear loop reading characters with `peek`/`readch`, branch logic, and accumulation buffers.
- Key implementation techniques found in `Lexer.java`:
  - `peek` character variable: current lookahead used to decide transitions.
  - `readch()` function: consumes the next character from the input (BufferedReader) and updates line counters.
  - `lexical_scan()` main loop: skips whitespace, handles comments, and matches tokens.
  - For identifiers/numbers: accumulate characters until a non-matching char is found, then perform semantic checks (keyword lookup or integer parse).
  - For multi-character operators: perform conditional `readch()` to detect `==`, `<=`, `>=`, `!=`, `:=` and choose the token accordingly.

## Longest-match and keyword vs identifier

- Longest-match: when multiple token patterns share a prefix (e.g., `=` vs `==`), the lexer continues to read characters as long as they fit any token pattern, then emits the longest valid token.
- Keyword vs identifier: the lexer often collects an identifier lexeme, then checks a keyword table (map of strings to `Word` tokens). If found, it returns the keyword `Word` (with specific tag); otherwise, it returns an identifier token and may insert it into the symbol table.

## Comments, string literals, and error handling

- Single-line comments: consume until newline and ignore the sequence.
- Multi-line (block) comments: scan until `*/`. Implementation must handle nested `/*` if the language supports it (most don't) or detect EOF and report unterminated-comment errors.
- Error states: encountering an invalid character sequence or EOF inside a block comment triggers a lexical error. The lexer reports diagnostics and may throw an exception or return a special error token.

## Performance and determinism

- Hand-coded lexers in the repository are deterministic and operate in linear time relative to input length.
- For grammar-driven or generated lexers, regex → NFA → DFA transformation is automated; here the DFA behavior is implemented manually in `Lexer.java` for teaching clarity.

## Concrete repo pointers

- `exercises/common/lex/Lexer.java` — main scanner implementation: `lexical_scan()`, `peek`, `readch`, keyword recognition, multi-char operator handling, comment scanning, lexical error messages.
- `exercises/common/lex/Token.java` — base token class.
- `exercises/common/lex/Word.java` — identifier / keyword token class.
- `exercises/common/lex/NumberTok.java` — numeric token class (if present; otherwise `Token` holds numeric attribute).
- `exercises/common/lex/Tag.java` — token tag constants.

## Recommended study exercises (lexer-focused)

1. Trace `Lexer.lexical_scan()` on a sample input containing identifiers, keywords, `==`, `<=`, and block comments; annotate the emitted tokens and the `peek` progression.
2. Introduce `/*` without a closing `*/` and observe the lexer's error handling.
3. Modify the code that distinguishes keywords from identifiers to add a new keyword (e.g., `repeat`) and test the token stream.

---

_File: `exercises/common/lex/Lexer.java`, `exercises/common/lex/Token.java`, `exercises/common/lex/Word.java`_
