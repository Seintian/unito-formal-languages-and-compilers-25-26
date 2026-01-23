# Compiler Backend & Code Generation — Deep Dive

This file explains JVM stack-machine semantics, Jasmin output, instruction models, and how the repository's backend implements code emission and instruction management.

_File: `exercises/common/backend/CodeGenerator.java`, `Instruction.java`, `OpCode.java` — see README for Jasmin pipeline`_

---

## Enhanced study notes

Learning objectives:

- Explain JVM stack semantics and how expressions translate to stack operations.
- Identify where `.limit stack` and `.limit locals` are produced and why they matter.
- Map high-level assignment/expression constructs to `iload`/`istore` and arithmetic opcodes.

Quick exercises:

1. Trace the emitted instruction sequence for `a := b + c * d` and compute stack depth.  
2. Produce a `.j` file from code generation output and assemble it with Jasmin (see README).  
3. Add a small safety check (division by zero) as an emitted instruction sequence and test behavior.

References and pointers:

- `exercises/common/backend/CodeGenerator.java`, `Instruction.java`, `OpCode.java`  
- Jasmin docs and the project README for assembler steps.

Back to index: [STUDY_BRIEF.md](../STUDY_BRIEF.md)

## Theory — target and code generation principles

- The repository targets the Java Virtual Machine (JVM), a stack-based runtime: instructions operate primarily on an operand stack and local variable array.
- Jasmin is an assembler-like textual format that maps to JVM bytecode; it accepts mnemonics like `iload`, `istore`, `iadd`, `goto`, `if_icmpeq`, and directives such as `.limit stack` and `.limit locals`.
- Code generation maps high-level constructs (expressions, assignments, control flow) to sequences of JVM instructions, carefully managing stack height and local variable usage.

## Instruction model in the repo

- `OpCode` enum: identifies logical opcodes used by the translator (e.g., `IADD`, `ILOAD`, `ISTORE`, `GOTO`, `IF_ICMPEQ`).
- `Instruction` class: represents an emitted instruction (opcode + optional operand or label). Provides `toJasmin()` or similar to serialize to `.j` lines.
- Instruction list: backend stores instructions in a list/linked list during translation; final serialization writes headers, instructions, and footers.

## Stack and local variable management

- Stack limits: the code generator must ensure `.limit stack` is large enough for max stack depth; simple back-of-envelope analysis or an instruction-phase pass can compute maxima.
- Local variables: symbol table assigns increasing local indexes for declared variables; code generator uses `iload`/`istore` with those indexes.

## Emitting code for constructs

- Expressions: recursively emit code for operands then emit arithmetic opcodes (`iadd`, `isub`, ...). For example, `a + b` → `iload a; iload b; iadd;`.
- Assignments: emit code for right-hand side then `istore` with the variable address.
- Control flow: emit conditional comparisons with `if_icmpeq/if_icmpgt/...` and manage labels for jump destinations; sequence: evaluate condition (push operands), emit conditional jump to label, emit then-branch, emit unconditional `goto` to exit, emit else label and else-branch, emit exit label.
- Function / method invocation: the translator emits `invokestatic` or other call opcodes depending on runtime mapping.

## Jasmin serialization and the assembler step

- The code generator writes a `.j` file containing `.class` header, `.limit` directives, method declarations, and instruction lines.
- The Jasmin assembler converts `.j` to `.class`; users run the assembler externally (not part of Java `javac`) — project README shows typical pipeline.

## Concrete repo pointers (backend)

- `exercises/common/backend/CodeGenerator.java` — APIs: `emit(op)`, `emit(op, operand)`, `emitLabel`, label generation helpers, header/footer creation.
- `exercises/common/backend/Instruction.java` — in-memory representation and `toJasmin()` serialization.
- `exercises/common/backend/OpCode.java` — opcode enumerations and mapping to Jasmin mnemonics.
- `exercises/common/backend/SymbolTable.java` — storage for local addresses used by `iload`/`istore` emission.

## Recommended exercises

1. Trace code generation for an arithmetic expression with nested operations and compute the stack depth progression.
2. Locate where `.limit stack` and `.limit locals` are generated and test a program with deep expression nesting to observe if the limits are sufficient.
3. Generate a `.j` file from a sample translation output and run the Jasmin assembler to obtain a runnable `.class` (follow README steps).

---

_File: `exercises/common/backend/CodeGenerator.java`, `Instruction.java`, `OpCode.java` — see README for Jasmin pipeline_
