# Common Library

This directory (`exercises/common`) contains shared components used across multiple exercises.

## Packages

### `exercises.common.lex`

Contains Lexical Analysis tools:

- `Lexer`: The main lexical analyzer class.
- `Token`: Base class for tokens.
- `Tag`: Static constants for token types.
- `Word`: Tokens for identifiers and keywords.
- `NumberTok`: Tokens for numeric literals.

### `exercises.common.backend`

Contains Backend/Code Generation tools:

- `CodeGenerator`: Manages the generation of Jasmin assembly instructions.
- `SymbolTable`: Maps variable names to memory addresses.
- `Instruction`: Represents a single bytecode instruction.
- `OpCode`: Enum of supported JVM opcodes.
