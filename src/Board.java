/**
 * Tic Tac Toe rules, kept apart from the window so they can be tested.
 * Squares are numbered 0-8, left to right, top to bottom.
 */
public class Board {
    public static final char EMPTY = ' ';

    private static final int[][] LINES = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8},   // rows
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8},   // columns
        {0, 4, 8}, {2, 4, 6}               // diagonals
    };

    private final char[] squares = new char[9];
    private char turn = 'X';
    private char winner = EMPTY;
    private int[] winningLine = null;

    public Board() {
        reset();
    }

    /** Clear the board. X always starts. */
    public final void reset() {
        java.util.Arrays.fill(squares, EMPTY);
        turn = 'X';
        winner = EMPTY;
        winningLine = null;
    }

    /**
     * Put the current player's mark on a square.
     * Returns false and changes nothing if the square is taken or the game is over.
     */
    public boolean play(int square) {
        if (square < 0 || square > 8 || squares[square] != EMPTY || isOver()) {
            return false;
        }
        squares[square] = turn;
        checkWinner();
        if (!isOver()) {
            turn = (turn == 'X') ? 'O' : 'X';
        }
        return true;
    }

    private void checkWinner() {
        for (int[] line : LINES) {
            char a = squares[line[0]];
            if (a != EMPTY && a == squares[line[1]] && a == squares[line[2]]) {
                winner = a;
                winningLine = line.clone();
                return;
            }
        }
    }

    public char get(int square) { return squares[square]; }
    public char turn() { return turn; }
    /** 'X', 'O', or EMPTY if nobody has won yet. */
    public char winner() { return winner; }
    /** The three winning squares, or null. */
    public int[] winningLine() { return winningLine == null ? null : winningLine.clone(); }

    public boolean isDraw() {
        if (winner != EMPTY) return false;
        for (char c : squares) if (c == EMPTY) return false;
        return true;
    }

    public boolean isOver() { return winner != EMPTY || isDraw(); }
}
