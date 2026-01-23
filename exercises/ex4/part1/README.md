# Exercise 4.1: Translator for Language P

## Overview

This exercise involves implementing a **Syntax-Directed Translator** for "Language P". The translator parses source code written in Language P and generates **Jasmin bytecode** (`Output.j`), which can then be assembled into a Java class file.

## Language P Grammar

The language relies on a predictive parser (LL(1)) and uses **prefix notation** for expressions.

```
<prog>       ::= <statlist> EOF
<statlist>   ::= <stat> <statlistp>
<statlistp>  ::= ; <stat> <statlistp> | ε
<stat>       ::= print [ <exprlist> ]
               | ID := <expr>
               | ID := user
               | while ( <bexpr> ) do <stat>
               | conditional [ <caselist> ] default <stat>
               | { <statlist> }
...
```

## Implementation Details

### `Translator.java`

The core class extends the recursive descent parser from Exercise 3.1 but adds **actions** to emit bytecode during parsing.

- **Symbol Table**: Maps variable names (IDs) to JVM local variable indices.
- **Code Generator**: Manages label creation and instruction emission.
- **SDT Logic**:
  - **Assignments**: Stores values in local variables (`istore`).
  - **Arithmetic**: Emits postfix instructions (`iadd`, `imul`, etc.) after parsing operands.
  - **Control Flow**: Uses `goto` and conditional jumps (`if_icmp*`) to implement `while` loops and `conditional` structures.

### Support Classes

- `Lexer.java`: Tokenizes the input (from Ex 2.1).
- `CodeGenerator.java`: Helper to write Jasmin instructions to file.
- `SymbolTable.java`: Manages variable memory addresses.
- `OpCode.java`: Enum of supported JVM opcodes.

### SDT Scheme (with Inherited Attributes)

The translator uses inherited attributes (labels) to manage control flow.

- `lnext`: The label to jump to when the current statement/block is finished or false.

#### Program

```java
prog() {
    Lnext_prog = newLabel();
    statlist(Lnext_prog);
    emitLabel(Lnext_prog);
    match(EOF);
}
```

#### Statements (`stat(lnext)`)

**While Loop**:
Note: The loop body receives `Lstart` as its `lnext`, creating a loop-back effect on break/completion.

```java
while ( { Lstart = newLabel(); emitLabel(Lstart); } 
        { Ltrue = newLabel(); } 
        <bexpr>(Ltrue, lnext) ) 
do 
{ emitLabel(Ltrue); }
<stat>(Lstart) 
{ emit(goto Lstart); }
```

**Conditional**:

```java
conditional [ <caselist>(lnext) ] 
default <stat>(lnext)
```

**Assignments**:

```java
ID := <expr> 
{ emit(istore ID.addr) }
// No jump generated; falls through to next instruction
```

#### Case List (`caselist(lnext)`)

Each case generates a label for the *next* case.

```java
case ( { Ltrue = newLabel(); Lnext_case = newLabel(); }
       <bexpr>(Ltrue, Lnext_case) ) 
do 
{ emitLabel(Ltrue); }
<stat>(lnext)
{ if (break) emit(goto lnext); }
{ emitLabel(Lnext_case); }
// Recurse for next cases
```

#### Expressions (`expr`)

Expressions use postfix emission.

```java
+ <expr> <expr> { emit(iadd) }
NUM { emit(ldc NUM.val) }
ID { emit(iload ID.addr) }
```

### Execution

Run the specific test file `test_p.lft`:

```sh
java Translator
```

*Note: The translator defaults to reading `test_p.lft` if no argument is provided (as per the implementation).*

### Output

The program generates a file named `Output.j` containing the Jasmin assembly code.

## Example Input (`test_p.lft`)

```text
/* Complex Test */
x := 10;
print[x, + x 5];

while ( > x 0 ) do {
    x := - x 1;
    print[x]
}
```
