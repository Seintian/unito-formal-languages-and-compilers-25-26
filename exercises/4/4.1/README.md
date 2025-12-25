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

## Syntax-Directed Translation (SDT) Scheme

The translator implements the following SDT scheme, inspired by the Psimple example (Section 4.1 of Project Brief).

### Program and Statements
```
<prog> ::= { Lnext = newLabel() } <statlist> { emitLabel(Lnext) } EOF

<stat> ::= print [ <exprlist> ] 
           // each expr in exprlist emits 'invokestatic print'

<stat> ::= ID := <expr> 
           { emit(istore ID.addr) }

<stat> ::= ID := user 
           { emit(invokestatic read), emit(istore ID.addr) }

<stat> ::= while ( { Lstart = newLabel(), emitLabel(Lstart) } <bexpr> ) do 
           { emitLabel(bexpr.true) } 
           <stat> 
           { emit(goto Lstart), emitLabel(bexpr.false) }

<stat> ::= conditional [ { Lnext = newLabel() } <caselist> ] default <stat> 
           { emitLabel(Lnext) }

<stat> ::= { <statlist> }
```

### Conditional Cases
```
<caseitem> ::= case ( { Ltrue = newLabel() } <bexpr> ) 
               do { emitLabel(Ltrue) } <stat> 
               break { emit(goto conditional.next) }

<caseitem> ::= case ( { Ltrue = newLabel() } <bexpr> ) 
               do { emitLabel(Ltrue) } <stat> 
               // Fallthrough: execution continues to next case check (bexpr.false of this case)
```
*Note: `bexpr` generates jumps: `goto Ltrue` if condition met, `goto Lfalse` (next case) otherwise.*

### Expressions
```
// Arithmetic (Prefix notation)
<expr> ::= + <expr1> <expr2> { emit(iadd) }
<expr> ::= - <expr1> <expr2> { emit(isub) }
<expr> ::= * <expr1> <expr2> { emit(imul) }
<expr> ::= / <expr1> <expr2> { emit(idiv) }

// N-ary Operations
<expr> ::= + [ <exprlist> ] 
           // emits 'iadd' after each subsequent expression in the list

<expr> ::= NUM { emit(ldc NUM.val) }
<expr> ::= ID { emit(iload ID.addr) }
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
