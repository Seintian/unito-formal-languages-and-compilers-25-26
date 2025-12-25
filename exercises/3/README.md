# Exercise 3: Syntax Analysis

## Overview
This directory is reserved for the **Recursive Descent Parser** implementation for language **P**.
Currently, this directory does not contain implementation code.

## Objective
Implement a parser that validates programs written in language **P** against its grammar.

### Grammar Summary (Language P)
The parser should handle:
- **Program Structure**: `prog ::= statlist EOF`
- **Statements**: `print`, assignments (`ID := ...`), `while` loops, `conditional` blocks, blocks `{ ... }`.
- **Expressions**: Arithmetic and Boolean expressions in **prefix** notation (e.g., `+ 1 2` instead of `1 + 2`).

## Usage Guide (Future)
Once implemented:
1.  **Compile**: `javac Parser.java`
2.  **Run**: `java Parser input.lft`
