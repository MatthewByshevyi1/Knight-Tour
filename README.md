# Knight's Tour — Semester Project

Name(s):

## Overview
Describe your program and its primary data structures. Which part of the work is yours versus provided?

## Run
From the directory containing the .java files:

```text
javac *.java
java KnightTourMain 5
```

The GUI starts with an empty board; click any square to start. You can try a 6x6 board with `java KnightTourMain 6`.
Use **Load route** to select sample route files in `data/` (5x5 files require a 5x5 board).

## Testing (required)
List your actual inputs, actions, expected results, and what happened. Include at least:
- A legal knight move, an illegal diagonal or horizontal move, an out-of-bounds move (via code), and an already-visited square.
- Undo on an empty board, undo after several moves, then reuse the undone square.
- Load `partial_5.txt`, `invalid_5.txt`, `duplicate_5.txt`, and `data_full_5.txt`; confirm failed imports leave the current board unchanged.
- Status for READY, IN PROGRESS, STUCK, and TOUR COMPLETE (if the sample full tour works).
- Explain that a 5x5 tour has 25 visits and that a complete OPEN tour need not return to its starting square.

## Meaningful extension (5 points)
Explain what you implemented, why it is substantial, and how you tested it. If your extension solves tours, explain any starting-position or board-size limitations.

## Partner contributions (if applicable)
Describe specifically what each partner designed, implemented, and tested. Both students should understand the core.

## Sources / academic integrity
Cite any permitted reference material or external resource. AI-generated code and previously completed projects are not permitted; the supplied starter is allowed.
