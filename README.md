# Formal Languages and Compilers 2025-2026

This repository contains the laboratory exercises for the **Formal Languages and Compilers** course (University of Turin, 2025-2026). The project progresses from implementing basic Finite Automata to building a complete Syntax-Directed Translator for a custom programming language ("Language P").

## Project Structure

The repository is organized by exercise number, each building upon the previous ones.

### [Exercise 1: Finite Automata](exercises/1/README.md)
Implementation of Deterministic Finite Automata (DFA) in Java.
- **1.0**: Recognition of strings with three consecutive zeros.
- **1.1**: Recognition of valid identifiers.
- **1.2**: Recognition of C-style multi-line comments.

### [Exercise 2: Lexical Analysis](exercises/2/README.md)
Development of a **Lexer** to tokenize source code.
- **2.1**: Basic token recognition (keywords, operators, delimiters).
- **2.2**: Enhanced identifier rules (handling underscores).
- **2.3**: Handling and skipping comments.

### [Exercise 3: Syntax Analysis](exercises/3/README.md)
Implementation of a **Recursive Descent Parser**.
- **3.1**: Parser for "Language P" (LL(1) Grammar).
- **3.2**: **Enhanced Error Handling** (Detailed lexical and syntax error reporting).

### [Exercise 4: Code Generation](exercises/4/README.md)
A **Syntax-Directed Translator** that compiles "Language P" into **Jasmin Bytecode** (`.j`).
- **4.0**: Theoretical background and support classes.
- **4.1**: Core Translator implementation (Expressions, Control Flow).
- **4.2**: Boolean Logic extensions (`&&`, `||` with short-circuit evaluation).
- **Output**: Generates `.j` files that can be assembled into standard JVM `.class` files.

## Getting Started

### Prerequisites
- **Java JDK** (8 or higher)
- **Jasmin Assembler** (usually provided as `jasmin.jar` or similar for Ex 4)
- **Make** (optional, for using provided Makefiles)

### Usage
Each exercise directory contains its own `README.md` with specific compilation and execution instructions. generally:

1.  Navigate to the specific exercise directory (e.g., `exercises/4/4.1`).
2.  Compile the Java files:
    ```bash
    javac *.java
    ```
    *(Note: Some exercises rely on support classes in parent directories, e.g., `javac -cp ".;../4.0" Translator.java`)*
3.  Run the main class:
    ```bash
    java Translator
    ```

## Author
*Student Implementation for UniTo Formal Languages and Compilers Course.*
