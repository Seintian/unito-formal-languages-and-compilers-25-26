# Study Brief — Formal Languages & Compilers

> Compact checklist of concepts and implementation points present in this repository.

## 1. Automata Theory & Formal Languages

### Core concepts

- Alphabets and strings
- Regular languages and regular expressions
- Context-free languages and the Chomsky hierarchy
- Deterministic finite automata (DFA) and nondeterministic finite automata (NFA)
- Relationship between regular expressions and automata

### DFA specifics

- State transition functions and state diagrams
- Accepting states vs trap/error states
- DFA design examples (for example: three consecutive zeros)
- DFA implementation patterns in Java (state variable, switch-case logic)
- DFA testing and validation

- Core Concepts
  - Alphabets and strings
  - Regular languages and Regular Expressions
  - Context-Free Languages and Chomsky Hierarchy
  - Deterministic Finite Automata (DFA)
  - Nondeterministic Finite Automata (NFA)
  - Relationship between Regular Expressions and Automata

- DFA Specifics
  - State transition functions and State diagrams
  - Accepting states vs. Trap/Error states
  - DFA design for specific languages (e.g., "Three consecutive zeros")
  - DFA implementation patterns in Java (State variable, Switch-case logic)
  - DFA testing and validation examples

## 2. Lexical Analysis (Scanning)

### Tokenization theory

- Tokens (tag + attribute) vs lexemes
- Token class hierarchy: `Token`, `Word`, `NumberTok`
- Tag constants: single-char ASCII vs multi-char numeric codes
- Keywords vs identifiers

### Language specification for lexing

- Identifier rules: letters, digits, underscore (validation rules apply)
- Numeric literal recognition (integer parsing)
- Whitespace handling and line tracking
- Comments: single-line (`//`) and multi-line (`/* ... */`)
- Ambiguous symbol sequences and multi-character operators (`<=`, `>=`, `==`, `!=`, `&&`, `||`, `:=`)

### Lexer implementation details

- Buffered input scanning (`BufferedReader`)
- Lookahead / `peek` mechanism and `readch`
- State management and advance flag
- Dispatch via `switch` and token creation
- Edge-case handling and lexical error reporting

- Tokenization Theory
  - The concept of Tokens (Tag + Attribute) vs Lexemes
  - Token classes and hierarchy (Token, Word, NumberTok)
  - Tag constants (Single-char ASCII vs Multi-char integer codes)
  - Keyword recognition vs Identifier differentiation
  - Enumeration of numeric token codes

