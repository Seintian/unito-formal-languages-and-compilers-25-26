# Formal Languages and Compilers - Exercises

This repository contains exercises for the "Formal Languages and Compilers" course (2025-2026), refactored for modularity and clarity.

## Project Structure

The project is organized into modular packages under the `exercises` directory:

- **`exercises/common`**: Shared library containing re-usable components.
  - `lex`: Lexical analysis components (`Lexer`, `Token`, `Tag`, `Word`, `NumberTok`).
  - `backend`: Code generation components (`CodeGenerator`, `SymbolTable`, `Instruction`, `OpCode`).
- **`exercises/ex1`**: DFA Implementations (Exercise 1).
  - `part0`: ThreeZeros (Strings with "000").
  - `part1`: Identifiers validation.
  - `part2`: Comment validation.
- **`exercises/ex2`**: Lexical Analysis (Exercise 2).
  - Uses the common `Lexer` to tokenize inputs.
- **`exercises/ex3`**: Syntax Analysis (Exercise 3).
  - Recursive Descent Parser implementation.
  - `part1`: Basic Parser.
  - `part2`: Parser with error recovery.
- **`exercises/ex4`**: Code Generation (Exercise 4).
  - Translates source code to **Jasmin Assembly** (`.j`).
  - `part0`: Simple Translator.
  - `part1`: Full Translator.
  - `part2`: Translator with Logic Operators.

## How to Run

### Prerequisites

- Java Development Kit (JDK) installed.
- `make` (optional, for using Makefiles).

### Compilation and Execution

All code is packaged. It is recommended to run commands from the **project root**.

#### Using Makefiles

Navigate to the specific exercise directory and run `make`.

```sh
cd exercises/ex2/part1
make run
```

#### Manual Execution

To compile and run a specific exercise (e.g., Exercise 2 Part 1):

1. **Compile**:

   ```sh
   javac -sourcepath . exercises/ex2/part1/Main.java
   ```

2. **Run**:

   ```sh
   java exercises.ex2.part1.Main [input_file]
   ```

To run the Translator (Exercise 4):

```sh
javac -sourcepath . exercises/ex4/part1/Translator.java
java exercises.ex4.part1.Translator exercises/ex4/part1/prefix_test.lft
```

This will generate an `Output.j` file. You can compile it using Jasmin:

```sh
java -jar lib/jasmin.jar Output.j
java Output
```

## Documentation

- [GRAMMAR.md](GRAMMAR.md): Formal definition of the language grammar.
- Javadoc verification: All public classes are documented.

## Attribution / Code Origin

This project consists of code provided by the course brief and code implemented by the **students** as part of the exercises.

| Component | Brief Listing | Code Path | Origin |
| :--- | :--- | :--- | :--- |
| **DFA: ThreeZeros** | Listing 1 | `exercises/ex1/part0/ThreeZeros.java` | **Provided** |
| **DFA: Identifiers** | - | `exercises/ex1/part1/Identifiers.java` | **Team Implemented** (Ex 1.1) |
| **DFA: Comments** | - | `exercises/ex1/part2/Comments.java` | **Team Implemented** (Ex 1.2) |
| **Lexer Base** | Listings 2-6 | `exercises/common/lex/*.java` | **Provided** |
| **Lexer Extensions** | - | `exercises/ex2/...` | **Team Implemented** (Ex 2.1-2.3) |
| **Parser: Arithmetic** | Listing 7 | `exercises/ex3/part0/Parser.java` | **Provided** |
| **Parser: Lang P** | - | `exercises/ex3/part1/Parser.java` | **Team Implemented** (Ex 3.1) |
| **Parser: Errors** | - | `exercises/ex3/part2/Parser.java` | **Team Implemented** (Ex 3.2) |
| **Backend Utils** | Listings 12-15 | `exercises/common/backend/*.java` | **Provided** |
| **Translator: Psimple**| Listing 16 | `exercises/ex4/part0/Simple_translator.java`| **Provided** |
| **Translator: Lang P** | - | `exercises/ex4/part1/Translator.java` | **Team Implemented** (Ex 4.1) |
| **Translator: Logic** | - | `exercises/ex4/part2/Translator.java` | **Team Implemented** (Ex 4.2) |
