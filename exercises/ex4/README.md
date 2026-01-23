# Exercise 4: Code Generation

Translator from Language P to Jasmin Assembly.

## Contents

- **Part 0**: Simple Translator (Basic arithmetic).
- **Part 1**: Full Translator (Control flow, Variables).
- **Part 2**: Extended Translator (Boolean logic).

## Usage

1. Compile:

   ```sh
   javac -sourcepath . exercises/ex4/part1/Translator.java
   ```

2. Run:

   ```sh
   java exercises.ex4.part1.Translator [input_file]
   ```

3. Assemble Output:

   ```sh
   java -jar lib/jasmin.jar Output.j
   ```
