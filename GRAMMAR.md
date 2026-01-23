# Language Grammar Definition

This document defines the Context-Free Grammar (CFG) for the language used in Exercises 3 and 4. The language uses a mix of C-like control flow and Prefix (Polish) notation for expressions.

## Notation

- `<nonterminal>`: Non-terminal symbols
- `TERMINAL`: Terminal symbols (tokens)
- `[ ... ]`: Optional elements (or literal brackets where specified)
- `{ ... }`: Grouping (or literal braces where specified)
- `|`: Alternative productions
- `epsilon`: Empty production

## Grammar Rules

### Program Structure

```ebnf
<prog>       ::= <statlist> EOF
<statlist>   ::= <stat> <statlistp>
<statlistp>  ::= ; <stat> <statlistp> 
               | epsilon
```

### Statements

```ebnf
<stat>       ::= print [ <exprlist> ]
               | ID := <expr>
               | ID := user
               | while ( <bexpr> ) do <stat>
               | conditional [ <caselist> ] default <stat>
               | { <statlist> }
```

### Conditional Cases

```ebnf
<caselist>   ::= <caseitem> <caselistp>
<caselistp>  ::= <caseitem> <caselistp> 
               | epsilon
<caseitem>   ::= case ( <bexpr> ) do <stat> [ break ]
```

### Expressions (Prefix Notation)

Expressions are defined in prefix notation to avoid ambiguity without operator precedence rules.

```ebnf
<expr>       ::= + <expr> <expr>
               | - <expr> <expr>
               | * <expr> <expr>
               | / <expr> <expr>
               | + [ <exprlist> ]     /* N-ary Addition */
               | * [ <exprlist> ]     /* N-ary Multiplication */
               | NUM
               | ID
```

### Boolean Expressions

Boolean expressions also follow a prefix structure for relational operators.

```ebnf
<bexpr>      ::= <relop> <expr> <expr>
               | && <bexpr> <bexpr>   /* Logic AND (Part 2) */
               | || <bexpr> <bexpr>   /* Logic OR (Part 2) */
<relop>      ::= == | != | < | > | <= | >=
```

### Expression Lists

Used for `print` and n-ary operators.

```ebnf
<exprlist>   ::= <expr> <exprlistp>
<exprlistp>  ::= , <expr> <exprlistp> 
               | epsilon
```

## Tokens

- `ID`: Identifiers (starts with letter/underscore, alphanumeric)
- `NUM`: Integer numbers
- `print`, `while`, `do`, `conditional`, `case`, `default`, `break`, `user`: Keywords
- `+`, `-`, `*`, `/`: Arithmetic Operators
- `:=`: Assignment
- `;`: Statement terminator
- `(`, `)`, `[`, `]`, `{`, `}`: Delimiters
