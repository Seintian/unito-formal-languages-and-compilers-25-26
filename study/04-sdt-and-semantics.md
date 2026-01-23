# Syntax-Directed Translation (SDT) & Semantics — Deep Dive

This document explains syntax-directed translation, attribute propagation, label/backpatching techniques, and their mapping to the repository's parser and backend.

_File: Parser examples in `ex3/`; backend: `exercises/common/backend/CodeGenerator.java`, `SymbolTable.java`_

---

## Enhanced study notes

Learning objectives:

- Describe synthesized vs inherited attributes and give an example for `.next` labels.
- Explain backpatching and how the backend stores unresolved jump targets.
- Trace how the symbol table assigns local indexes and how they're used for `istore`/`iload`.

Quick exercises:

1. Find an `if` or `while` parser method and list the points where labels are generated and used.  
2. Create a forward jump in a small program and show how backpatching fills the target label.  
3. Cause a redeclaration error and observe symbol table diagnostics.

References and pointers:

- `exercises/common/backend/CodeGenerator.java`, `SymbolTable.java`, `Instruction.java`  
- Parser files in `ex3/` where SDT actions call backend APIs.

Back to index: [STUDY_BRIEF.md](../STUDY_BRIEF.md)

## Theory — SDT and semantics

- Syntax-directed translation attaches semantic actions to grammar productions; these actions compute attributes and drive translation (code emission, symbol-table updates, type checking).
- Attributes: synthesized (computed from children) vs inherited (passed from parent); many simple SDT schemes for imperative languages use synthesized attributes plus globally accessible structures.
- Common SDT tasks: label generation for control flow, temporary/local allocation, type and scope checks, constant folding or simple optimizations at parse time.
- Backpatching: a technique to handle forward jumps when target labels are unknown during initial emission. Keep lists of incomplete jump instructions and patch their targets when known.

## Mapping SDT to the codebase

- Parser-embedded actions: parser methods call backend APIs to create labels and emit instructions as the parser recognizes constructs (for example, when parsing `if` produce conditional jumps and labels for then/else blocks).
- Attribute usage: parser methods return or populate small objects representing control-flow labels (e.g., `.true`, `.false`, `.next`) so surrounding constructs can be connected.
- Label generation strategy: backend provides unique label counters (e.g., `newLabel()` in `CodeGenerator`) and `emitLabel(label)` to write labels into the instruction stream.
- Backpatch lists: the parser may keep lists of instruction indexes or `Instruction` objects representing jumps to be fixed; when the destination label becomes known, the code generator sets operands or replaces placeholders.

## Symbol table and semantics

- Symbol table responsibilities: map identifiers to storage locations (local variable indexes) and track declared identifiers.
- Insert and lookup: parser's declaration handling inserts new names with assigned local addresses; usage sites query the symbol table to obtain addresses for `iload` / `istore` emission.
- Scope: the course repository typically implements a single global or per-function symbol table; block scopes require push/pop semantics for nested declarations.

## Error detection and static checks

- SDT can perform static checks during parsing: duplicate declaration detection, basic type consistency (integer-only language simplifies checks), and use-before-declare.
- The parser calls symbol-table APIs and emits diagnostics on semantic errors — these may abort compilation or be reported alongside syntax errors.

## Concrete repo pointers (SDT/semantics)

- Parser files under `ex*/part*/` — search for methods where parsing calls `CodeGenerator.emit(...)`, `newLabel()`, or manipulates `SymbolTable`.
- `exercises/common/backend/CodeGenerator.java` — label generation and emit APIs.
- `exercises/common/backend/SymbolTable.java` — insertion and address lookup utilities.
- `exercises/common/backend/Instruction.java` / `OpCode.java` — emitted items that may include placeholder operands for backpatching.

## Recommended exercises

1. Locate an `if` or `while` parser method and trace SDT actions: identify where `.true/.false` labels are created and how jumps are emitted.
2. Introduce a jump whose target is not yet known and trace how backpatching resolves the operand when the label is later emitted.
3. Trigger a semantic error (redeclare a variable) and observe how the symbol table and parser report it.

---

_File: Parser examples in `ex3/`; backend: `exercises/common/backend/CodeGenerator.java`, `SymbolTable.java`_
