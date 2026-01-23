# Exercise 4.2: Extensions for Boolean Logic (Language P)

## Overview

This exercise extends the **Language P Translator** (from Exercise 4.1) to support logical conjunction (`&&`) and disjunction (`||`) operators within boolean expressions.

These operators are implemented using **prefix notation** and **short-circuit evaluation** (similar to Java's `&&` and `||`), meaning the second operand is evaluated only if necessary.

## Extended Grammar

The grammar for boolean expressions (`<bexpr>`) is extended as follows:

```
<bexpr> ::= && <bexpr> <bexpr>
          | || <bexpr> <bexpr>
          | <relop> <expr> <expr>
```

Example constructs:

- `&& > x 0 < x 10`  (Equivalent to `x > 0 && x < 10`)
- `|| < x 5 > x 20`  (Equivalent to `x < 5 || x > 20`)

## Implementation Details (SDT)

The `bexpr` function in `Translator.java` handles these operators using control flow labels to implement short-circuiting.

### SDT for Boolean Expressions (`bexpr(ltrue, lfalse)`)

The boolean expression parser takes two inherited labels:

- `ltrue`: Jump here if the expression evaluates to **true**.
- `lfalse`: Jump here if the expression evaluates to **false**.

#### Conjunction (`&&`)

Short-circuit logic: If the first operand is false, jump to `lfalse` immediately. If true, check the second operand.

```java
// && <bexpr1> <bexpr2>
match(AND);
int lnext = newLabel();
bexpr(lnext, lfalse); // If first is true, go to check second (lnext)
emitLabel(lnext);
bexpr(ltrue, lfalse); // If second is true, whole expr is true
```

#### Disjunction (`||`)

Short-circuit logic: If the first operand is true, jump to `ltrue` immediately. If false, check the second operand.

```java
// || <bexpr1> <bexpr2>
match(OR);
int lnext = newLabel();
bexpr(ltrue, lnext); // If first is false, go to check second (lnext)
emitLabel(lnext);
bexpr(ltrue, lfalse); // If second is true, whole expr is true
```

## Usage

### Compilation

The project relies on support classes from Exercise 4.0.

```sh
javac -cp ".;../4.0" Translator.java
```

*Or use the provided `Makefile`:* `make run`

### Execution

Run the logic test file:

```sh
java -cp ".;../4.0" Translator
```

*(Defaults to reading `test_p_logic.lft`)*

### Example Input (`test_p_logic.lft`)

```text
/* Logic Test */
x := 10;
conditional [
    case ( || < x 10 && > x 5 <= x 20 ) do print[100]
    case ( && > x 0 < x 100 ) do print[200]
]
default print[300]
```

### Example Output (`Output.j`)

```jasmine
.class public Output 
.super java/lang/Object

.method public <init>()V
 aload_0
 invokenonvirtual java/lang/Object/<init>()V
 return
.end method

.method public static print(I)V
 .limit stack 2
 getstatic java/lang/System/out Ljava/io/PrintStream;
 iload_0 
 invokestatic java/lang/Integer/toString(I)Ljava/lang/String;
 invokevirtual java/io/PrintStream/println(Ljava/lang/String;)V
 return
.end method

.method public static read()I
 .limit stack 3
 new java/util/Scanner
 dup
 getstatic java/lang/System/in Ljava/io/InputStream;
 invokespecial java/util/Scanner/<init>(Ljava/io/InputStream;)V
 invokevirtual java/util/Scanner/next()Ljava/lang/String;
 invokestatic java/lang/Integer.parseInt(Ljava/lang/String;)I
 ireturn
.end method

.method public static run()V
 .limit stack 1024
 .limit locals 256
 ldc 10
 istore 0
 iload 0
 ldc 10
 if_icmplt L2
 goto L3
L3:
 iload 0
 ldc 5
 if_icmpgt L4
 goto L1
L4:
 iload 0
 ldc 20
 if_icmple L2
 goto L1
L2:
 ldc 100
 invokestatic Output/print(I)V
L1:
 iload 0
 ldc 0
 if_icmpgt L7
 goto L5
L7:
 iload 0
 ldc 100
 if_icmplt L6
 goto L5
L6:
 ldc 200
 invokestatic Output/print(I)V
L5:
 ldc 300
 invokestatic Output/print(I)V
L0:
 return
.end method

.method public static main([Ljava/lang/String;)V
 invokestatic Output/run()V
 return
.end method
```

### Equivalent Java Code (Decompiled using Jasmine)

```java
// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class Output {
    public Output() {
    }

    public static void print(int var0) {
        System.out.println(Integer.toString(var0));
    }

    public static int read() {
        return Integer.parseInt((new Scanner(System.in)).next());
    }

    public static void run() {
        byte var0 = 10;
        if (var0 < 10 || var0 > 5 && var0 <= 20) {
            print(100);
        }

        if (var0 > 0 && var0 < 100) {
            print(200);
        }

        print(300);
    }

    public static void main(String[] var0) {
        run();
    }
}
```