- Language Specifications
  - Identifier specification (Letters, digits, underscores; underscore validation rules)
  - Numeric literal recognition (Integer parsing)
  - Whitespace handling, line tracking, and layout
  - Comment handling: Single-line (//) and Multi-line (/*...*/)
  - Ambiguous symbol sequences (e.g., handling "*/" outside comments)
  - Multi-character operators (<=, >=, ==, !=, &&, ||, :=)

- Lexer Implementation Details
  - Buffered input scanning (BufferedReader)
  - Lookahead mechanisms (Peek char)
  - State management (Readch, Advance flag)
  - Control flow (Switch-based token dispatch)
  - Edge case handling and invalid-lexeme detection
  - Lexical error reporting

## 3. Syntax Analysis (Parsing)

### Grammar theory

- Context-free grammars (CFG)
- EBNF notation
- Parse trees and derivations
- Ambiguity and disambiguation approaches

### LL(1) / top-down parsing

- FIRST and FOLLOW sets
- Guide set calculation and LL(1) refactoring
- Recursive-descent parser pattern

### Parser implementation details

- Mapping productions to Java methods
- Lookahead token (`look`) and `move()` / `match()` conventions
- Statement lists, blocks and separators (`;`), EOF handling
- Simple error recovery (panic-mode)

### Expression parsing

- Infix parsing (term / factor)
- Prefix (Polish) notation handling (language P)
- N-ary operator forms (e.g., `+[ ... ]`, `*[ ... ]`)

- Grammar Theory
  - Context-Free Grammars (CFG)
  - EBNF (Extended Backus-Naur Form) notation
  - Derivations and Parse Trees (implicit in parsing process)
  - Ambiguity and disambiguation approaches

- LL(1) Parsing
  - Top-Down parsing fundamentals
  - FIRST and FOLLOW sets
  - Calculation of Guide Sets (Insiemi Guida)
  - Grammar refactoring to LL(1) constraints
  - Recursive-Descent parsing implementation pattern

- Parser Implementation
  - Mapping grammar rules to Java methods
  - Lookahead token ('look') management
  - move() and match() conventions
  - Handling statement lists, blocks, and separators (;)
  - READ-EVALUATE-PRINT loop structure and EOF handling
  - Syntax error reporting and basic recovery (Panic mode concepts)

- Expression Parsing
  - Infix expression parsing (Term/Fact structure)
  - Prefix (Polish) notation parsing (Language P specific)
  - Handling expression lists and N-ary operators (+[...], *[...])

## 4. Syntax-Directed Translation (SDT) & Semantics

### Translation concepts

- Semantic actions embedded in productions
- Synthesized attributes (for example: `.next`, `.true`, `.false`)
- Translating control flow to labels and jumps
- Boolean expression translation and short-circuit semantics

### Label management

- Unique label counters and generation strategies
- Emitting labels and backpatching jump targets

### Symbol table management

- Mapping names to local addresses
- Insert / lookup API and conflict checks
- Memory layout: JVM local variables vs operand stack

- Translation Concepts
  - Semantic actions embedded in grammar productions
  - Attribute management (synthesized attributes like .next, .true, .false)
  - Translation of Control Flow to Labels and Jumps
  - Boolean expression translation (Short-circuiting, Relational operators)

- Label Management
  - Label generation strategies (Unique label counters)
  - Backpatching style (using newlabel/emitlabel to resolve jump targets)

- Symbol Table Management
  - Mapping variable names (Strings) to Memory Addresses (Integers)
  - Insertion and Lookup API
  - Scope and conflict checks (e.g., re-declaring variables)
  - Memory layout concepts (Operand stack vs. Local variable array)

## 5. Compiler Backend & Code Generation

### Target: JVM (via Jasmin)

- JVM stack-machine model
- Jasmin assembly format and file structure
- `.limit stack` and `.limit locals` considerations

### Instruction model

- `OpCode` enumeration and `Instruction` representation
- Common mapped opcodes: arithmetic (`iadd`, `isub`, `imul`, `idiv`, `ineg`), stack ops (`ldc`, `dup`, `pop`), flow (`goto`, `if_icmpeq`, ...), memory (`iload`, `istore`), invocation (`invokestatic`)

### Code emission

- `emit` APIs and `emitLabel`
- Instruction list storage and serialization to `.j`
- Toolchain: translator → Jasmin `.j` → Jasmin assembler → `.class`

- Target Architecture: JVM
  - Java Virtual Machine (JVM) Stack-machine semantics
  - Bytecode generation via Jasmin assembly format
  - Jasmin file structure: Headers, Footers, Method skeletons
  - Stack and Local variable limits (.limit stack, .limit locals)

- Instruction Set Architecture
  - Opcode enumeration (OpCode class)
  - Instruction representation (Instruction class: opcode + operand)
  - Mapping high-level constructs to JVM opcodes:
    - Arithmetic: iadd, isub, imul, idiv, ineg
    - Stack: ldc, dup, pop
    - Flow: goto, if_icmpeq, if_icmpgt, if_icmplt, etc.
    - Memory: iload, istore
    - Invocation: invokestatic

- Code Emission
  - Code emission API: emit(op), emit(op, operand), emitLabel
  - Instruction list storage (LinkedList)
  - Output generation (Serialization to .j files)
  - Assembler pipeline: Translator -> Jasmin (.j) -> Assembler -> .class

## 6. Language Features (P & Psimple)

### Data & expressions

- Integer-only arithmetic
- Prefix vs infix expression forms
- N-ary operators semantics
- Logical operators (`&&`, `||`)

### Control structures

- Block statements with braces and statement lists
- `while` loops, conditional / case constructs, `break` semantics

### I/O & runtime

- Assignment (`:=`) semantics
- User input handling and `print` semantics (mapped to runtime calls)

- Data & Expressions
  - Integer-only arithmetic
  - Prefix expression forms vs Infix forms
  - N-ary operator semantics (Sum/Product of lists)
  - Logical operators extension (&&, ||)

- Control Structures
  - Block structure with braces (Statement lists)
  - While loops semantics
  - Conditional/Case/Default constructs (Switch-like behavior)
  - Break semantics within cases

- I/O & Runtime
  - Assignment semantics (:=)
  - User input handling ('user' keyword vs runtime read call)
  - Printing semantics ('print' keyword vs invokestatic Output/print)

## 7. Software Engineering & Implementation

### Project architecture

- Modularity: `lex`, `backend`, exercise folders
- Provided vs student code separation
- Hand-coded components (no parser generator)

### Java idioms & patterns

- Enums for opcodes and tags
- OOP separation of compiler phases
- Token inheritance (`Token` → `Word` / `NumberTok`)
- I/O and error-handling patterns

### Build & environment

- JDK and `javac` usage
- Makefile-supported workflows and sample `input.lft` files

- Project Architecture
  - Modularity: 'lex' (tokens), 'backend' (codegen), 'exercises' (logic)
  - Separation of provided code vs. student-implemented code
  - Hand-coded components (No parser generators used)

- Java Idioms & Patterns
  - Use of Enums for Opcodes and Tags
  - Object-Oriented encapsulation of Compiler phases
  - Inheritance hierarchies (Token -> Word/NumberTok)
  - Exception handling for I/O and Compilation errors
  - Stream I/O (BufferedReader, PrintWriter, FileWriter)
  - Data Structures (HashMap for Symbols, LinkedList for Instructions)

- Build & Environment
  - JDK requirements
  - Makefile-driven build system
  - Execution pipeline (javac, java, jar usage)
  - Standardized input files (input.lft)

## 8. Pedagogy & Context

- Exercise sequence: DFA → lexing → parsing → code generation
- Incremental complexity: Psimple → P → P with logic extensions
- References: classical compiler texts (Aho et al.) and Java bytecode docs

- Educational Progression
  - Exercise flow: DFA -> Lexing -> Parsing -> Code Generation
  - Incremental complexity (Psimple -> P -> P with Logic extensions)
  - Relation to classic compiler texts (Aho, Lam, Sethi, Ullman)
  - Documentation of Java Bytecode and Jasmin conventions

---

### Study Mode — interrogation checklist

For each bullet above, run this interrogation loop:

1. Define the core concept in one sentence.
2. List three examples or counterexamples.
3. Locate the corresponding class/file in the repository (if implemented).
4. Explain how the implementation maps theory to code (2-3 short points).
5. Identify edge cases, failure modes, and how the code reports them.

Repeat the loop until every bullet is covered.
