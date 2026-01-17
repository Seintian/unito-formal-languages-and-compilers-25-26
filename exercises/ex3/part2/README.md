# Error Handling Improvements (Exercise 3.2)

This directory contains an improved version of the Lexer and Parser, specifically designed to provide robust and informative error messages for both lexical and syntax analysis.

## Theory: Lexical vs. Syntax Errors

Understanding where errors occur in the compilation process is crucial for generating helpful feedback.

### Lexical Errors
**Lexical analysis** (scanning) is the first phase of a compiler. It reads the source code character by character and groups them into **tokens** (meaningful units like keywords, identifiers, numbers, operators).

-   **What goes wrong:** The lexer encounters a character or sequence that does not match any valid token pattern definition.
-   **Example:** In our language, the `@` character is not used. If the source code contains `print [ @ ]`, the `@` is a lexical error.
-   **Handling:** The lexer should report the invalid character and its line number immediately.

### Syntax Errors
**Syntax analysis** (parsing) is the second phase. It takes the stream of tokens produced by the lexer and checks if they form a valid structure according to the language's grammar rules (Context-Free Grammar).

-   **What goes wrong:** The tokens themselves are valid, but their order violates the grammar.
-   **Example:** `print [ 10 + ];`
    -   `print`, `[`, `10`, `+`, `]` are all valid tokens.
    -   However, the grammar for an expression expects another term after `+`, not a closing bracket `]`.
-   **Handling:** The parser should report not just "syntax error," but **what token it expected** versus **what token it found**.

## Implementation Details

We introduced several enhancements to the base implementation to achieve this.

### 1. Lexer Improvements (`Lexer.java`)
-   **Standardized Error Reporting:** Introduced a `private void error(String msg)` method that consistently formats errors as `(Line): Message`.
-   **Specific Feedback:** Instead of a generic "Erroneous character" message, the lexer now reports exactly which character or constructed identifier caused the issue (e.g., `Erroneous character after = : %`).
-   **Line Tracking:** Ensures the current line number is included in every error message.

### 2. Parser Improvements (`Parser.java`)
-   **Descriptive `match()`**: The `match(int t)` method was rewritten. If the current token (`look.tag`) does not match the expected token (`t`), it throws an error detailing:
    -   **Expected:** The human-readable name of the token expected (e.g., `number`, `identifier`, `]`).
    -   **Found:** The description and value of the token actually found.
-   **Tag Descriptions:** A helper method `tagDescription(int tag)` maps integer tag codes (like `256`) to readable strings (like `number`), making error messages much friendlier than `expected <256>, found <43>`.
-   **Graceful Failure:** The parser checks for `null` tokens returned by the Lexer (indicating a lexical error) and halts execution with a clear message, preventing `NullPointerException` crashes.

### 3. Automated Testing
The `Parser` class now includes a built-in test runner.
-   **State Reset:** Between tests, the `Lexer`'s static state (`line`, `advance`) is reset to ensure isolation.
-   **Test Suite:** When run without arguments, the `main` method automatically executes three scenarios:
    1.  `input.lft`: A valid input file.
    2.  `synt_error.lft`: Contains syntax errors to verify detailed reporting.
    3.  `lex_error.lft`: Contains lexical errors to verify character validation.

## Usage

To compile and run the automated tests using Make:

```bash
make run
```

Alternatively, you can compile and run manually:

```bash
javac *.java
java Parser
```

To run the parser on a specific file:

```bash
java Parser <path_to_file>
```
