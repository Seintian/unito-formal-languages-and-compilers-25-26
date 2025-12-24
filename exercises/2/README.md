# Lexer Implementation (Exercises 2.x)

This directory contains the implementation of a Lexer in Java, incrementally developed through Exercises 2.1, 2.2, and 2.3.

## Structure
- **2.0/**: Core token definitions (`Token`, `Tag`, `Word`, `NumberTok`). Shared by all exercises.
- **2.1/**: Basic Lexer implementation.
- **2.2/**: Extended Lexer with underscore identifiers support.
- **2.3/**: Extended Lexer with Comment handling support.

## Token Definitions (2.0)
The tokens are defined in `Tag.java` with constant integer values (e.g., `NUM=256`, `ID=257`).
- **Token Class**: Base class for single-character tokens (e.g., `+`, `-`, `;`).
- **Word Class**: For keywords (e.g., `print`, `while`) and Identifiers.
- **NumberTok Class**: For integer literals.

## Exercise 2.1: Basic Lexer
A simple lexical analyzer that recognizes:
- **Arithmetic/Logic Operators**: `+`, `-`, `*`, `/`, `<`, `>`, `<=`, `>=`, `==`, `<>`, `&&`, `||`, `!`.
- **Delimiters**: `;`, `,`, `(`, `)`, `{`, `}`, `[`, `]`.
- **Keywords**: `print`, `while`, `do`, `conditional`, `case`, `break`, `default`, `user`.
- **Identifiers**: Alphanumeric strings starting with a letter.
- **Numbers**: Unsigned integers.

## Exercise 2.2: Identifiers with Underscores
Extends the identifier recognition logic to match the DFA from Exercise 1.1.
- **Rules**:
    - Identifiers can contain digits, letters, and `_`.
    - Can start with a letter or `_`.
    - **Exception**: Strings composed *only* of underscores (e.g., `___`) are invalid.
    - Cannot start with a digit (handled separately as numbers).

## Exercise 2.3: Comments
Extends the `lexical_scan` method to handle C-style comments. Comments are ignored and produce no tokens.
- **Single-line**: `// ...` (Ignored until end of line).
- **Multi-line**: `/* ... */` (Ignored until closing `*/`).
- **Edge Cases**:
    - `*/` appearing outside a comment is treated as two tokens: `MULT` (`*`) and `DIV` (`/`).
    - Unclosed `/*` at the end of file results in an error: `Error: Unclosed comment`.

## Usage/Execution

### Prerequisites
Compile the shared `2.0` classes first or include them in the classpath.

### Running Exercise 2.3 (Most Complete)
Navigate to `exercises/2/2.3/` and run:

```bash
# Using Make (if available)
make

# Manual compilation and run
javac ../2.0/*.java Lexer.java
java -cp ".;../2.0" Lexer
```

The output will display the `Scan: <Tag, Value>` trace for the tokens in `input.lft` or any error messages.
