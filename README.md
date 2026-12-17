# Knight's Tour — Semester Project

Name(s): Matthew B and Kuba L

## Overview
Describe your program and its primary data structures. Which part of the work is yours versus provided?

The project presents a challenge where you need to move a knight to every square on a board without repeating the same square once. The program uses graphics to allow the player to choose what square by clicking. The primary data structure we used is a 2D integer array as that allows us to store a value 0 or 1 if a position on the board has been visited or not. Most of our work was done in KnightTourGame.java where we implemented all the methods and the only thing given were the declerations of the methods, variables, and imports. We also added some methods in KnightPosition to help with getting values and checks that were better off left in that class.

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

Start at (0,0) and was able to move to (2,1). The click moved the knight and made the square behind it inaccessible. And when I tried to click (2,2) after it did not let me move only lets possible knight moves. Clicking (0,0) again did not work because the square has already been visited and after clickin (2,0) there was no way to go out of bounds.

- Undo on an empty board, undo after several moves, then reuse the undone square.

Nothing changed when I tried to undo on the empty board. When undoing after a few moves it moved me back 1 turn at a time and allows me to move back to the square I was just at. 

- Load `partial_5.txt`, `invalid_5.txt`, `duplicate_5.txt`, and `data_full_5.txt`; confirm failed imports leave the current board unchanged.

Loading in the data_full_5 loaded in a fully complete route on the 5x5 board, the invalid_5 resulted in a error message about it failing, and it left the board unchanged. Then the duplicate_5 also failed, showed an error message and didn't change the board, and partial_5 correctly loaded in only 4 moves in the text file.

- Status for READY, IN PROGRESS, STUCK, and TOUR COMPLETE (if the sample full tour works).

Ready means that the board is empty. In Progress means that the knight has made a move and still has at least one move on the board. Stuck means that the knight has made a move, has no legal move, and has not visited every square. Tour Complete means that the knight went to every square. Our code worked.

- Explain that a 5x5 tour has 25 visits and that a complete OPEN tour need not return to its starting square.

A complete 5x5 tour has 25 squares and you need to visit every square once. Complete does not need the knight to go back to the starting square at the end. This part of the idea is the OPEN part where you can end the game on a different square from the one you started on. Our program just checks if a player has visited every square once and if so they win.

## Meaningful extension (5 points)
Explain what you implemented, why it is substantial, and how you tested it. If your extension solves tours, explain any starting-position or board-size limitations.

We implemented a solver that can solve the board and it uses a method recSolve() which is recursive to look for possible routes and then if its a dead end it can undo to look for another route. It also has logic of prioritizing moves with the least amount of moves possible after it which is found in the sortedMoves(). This solver is not just a solver but also has a button UI which when clicked by the user gives a solution to them on the board. This allows the user to learn how to solve the game when they get stuck. Testing consisted of changing the size of the board and making sure that the solver was able to find a route that worked.

## Partner contributions (if applicable)
Me and Kuba both worked on the 6 main methods in class together, and finished them there. Then today, or rather on Wednesday we hopped on a call and used screensharing so that I could work on the extension and he could offer ideas and how to fix code, allowing us to complete it relatively quickly, so we had roughly equal amounts of work.

## Sources / academic integrity
We didn't really use any outside sources, for most of the code, like for example something like the added button we just looked through the code already there and just copied it to make another button. However, we did search stuff up to learn more about the knight's tour and also Warnsdorff's rule so that we could complete the extension, and found this wikipedia page which explained it pretty well: https://en.wikipedia.org/wiki/Knight%27s_tour.
