# Arithmetic Expression Parser (Example 3.1)

This directory contains the implementation of the **Recursive Descent Parser** for simple arithmetic expressions, as described in Section 3.1 of the Project Brief (Listing 7).

## Overview
This parser recognizes arithmetic expressions involving addition, subtraction, multiplication, and division of non-negative integers. It serves as an introductory example to recursive descent parsing before the more complex Language P (Exercise 3.1/3.2).

## Grammar
The parser implements the following **LL(1)** grammar:

```ebnf
<start> ::= <expr> EOF
<expr>  ::= <term> <exprp>
<exprp> ::= + <term> <exprp>
          | - <term> <exprp>
          | epsilon
<term>  ::= <fact> <termp>
<termp> ::= * <fact> <termp>
          | / <fact> <termp>
          | epsilon
<fact>  ::= ( <expr> )
          | NUM
```

## Usage

### Compilation and Execution
Navigate to this directory and use the `make` command:

```sh
# Run with default input (input.lft)
make run

# Run with custom input file
make run ARGS="path/to/my_input.lft"
```

### Clean
Error:
```sh
make clean
```
