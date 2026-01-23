# Psimple Translator (Example 4.1)

This directory contains the implementation of the **Psimple** translator, as described in Section 4.1 of the Project Brief.

## Overview

**Psimple** is a simplified version of Language P, used to demonstrate Syntax-Directed Translation (SDT) to JVM Bytecode.

## Grammar (Psimple)

```ebnf
<prog>     ::= <statlist> EOF
<statlist> ::= <stat> <statlistp>
<stat>     ::= print [ <expr> ]
             | conditional ( <bexpr> ) do <stat>
             | { <statlist> }
...
```

(See Factored Grammar in `Simple_translator.java` implementation)

## Usage

Run with:

```sh
make run
```

This will generate `Output.j` based on `infix_test_p.lft`.
