# Tic Tac Toe (Java Swing)

A two-player Tic Tac Toe game for one computer, first made as a university mini project in Eclipse.

- X always starts. The bottom line shows whose turn it is.
- A taken square can't be changed, and the board locks once someone wins.
- The winning line lights up in gold, and the score for each player goes up.
- **RESET** clears the board and keeps the scores. **EXIT** closes the game.

## Run it

You need Java 8 or newer.

```bash
javac -d out src/*.java
java -cp out TicTacToe
```

In Eclipse: import the folder, mark `src` as a source folder and run `TicTacToe`.

## Tests

```bash
javac -d out src/*.java test/*.java
java -ea -cp out BoardTest
```

## Files

| File | What it is |
| --- | --- |
| `src/Board.java` | The game rules: moves, turns, wins and draws |
| `src/TicTacToe.java` | The window, buttons and scores |
| `test/BoardTest.java` | 13 checks on the rules, no libraries needed |
