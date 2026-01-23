# Syntax Analysis (Parsing) — Deep Dive

This file explains parsing theory (CFG, EBNF, LL(1), FIRST/FOLLOW) and details how the repository realizes parsing via recursive-descent parsers, error recovery, expression parsing, and mapping to syntax-directed translation.

---

## Theory — CFGs and parsing

- A context-free grammar (CFG) consists of terminals, nonterminals, a start symbol, and productions of the form `A → α` where `A` is a nonterminal and `α` is a string of terminals/nonterminals.
- EBNF is an expressive notation for CFGs allowing optional items, repetition, and grouping — used for readable grammar definitions in `GRAMMAR.md`.
- Parsers reconstruct parse trees or perform actions driven by productions; for deterministic parsing, grammars are typically constrained to a form the parser can handle (LL(1) or LR(1), etc.).

## LL(1) / Predictive parsing fundamentals

- LL(1) parsers read input Left-to-right and produce a Leftmost derivation using 1 token of lookahead.
- FIRST(X): the set of terminals that begin strings derivable from symbol X.
- FOLLOW(A): the set of terminals that can appear immediately to the right of A in some sentential form.
- Guide sets (or parsing table entries) are derived from FIRST/FOLLOW and used to pick the correct production with a single lookahead token.
- Grammar refactoring for LL(1): remove left recursion, factor common prefixes, and ensure disjoint guide sets for productions of the same nonterminal.

## Recursive-descent implementation pattern (repo mapping)

- Recursive-descent parsers implement each nonterminal as a method. Typical method responsibilities:
  - Inspect `look` (current token) to determine which production to apply.
  - Call `move()` to consume tokens and update `look`.
  - Use `match(tag)` to assert that a specific token is present and to report syntax errors otherwise.
- The repository follows `move()` / `match()` idioms and uses a `look` token variable in parser files (see `ex3/part*/Parser.java`).

## Expression parsing and operator precedence

- Common approach: split expression parsing into levels (expression → term → factor) to encode precedence and associativity.
- Prefix (Polish) notation (used in language P): the grammar is different; parser methods handle prefix forms and may produce different SDT actions.
- N-ary operators: parser recognizes list structure (`+[ ... ]`) and iterates over inner expressions, emitting code per operand or combining results.

## Syntax-directed translation integration

- Semantic actions are interleaved with parsing: parser methods call backend APIs to allocate labels, emit instructions, and update the symbol table.
- Attribute propagation: synthesized attributes (e.g., `.next`, `.true`, `.false`) are computed and returned or assigned between method calls.
- Control-flow constructs: parsing an `if`/`while` produces label creation and conditional/unconditional jump emission through the backend (`CodeGenerator`, `Instruction`).

## Error handling strategies

- Panic-mode recovery: on syntax error the parser discards input tokens until it reaches a synchronization token (semicolon, closing brace) and resumes parsing to avoid cascading errors.
- Error messages: parser reports expected vs found tokens and may provide line/position information supplied by the lexer.
- Limitations: simple recursive-descent parsers do not perform sophisticated error correction; they aim to detect and recover quickly.

## Concrete repo pointers (parsing side)

- `GRAMMAR.md` — grammar productions expressed in EBNF; canonical reference for parser method mapping.
- Example parser files under exercises (look for `Parser.java` under `ex3/part*/`): recursive-descent methods implementing productions and embedding semantic actions.
- Parser ↔ lexer: parser consumes tokens produced by `Lexer.lexical_scan()`; token tags are defined in `Tag.java`.
- SDT calls: look for methods where parser invokes backend classes in `exercises/common/backend` (for example `CodeGenerator.emit(...)`, `Instruction`, `OpCode`).

## Recommended study exercises (parser-focused)

1. Select a nonterminal from `GRAMMAR.md`, find its parser method, and trace how the method consumes tokens for a sample input.
2. Compute FIRST and FOLLOW for a small fragment of the grammar and verify how the parser decides which production to apply.
3. Introduce a syntax error (missing `;` or `}`) in a small program and observe parser error recovery behavior.

---

_File: `GRAMMAR.md` — Parser examples: `ex3/part*/Parser.java` — Backend: `exercises/common/backend/CodeGenerator.java`_
