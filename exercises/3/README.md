# Exercise 3: Syntax Analysis

## Overview
This section covers the implementation of syntax analysis (parsing) for the formal languages course. The exercises involve designing and implementing parsers for specified grammars.

## Theory: Syntax Analysis

Syntax analysis checks if the stream of tokens forms a valid structure defined by a **Context-Free Grammar (CFG)**.

### Context-Free Grammar (CFG)
A CFG is defined as a 4-tuple $G = (N, T, P, S)$ where:
*   **$N$**: Finite set of **Non-terminal** symbols (represent syntactic variables).
*   **$T$**: Finite set of **Terminal** symbols (tokens produced by the Lexer).
*   **$P$**: Finite set of **Productions** rules of the form $A \rightarrow \alpha$, where $A \in N$ and $\alpha \in (N \cup T)^*$.
*   **$S$**: The **Start symbol** ($S \in N$).

### Predictive Parsing (LL(1))
The recursive descent parser implemented here is a Top-Down parser for **LL(1)** grammars:
*   **L**: Scans input **L**eft-to-right.
*   **L**: Constructs a **L**eftmost derivation.
*   **1**: Uses **1** token of lookahead to decide parsing action.

#### Requirements
To be parsable by Recursive Descent, a grammar must be:
1.  **Deterministic**: For any non-terminal $A$ and lookahead $a$, there is at most one production $A \rightarrow \alpha$ that can derive a string starting with $a$.
2.  **Left-Recursion Free**: No production of the form $A \rightarrow A\alpha$.
3.  **Left-Factored**: No two productions for the same non-terminal share a common prefix (e.g., $A \rightarrow \alpha \beta | \alpha \gamma$).

## Content

### [Exercise 3.1: Recursive Descent Parser](3.1/)
Implementation of a recursive descent parser for the programming language **P**.
- **Location**: `3.1/`
- **Goal**: Validate programs using an LL(1) grammar.
- **Components**: Uses the Lexer from Section 2 (located in `3.0/`).
- **Status**: Basic functional parser without advanced error reporting.

### [Exercise 3.2: Error Handling Improvements](3.2/)
Enhanced version of the parser/lexer with robust error reporting.
- **Location**: `3.2/`
- **Goal**: Provide user-friendly error messages (e.g., `Error near line 10: expected ']', found ')'`).
- **Features**: 
    - Automated test runner (`input.lft`, `synt_error.lft`, `lex_error.lft`).
    - Graceful handling of lexical and syntax errors.

## Structure

- **`3.0/`**: Shared resources (Lexer, Tokens) reused across exercises.
- **`3.1/`**: Implementation of the Parser for Language P.
- **`3.2/`**: Improved Parser with **robust error handling** (Line numbers, specific error messages).
