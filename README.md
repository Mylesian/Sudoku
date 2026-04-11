Sudoku App

Myles Godfrey

Sudoku window application

Features:
- Fully solvable board every time
- Difficulty selector
- Notes in each square
- Highlighting squares
- Differentiating between locked and inputted numbers
- Ending screen when you win

How To Run:
- Download all the files in the repo (minus this README and design.docx)
- Run the main function in the App.class (or the decompiled App.java) file

Board Generation:
- Arraydeque to store each state of the board (using BoardState class)
- Randomly assign values to each square, barring values already used in the row/column/sector
- If a value results in a dead end in generation, go back a step and remove it from the pool

File List:
- App.java
- Board.java
- BoardState.java
- Game.java
- Sector.java
- Square.java
