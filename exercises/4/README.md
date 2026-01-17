# Exercise 4: Syntax-Directed Translation (Bytecode Generation)

## Overview
This directory contains the **Translator** implementation for "Language P". The translator parses source code and generates **Jasmin Assembly** (`.j`) code, which can be compiled into JVM bytecode.

## Content

### [Exercise 4.0: Theory and Support](4.0/)
- **Documentation**: Detailed explanation of the Language P grammar, usage of the Symbol Table, and the code generation strategy.
- **Support Classes**: Base classes used by the translator (reused symbols, opcodes).

### [Exercise 4.1: The Translator](4.1/)
- **Implementation**: The core `Translator.java` class.
- **Features**: 
  - Translates arithmetic expressions (`+`, `-`, `*`, `/`) to postfix instructions.
  - Handles variable assignments (`istore`).
  - Implements control flow: `while` loops and `conditional` statements using labels and jumps.
  - Supports standard I/O via `print` and `read`.

### [Exercise 4.2: Boolean Logic Extensions](4.2/)
- **Extension**: Adds support for boolean logic operators `&&` (AND) and `||` (OR).
- **Features**: 
  - **Short-Circuit Evaluation**: Using control flow labels to skip unnecessary evaluations.
  - **Prefix Notation**: `&& <bool1> <bool2>` and `|| <bool1> <bool2>`.

### Implementation Notes
- **Control Flow**: `while` loops and `conditional` statements utilize local labels (`after_while`, `after_cond`) to ensure execution continues to the immediate next statement upon completion or `break`.
- **Break Statement**: The `break` command is supported within `conditional` cases to exit the conditional block.

## Usage Guide

To run the full translator (e.g., from Exercise 4.1):

1.  **Compile**:
    ```bash
    cd 4.1
    javac -cp ".;../4.0" Translator.java
    ```
2.  **Run**:
    ```bash
    java -cp ".;../4.0" Translator
    ```
    *(This typically reads from `prefix_test.lft` and generates `Output.j`)*

3.  **Assemble and Run Output** (Requires Jasmin):
    ```bash
    java -jar jasmin.jar Output.j
    java Output
    ```
