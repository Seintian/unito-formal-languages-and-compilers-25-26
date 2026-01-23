# Pedagogy & Context — Deep Dive

This document explains the educational goals, exercise progression, and how the project maps to classical compiler education.

_File: course README + `GRAMMAR.md` — use study files as guided reading_

---

## Enhanced study notes

Learning objectives:

- Articulate the intended learning progression for students using the exercises.
- Use the study files as a checklist to prepare short lab reports mapping inputs → tokens → parse → Jasmin.
- Prioritize which exercises to run for maximal conceptual learning in minimal time.

Quick exercises:

1. Complete the full pipeline for one small program: run lexer, run parser, generate `.j`, assemble with Jasmin and run the `.class`; write a one-page lab report.  
2. Prepare a short comparison (bullet list) showing differences between automated vs hand-coded lexers/parsers.  
3. Create a 1-week study schedule selecting 3–4 exercises that cover all major phases.

References and pointers:

- Course references: Aho et al., Jasmin docs, `GRAMMAR.md` and repo `exercises/` examples.

Back to index: [STUDY_BRIEF.md](../STUDY_BRIEF.md)

## Educational progression and pedagogy

- The repo follows a standard pedagogical sequence: DFA design → lexical analysis → parsing (CFG/SDT) → code generation.
- Each exercise incrementally increases complexity, enabling students to implement and observe each compiler phase separately.
- Emphasis is on hand-coded implementations rather than generated tools to reinforce understanding of algorithms.

## Learning outcomes expected

- Understand conversion between regex and automata, and implement DFAs for token-level recognition.
- Implement a deterministic lexer and a recursive-descent parser for a context-free grammar.
- Apply syntax-directed translation to emit stack-based code and reason about stack/local limits.
- Manage symbol tables, labels, and simple semantic checks.

## Relation to canonical texts and references

- The course aligns with concepts from Aho, Sethi, Ullman (the Dragon Book) and other standard compiler textbooks, focusing on practical implementation.
- Jasmin and JVM bytecode are used as a real target to illustrate low-level code generation and runtime behavior.

## Recommended pedagogical exercises

1. Complete each exercise in sequence, verifying outputs and observing how each stage transforms program text.
2. Write short lab reports describing how a sample input is transformed step-by-step from characters → tokens → parse tree → Jasmin instructions → bytecode execution.
3. Use the study files in `study/` as a checklist and write short answers to the interrogation checklist for each bullet.

---

_File: course README + `GRAMMAR.md` — use study files as guided reading_
