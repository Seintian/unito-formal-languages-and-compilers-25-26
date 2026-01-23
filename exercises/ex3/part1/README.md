# Exercise 3.1: Recursive Descent Parser for Language P

This directory contains the implementation of a recursive descent parser for the simple programming language **P**, as described in Exercise 3.1 (Section 3.2 of the project brief).

## Overview

The parser validates programs written in language **P** against its grammar. It uses a **recursive descent** strategy, which requires the grammar to be **LL(1)**. The original grammar has been transformed to remove left recursion and common prefixes where necessary.

### Language Highlights

- **Program Structure**: A list of statements terminated by `EOF`.
- **Statements**: `print`, assignments (`:=`), `while`, `conditional`, and blocks `{ ... }`.
- **Expressions**: Arithmetic and relational operators use **prefix notation** (e.g., `+ 1 2` instead of `1 + 2`).

## Grammars

### 1. Original Grammar (from Project Brief)

This is the grammar as initially defined in the exercise requirements. It is **not LL(1)** due to common prefixes in `stat` and `expr`.

```text
    <prog> ::= <statlist> EOF
<statlist> ::= <stat> <statlistp>
<statlistp>::= ; <stat> <statlistp> | ε
    <stat> ::= print [ <exprlist> ]
             | ID := <expr>
             | ID := user
             | while ( <bexpr> ) do <stat>
             | conditional [ <caselist> ] default <stat>
             | { <statlist> }
<caselist> ::= <caseitem> <caselistp>
<caselistp>::= <caseitem> <caselistp> | ε
<caseitem> ::= case ( <bexpr> ) do <stat> break
             | case ( <bexpr> ) do <stat>
   <bexpr> ::= <relop> <expr> <expr>
    <expr> ::= + <expr> <expr> | - <expr> <expr>
             | * <expr> <expr> | / <expr> <expr>
             | +[ <exprlist> ] | *[ <exprlist> ]
             | NUM | ID
<exprlist> ::= <expr> <exprlistp>
<exprlistp>::= , <expr> <exprlistp> | ε
   <relop> ::= >= | <= | == | > | < | !=
```

### 2. Transformed LL(1) Grammar (Implemented)

To support recursive descent parsing, the grammar was transformed to resolve lookahead conflicts.

#### Key Transformations

1. **`stat`**: The conflict between `ID := <expr>` and `ID := user` is resolved by checking the token after `ID :=`.
2. **`expr`**: The conflict between binary operators (e.g., `+`) and list operators (e.g., `+[`) is resolved by factoring out the operator and checking for `[`.
3. **`caseitem`**: Common prefix `case ( <bexpr> ) do <stat>` is factored out; the parser checks for an optional `break`.

```text
    <prog> ::= <statlist> EOF
<statlist> ::= <stat> <statlistp>
<statlistp>::= ; <stat> <statlistp> | ε
    <stat> ::= print [ <exprlist> ]
             | ID := <assign_tail>
             | while ( <bexpr> ) do <stat>
             | conditional [ <caselist> ] default <stat>
             | { <statlist> }
<assign_tail>::= <expr> | user   (Resolved by checking for 'user' token)

<caselist> ::= <caseitem> <caselistp>
<caselistp>::= <caseitem> <caselistp> | ε
<caseitem> ::= case ( <bexpr> ) do <stat> <break_opt>
<break_opt>::= break | ε

   <bexpr> ::= <relop> <expr> <expr>
    <expr> ::= + <plus_tail>
             | - <expr> <expr>
             | * <mult_tail>
             | / <expr> <expr>
             | NUM | ID
<plus_tail>::= <expr> <expr> | [ <exprlist> ]
<mult_tail>::= <expr> <expr> | [ <exprlist> ]

<exprlist> ::= <expr> <exprlistp>
<exprlistp>::= , <expr> <exprlistp> | ε
   <relop> ::= >= | <= | == | > | < | !=
```

## Project Structure

- **`Parser.java`**: The main parser implementation containing methods for each non-terminal in the grammar (`start`, `stat`, `expr`, etc.).
- **`../3.0/`**: Contains shared components used by the parser:
  - `Lexer.java`: The lexical analyzer.
  - `Token.java`, `Tag.java`, `Word.java`, `NumberTok.java`: Token definitions.

## Usage

### Running with Make (Recommended)

A `Makefile` is provided to compile and run the parser easily.

```bash
# Compile and run with the default input (input.lft)
make run
```

### Manual Compilation and Execution

```bash
# compile shared classes
javac ../3.0/*.java

# compile parser
javac Parser.java

# run (Windows/Linux separator may vary, usage assumes ; for Windows)
java -cp ".;../3.0" Parser
```

## Testing

The project includes an `input.lft` file for validation.

- **Valid Output**: `Input OK`
- **Invalid Output**: `Exception in thread "main" java.lang.Error: near line X: syntax error`
