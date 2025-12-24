# Three Zeros DFA (Exercise 1.0)

This document describes the DFA implemented in `ThreeZeros.java` to recognize binary strings containing at least three consecutive zeros.

## Language Specification
The alphabet $\Sigma = \{ 0, 1 \}$.
The language consists of strings that contain the substring `000`.

## Formal Definition

The DFA is defined by $A = (Q, \Sigma, \delta, q_0, F)$ where:

*   **States ($Q$):**
    *   `0`: Initial State / Sequence of zeros broken.
    *   `1`: Seen `0`.
    *   `2`: Seen `00`.
    *   `3`: Seen `000` (Trapped Accepting State).
*   **Accepting States ($F$):** `{ 3 }`

### Transition Table ($\delta$)

| State | Input | New State | Description |
|-------|-------|-------------|-------------|
| **0** | `0` | **1** | First zero |
| **0** | `1` | **0** | Reset (No consecutivity) |
| **1** | `0` | **2** | Second zero |
| **1** | `1` | **0** | Reset (Sequence broken) |
| **2** | `0` | **3** | Third zero (Match found) |
| **2** | `1` | **0** | Reset (Sequence broken) |
| **3** | `0, 1` | **3** | Already found match, stay accepted |

## State Diagram (Mermaid)

```mermaid
stateDiagram-v2
    [*] --> 0

    0 --> 1 : 0
    0 --> 0 : 1
    
    1 --> 2 : 0
    1 --> 0 : 1
    
    2 --> 3 : 0
    2 --> 0 : 1
    
    3 --> 3 : 0/1
    
    note right of 3
      Accepting State
      (Contains "000")
    end note
```

## Trace Examples

1.  **Input: `101000`**
    *   `0` --`1`--> `0`
    *   `0` --`0`--> `1`
    *   `1` --`1`--> `0` (Reset)
    *   `0` --`0`--> `1` (Start seq)
    *   `1` --`0`--> `2`
    *   `2` --`0`--> `3` (Accept)

2.  **Input: `100100`**
    *   ...
    *   `1` --`0`--> `2`
    *   `2` --`1`--> `0` (Reset)
    *   ...
    *   Final State `0` or `2` (Not `3`). **Rejected**.
