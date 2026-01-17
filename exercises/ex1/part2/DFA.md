# Comments DFA Implementation (Exercise 1.2)

This document describes the DFA implemented in `Comments.java` to recognize the language of C-style comments with specific constraints.

## Language Specification
The alphabet $\Sigma = \{ /, *, a \}$.
The language consists of strings that:
1. Start with `/*`.
2. End with `*/`.
3. Contain at least 4 characters.
4. Contain exactly **one** occurrence of the sequence `*/`, which must be at the very end.

## Formal Definition

The DFA is defined by $A = (Q, \Sigma, \delta, q_0, F)$ where:

*   **States ($Q$):**
    *   `0`: Initial State.
    *   `1`: Saw `/` (Potential start).
    *   `2`: Comment Body (Inside valid comment).
    *   `3`: Potential closing (Saw `*` inside body).
    *   `4`: Closed/Accepted (Saw `*/`).
*   **Accepting States ($F$):** `{ 4 }`

> **Note:** Any transition not explicitly leading to a valid state leads to a reject/dead state (implemented as `-1`).

### Transition Table ($\delta$)

| State | Input | New State | Description |
|-------|-------|-------------|-------------|
| **0** | `/` | **1** | Start of candidate comment |
| **0** | `*, a` | **-1** | Invalid start |
| **1** | `*` | **2** | Found `/*` (Enter Body) |
| **1** | `/, a` | **-1** | `//` or `/a` not allowed start |
| **2** | `*` | **3** | Potential end of comment |
| **2** | `/, a` | **2** | Continue body |
| **3** | `/` | **4** | Found `*/` (Comment Closed) |
| **3** | `*` | **3** | `**` ... still potential end |
| **3** | `a` | **2** | `*a` ... back to body |
| **4** | *any* | **-1** | Input after close not allowed (Single `*/` rule) |

## State Diagram (Mermaid)

```mermaid
stateDiagram-v2
    [*] --> 0

    0 --> 1 : /
    
    1 --> 2 : *
    
    2 --> 2 : / or a
    2 --> 3 : *
    
    3 --> 4 : /
    3 --> 3 : *
    3 --> 2 : a
    
    4 --> [*] : End of String
    
    note right of 4
      Accepting State
      (Must be end of input)
    end note
```

## Trace Examples

1.  **Input: `/**/`**
    *   `0` --`/`--> `1`
    *   `1` --`*`--> `2`
    *   `2` --`*`--> `3`
    *   `3` --`/`--> `4` (Accepted)

2.  **Input: `/*a*/`**
    *   `0` --`/`--> `1`
    *   `1` --`*`--> `2`
    *   `2` --`a`--> `2`
    *   `2` --`*`--> `3`
    *   `3` --`/`--> `4` (Accepted)

3.  **Input: `/*/`**
    *   `0` --`/`--> `1`
    *   `1` --`*`--> `2`
    *   `2` --`/`--> `2` (Stuck in Body, String ends)
    *   Final State `2` ($2 \notin F$). **Rejected**.

4.  **Input: `/**/***/`**
    *   ... reaches state 4 after first `*/` ...
    *   `4` --`*`--> `-1` (Rejected because input continues after closing)
