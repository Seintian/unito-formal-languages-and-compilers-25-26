# Identifier DFA Implementation (Exercise 1.1)

This document describes the Deterministic Finite Automaton (DFA) implemented in `Identificatori.java` to recognize the language of identifiers.

## Language Specification
The alphabet $\Sigma$ includes:
- Letters: `a-z`, `A-Z`
- Digits: `0-9`
- Underscore symbol: `_`

The language rules are:
1. It cannot start with a number.
2. It cannot consist exclusively of the `_` symbol.
3. It must contain at least one valid character.

## Formal Definition of the DFA

The DFA is defined by the 5-tuple $A = (Q, \Sigma, \delta, q_0, F)$ where:

*   **States ($Q$):**
    *   `0` ($q_0$): Initial state.
    *   `1`: State "seen only underscore" (non-accepting).
    *   `2`: Accepting state (valid identifier).
    *   `3`: Sink state (error, e.g., starts with a number).
*   **Accepting States ($F$):** `{ 2 }`

> **Implementation Note:** The code also includes a `-1` state that handles characters not belonging to the alphabet (e.g., `@`, `!`). Formally, these would cause a halt or a transition to an implicit error state.

### Transition Table ($\delta$)

| State | Input | New State | Description |
|-------|-------|-------------|-------------|
| **0** | `_` | **1** | Starts with underscore (not yet valid if only `_`) |
| **0** | `a-z, A-Z` | **2** | Starts with letter (valid) |
| **0** | `0-9` | **3** | Starts with digit (error) |
| **1** | `_` | **1** | Continues sequence of underscores |
| **1** | `a-z, A-Z, 0-9` | **2** | Found alphanumeric character after `_` (valid) |
| **2** | `_` | **2** | Continues valid identifier |
| **2** | `a-z, A-Z` | **2** | Continues valid identifier |
| **2** | `0-9` | **2** | Continues valid identifier |
| **3** | *any* | **3** | Sink state (irrecoverable error) |

## State Diagram (Mermaid)

```mermaid
stateDiagram-v2
    [*] --> 0

    0 --> 1 : _
    0 --> 2 : Letter
    0 --> 3 : Digit

    1 --> 1 : _
    1 --> 2 : Letter/Digit

    2 --> 2 : Letter/Digit/_

    3 --> 3 : * (Any)

    note right of 2
      Accepting State
    end note
    note right of 1
      Seen only '_'
      (Non-Accepting)
    end note
    note right of 3
      Error: starts with number
    end note
```

## Trace Examples

1.  **Input: `x_1`**
    *   `0` --`x`--> `2` (Accepting)
    *   `2` --`_`--> `2` (Accepting)
    *   `2` --`1`--> `2` (Accepting)
    *   End of string. Final state `2`. **Accepted**.

2.  **Input: `___`**
    *   `0` --`_`--> `1`
    *   `1` --`_`--> `1`
    *   `1` --`_`--> `1`
    *   End of string. Final state `1` ($1 \notin F$). **Rejected**.

3.  **Input: `5abc`**
    *   `0` --`5`--> `3`
    *   `3` --`a`--> `3`
    *   ...
    *   End of string. Final state `3` ($3 \notin F$). **Rejected**.
