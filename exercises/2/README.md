# Exercise 2: Lexical Analysis

## Overview
This directory contains the implementation of a **Lexical Analyzer (Lexer)**. The implementation is progressive, adding features in each sub-exercise.

## Components

### Exercise 2.1: Basic Lexer
**Location**: `2.1/`
- **File**: `Lexer.java`
- **Description**: Basic scanner that recognizes:
  - **Operators**: `+`, `-`, `*`, `/`, `<`, `>`, `<=`, `>=`, `==`, `!=`, `&&`, `||`, `!`.
  - **Delimiters**: `;`, `,`, `(`, `)`, `{`, `}`, `[`, `]`.
  - **Keywords**: `print`, `while`, `do`, `conditional`, `case`, `break`, `default`, `user`.
  - **Identifiers**: Simple alphanumeric strings.
  - **Numbers**: Integer constants.

### Exercise 2.2: Enhanced Identifiers
**Location**: `2.2/`
- **File**: `Lexer.java` (extends 2.1)
- **Feature**: Updates identifier recognition to support underscores (`_`).
- **Logic**: Implements the rule that identifiers cannot consist *only* of underscores.

### Exercise 2.3: Comment Handling
**Location**: `2.3/`
- **File**: `Lexer.java` (extends 2.2)
- **Feature**: Adds support for skipping comments.
  - **Single-line**: `// ...`
  - **Multi-line**: `/* ... */`
  - **Error Handling**: Detects unclosed multi-line comments.

## Project Structure
Each subfolder contains the necessary support classes:
- `Tag.java`: Token type constants.
- `Token.java`: Base token class.
- `Word.java`: Identifiers and keyowrds.
- `NumberTok.java`: Numeric tokens.

## Usage

1. **Navigate** to the desired version (e.g., `2.3` for the full feature set):
   ```bash
   cd 2.3
   ```

2. **Compile**:
   ```bash
   javac Lexer.java
   ```

3. **Run**:
   Ensure an `input.lft` file is present in the directory.
   ```bash
   java Lexer
   ```
