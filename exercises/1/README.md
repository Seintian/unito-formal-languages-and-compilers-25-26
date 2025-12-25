# Exercise 1: DFA Implementation in Java

## Overview
This directory contains Java implementations of **Deterministic Finite Automata (DFA)**. The project demonstrates how to programmatically model state machines to recognize specific languages.

## Theory: Deterministic Finite Automata (DFA)

A **Deterministic Finite Automaton (DFA)** is a mathematical model of computation used to recognize regular languages. It is defined as a 5-tuple:

$$A = (Q, \Sigma, \delta, q_0, F)$$

Where:
*   **$Q$**: A finite set of **states**.
*   **$\Sigma$**: A finite set of input symbols (**alphabet**).
*   **$\delta$**: The **transition function** $\delta: Q \times \Sigma \rightarrow Q$. It takes a state and an input symbol and returns exactly one next state (determinism).
*   **$q_0$**: The **initial state** ($q_0 \in Q$).
*   **$F$**: A set of **accepting (final) states** ($F \subseteq Q$).

### Acceptance Condition
A string $w = a_1 a_2 ... a_n$ is accepted by the automaton $A$ if there exists a sequence of states $r_0, r_1, ..., r_n$ such that:
1.  $r_0 = q_0$
2.  $r_{i+1} = \delta(r_i, a_{i+1})$ for $i = 0, ..., n-1$
3.  $r_n \in F$

## Components

### [1. Three Zeros DFA](1.0/)
**File**: `1.0/ThreeZeros.java`
- **Class**: `ThreeZeros`
- **Description**: A DFA that recognizes binary strings (alphabet {0, 1}) containing at least three consecutive zeros.
- **States**: 0 (start), 1, 2, 3 (accepting).
- **Execution**: `java ThreeZeros <string>`

### [2. Identifiers DFA](1.1/)
**File**: `1.1/Identifiers.java`
- **Class**: `Identifiers`
- **Description**: Recognizes valid identifiers modifying the standard regex rules.
- **Rules**:
  - Alphabet: `[a-zA-Z0-9_]`.
  - Must not start with a digit.
  - Cannot be composed entirely of underscores.
  - Must contain at least one character.
- **Execution**: `java Identifiers` (Running main without arguments performs a self-test on predefined strings).

### [3. Comments DFA](1.2/)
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
