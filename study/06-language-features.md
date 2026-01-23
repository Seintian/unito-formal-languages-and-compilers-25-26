# Language Features (P & Psimple) — Deep Dive

This document covers language-level constructs (expressions, control flow, I/O) in P / Psimple, their theoretical semantics, and how they are implemented and translated in the repository.

_File: `GRAMMAR.md` — Parser: `ex*/part*/Parser.java` — Backend: `exercises/common/backend`_

---

## Enhanced study notes

Learning objectives:

- Describe prefix vs infix evaluation and where each is parsed in the grammar.
- Explain short-circuit translation for `&&` and `||` and why it requires branching.
- Identify how `break` inside `case` maps to a `goto` to the end label.

Quick exercises:

1. Implement a program using `+[ ... ]` and trace how each operand is evaluated and combined.  
2. Create a short-circuit `&&` example where the right-hand side has a side effect; verify generated code avoids the side effect when appropriate.  
3. Write a `case` containing `break` and inspect emitted labels for correctness.

References and pointers:

- `GRAMMAR.md`, parser files under `ex*/`, backend `CodeGenerator.java`  
- Test inputs: `ex4/part*/` example files (where present)

Back to index: [STUDY_BRIEF.md](../STUDY_BRIEF.md)

## Language summary (what features exist)

- Integer-only arithmetic and expressions (infix and prefix forms).
- N-ary operators: constructs that operate on lists of operands (`+[ ... ]`, `*[ ... ]`).
- Logical operators: `&&`, `||` with short-circuit semantics.
- Control structures: block statements (braces), `while` loops, conditional statements, `case`/`default` constructs, and `break` inside cases.
- Assignment operator: `:=` used to assign evaluated expressions to variables.
- I/O primitives: `user` (input) and `print` mapped to runtime calls.

## Semantics and translation notes

- Expression evaluation follows standard left-to-right or precedence rules depending on whether the expression is infix or prefix; prefix forms have explicit grammar in `GRAMMAR.md`.
- N-ary operator translation: parser emits code that iterates operands, accumulates results (e.g., repeated `iadd`), or uses loop constructs if operand count is dynamic.
- Short-circuit boolean operators: SDT emits branching code so `&&` skips right operand if left is false and `||` returns early if left is true.
- Assignment semantics: evaluate right-hand side to a value on the stack, then `istore` to the symbol table-assigned local index.

## Implementation mapping (where to find behavior)

- Grammar: `GRAMMAR.md` contains productions for expressions (`<expr>`), boolean expressions (`<bexpr>`), and statement forms; follow these to find parser methods.
- Parser: `ex*/part*/Parser.java` implements production methods that call SDT actions to emit code for expressions and control structures.
- Backend: expression emission uses `CodeGenerator.emit` with arithmetic opcodes; `SymbolTable` manages variable addresses for `iload`/`istore`.
- I/O: `print` is typically translated to an `invokestatic` call to a runtime `Output/print` method; `user` maps to a read-call.

## Edge cases and pitfalls

- Division by zero: if the language runtime does not check, this generates a JVM arithmetic exception at runtime; translator may optionally emit checks.
- Deeply nested expressions: stack depth must be computed to ensure `.limit stack` is sufficient.
- `break` semantics in `case`: parser must track the current switch/case context to translate `break` into a `goto` to the end label.
- Type system: language is integer-only so type checks are simpler; adding other types requires substantial SDT changes.

## Recommended exercises

1. Write a small program using `+[1, 2, 3, 4]` (or equivalent) and trace emitted code and final result.
2. Implement a short-circuit `&&` example where right operand has side effects; verify that side effect is skipped when left is false.
3. Write a `case` with `break` statements and inspect labels emitted for each branch and the exit.

---

_File: `GRAMMAR.md` — Parser: `ex*/part*/Parser.java` — Backend: `exercises/common/backend`_
