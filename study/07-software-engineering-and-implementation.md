# Software Engineering & Implementation — Deep Dive

This document covers the repository's architecture, Java idioms, build and test workflows, and implementation patterns used across exercises.

_File: repo root `README.md` — shared code: `exercises/common/lex`, `exercises/common/backend`_

---

## Enhanced study notes

Learning objectives:

- Identify the role of each directory under `exercises/` and where shared utilities live.
- Explain why hand-coded parsers/lexers are pedagogically valuable versus generator-based tooling.
- Describe the typical build pipeline (javac → .j via translator → Jasmin assembler → .class).

Quick exercises:

1. Run the Makefile in an exercise folder (or `javac` commands) and verify the produced files.  
2. Refactor a small helper (e.g., centralize keyword lookup) and run example inputs to validate behavior.  
3. Add a short README note explaining how to assemble a `.j` file with Jasmin for a classmate.

References and pointers:

- `README.md` at repo root, `Makefile` entries in exercise folders, `CodeGenerator.java` for `.j` production

Back to index: [STUDY_BRIEF.md](../STUDY_BRIEF.md)

## Project architecture and modularity

- Top-level organization: `exercises/` contains per-exercise code; `exercises/common/lex` and `exercises/common/backend` provide shared utilities (lexer, token classes, codegen).
- Separation of concerns: lexical analysis, parsing/SDT, and backend code generation are implemented in separate modules to ease study and incremental development.

## Java idioms and patterns used

- Enums for token tags and opcodes (`Tag.java`, `OpCode.java`), improving readability and preventing magic numbers.
- Inheritance for tokens: `Token` base class with `Word` and `NumberTok` subclasses to carry lexeme or numeric attributes.
- Use of `BufferedReader` and stream I/O for file reading and output writing.
- Collections: `HashMap` for symbol tables, `LinkedList` (or `ArrayList`) for instruction lists.
- Error handling: checked exceptions for I/O; parser and lexer report diagnostics explicitly.

## Build & workflow

- Compilation: `javac` for Java source files; some exercises include `Makefile` targets to simplify compilation.
- Translation pipeline: translator emits `.j` Jasmin files; users assemble them with Jasmin to obtain `.class` files runnable on the JVM.
- Testing: sample input files (`input.lft`) are used to feed the lexer/parser and verify produced output; exercises guide expected outputs.

## Practical engineering notes

- Hand-coded parsers and lexers are pedagogical: they reveal internal mechanics without hiding behavior behind generator tools.
- Keep methods focused: parser methods implement single nonterminals; backend methods handle emission and label bookkeeping.
- Maintain small helper functions: `readch()`, `move()`, `match()`, `emit()` reduce repeated patterns.

## Recommended tasks for codebase familiarity

1. Run the sample Makefile in an exercise (`make` or `javac` commands) to build and run translator outputs.
2. Read `exercises/common/backend/CodeGenerator.java` and step through `emit` and `emitLabel` to understand how textual `.j` lines are produced.
3. Refactor small helper utilities (for example, centralize keyword table handling) and run existing examples to verify behavior.

---

_File: repo root `README.md` — shared code: `exercises/common/lex`, `exercises/common/backend`_
