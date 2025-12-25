# Exercise 2: Lexical Analysis

## Overview
This directory contains the implementation of a **Lexical Analyzer (Lexer)**. The implementation is progressive, adding features in each sub-exercise.

## Theory: Lexical Analysis
Lexical analysis is the first phase of a compiler. Its goal is to translate the stream of input characters into a stream of meaningful **tokens**.

### Tokens, Patterns, and Lexemes
*   **Token**: A pair `(tag, attribute)`.
    *   **Tag** (Type): An integer constant representing the category (e.g., `NUM`, `ID`, `IF`).
    *   **Attribute** (Value): Optional semantic value (e.g., the actual number `42`, or the string `"count"`).
*   **Pattern**: A rule describing the set of strings that form a token (usually defined by **Regular Expressions**).
*   **Lexeme**: The actual sequence of characters in the source code matching the pattern (e.g., the text `while` matches the pattern for the `WHILE` token).

### Regular Expressions (RE)
The lexer recognizes patterns defined by REs.
*   **Identifiers**: `[a-zA-Z_][a-zA-Z0-9_]*` (Start with letter/underscore, followed by alphanumerics).
*   **Numbers**: `[0-9]+` (One or more digits).
*   **Whitespace**: `[ \t\n\r]+` (Usually skipped).

### Implementation Strategy
The lexer acts as a DFA simulator.
1.  **Peeks** at the next character.
2.  **Transitions** states based on the input.
3.  **Returns** a Token when a complete lexeme is recognized (or errors if invalid).

## Components

### [Exercise 2.1: Basic Lexer](2.1/)
**Location**: `2.1/`
- **File**: `Lexer.java`
- **Description**: Basic scanner that recognizes:
  - **Operators**: `+`, `-`, `*`, `/`, `<`, `>`, `<=`, `>=`, `==`, `!=`, `&&`, `||`, `!`.
  - **Delimiters**: `;`, `,`, `(`, `)`, `{`, `}`, `[`, `]`.
  - **Keywords**: `print`, `while`, `do`, `conditional`, `case`, `break`, `default`, `user`.
  - **Identifiers**: Simple alphanumeric strings.
  - **Numbers**: Integer constants.

### [Exercise 2.2: Enhanced Identifiers](2.2/)
**Location**: `2.2/`
- **File**: `Lexer.java` (extends 2.1)
- **Feature**: Updates identifier recognition to support underscores (`_`).
- **Logic**: Implements the rule that identifiers cannot consist *only* of underscores.

### [Exercise 2.3: Comment Handling](2.3/)
**Location**: `2.3/`
- **File**: `Lexer.java` (extends 2.2)
- **Feature**: Adds support for skipping comments.
  - **Single-line**: `// ...`
  - **Multi-line**: `/* ... */`
  - **Error Handling**: Detects unclosed multi-line comments.

## Project Structure
Each subfolder contains the necessary support classes:
- `Tag.java`: Token type constants.
- `Token.java`: Base token class.
- `Word.java`: Identifiers and keyowrds.
- `NumberTok.java`: Numeric tokens.

## Usage

1. **Navigate** to the desired version (e.g., `2.3` for the full feature set):
   ```bash
   cd 2.3
   ```

2. **Compile**:
   ```bash
   javac Lexer.java
   ```

3. **Run**:
   Ensure an `input.lft` file is present in the directory.
   ```bash
   java Lexer
   ```
