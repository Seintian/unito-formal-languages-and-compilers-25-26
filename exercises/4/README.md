# Exercise 4: Bytecode Generation

## Overview
This directory is reserved for the **Translator** implementation which generates **Jasmin Assembly** (`.j`) code for the JVM.
Currently, this directory does not contain implementation code.

## Objective
Implement a syntax-directed translation scheme to convert Language P source code into executable bytecode.

### Architecture
The expected components are:
*   **Translator**: Extends the Parser to emit code.
*   **CodeGenerator**: Helper class to buffer and format JVM instructions.
*   **SymbolTable**: Manages memory addresses for variables.
*   **OpCode / Instruction**: Classes to model JVM opcodes.

## Usage Guide (Future)
Once implemented:
1.  **Compile**: `javac Translator.java`
2.  **Translate**: `java Translator input.lft` -> Generates `Output.j`
3.  **Assemble**: `java -jar jasmin.jar Output.j` -> Generates `Output.class`
4.  **Run**: `java Output`
