# Exercise 1: DFA Implementation in Java

## Overview
This directory contains Java implementations of **Deterministic Finite Automata (DFA)**. The project demonstrates how to programmatically model state machines to recognize specific languages.

## Components

### 1. Three Zeros DFA
**File**: `1.0/ThreeZeros.java`
- **Class**: `ThreeZeros`
- **Description**: A DFA that recognizes binary strings (alphabet {0, 1}) containing at least three consecutive zeros.
- **States**: 0 (start), 1, 2, 3 (accepting).
- **Execution**: `java ThreeZeros <string>`

### 2. Identifiers DFA
**File**: `1.1/Identifiers.java`
- **Class**: `Identifiers`
- **Description**: Recognizes valid identifiers modifying the standard regex rules.
- **Rules**:
  - Alphabet: `[a-zA-Z0-9_]`.
  - Must not start with a digit.
  - Cannot be composed entirely of underscores.
  - Must contain at least one character.
- **Execution**: `java Identifiers` (Running main without arguments performs a self-test on predefined strings).

### 3. Comments DFA
**File**: `1.2/Comments.java`
- **Class**: `Comments`
- **Description**: Recognizes C-style multi-line comments.
- **Rules**:
  - Delimiters: Starts with `/*`, ends with `*/`.
  - No nested/internal `*/` allowed.
  - Minimum length 4 characters (`/**/`).
- **Execution**: `java Comments` (Running main without arguments performs a self-test on predefined strings).

## Usage

To compile and run a specific exercise:

1. **Navigate** to the specific folder (e.g., `1.1`):
   ```bash
   cd 1.1
   ```

2. **Compile**:
   ```bash
   javac Identifiers.java
   ```

3. **Run**:
   ```bash
   java Identifiers
   ```
