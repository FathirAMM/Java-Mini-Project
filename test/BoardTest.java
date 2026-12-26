/** Plain-Java tests for Board, no libraries needed. Run with: java -ea -cp out BoardTest */
public class BoardTest {
    private static int passed = 0;

    private static void check(boolean ok, String name) {
        if (!ok) throw new AssertionError("FAILED: " + name);
        passed++;
    }

    private static Board playAll(int... moves) {
        Board b = new Board();
        for (int m : moves) b.play(m);
        return b;
    }

    public static void main(String[] args) {
        Board b = new Board();
        check(b.turn() == 'X', "X starts");
        check(b.play(4), "can play an empty square");
        check(b.turn() == 'O', "turns swap");
        check(!b.play(4), "cannot play a taken square");
        check(b.get(4) == 'X' && b.turn() == 'O', "taken square unchanged and turn kept");

        b = playAll(0, 3, 1, 4, 2);               // X takes the top row
        check(b.winner() == 'X', "X wins top row");
        check(java.util.Arrays.equals(b.winningLine(), new int[]{0, 1, 2}), "winning line reported");
        check(!b.play(8), "no moves after a win");

        b = playAll(0, 2, 1, 4, 8, 6);             // O takes the 2-4-6 diagonal
        check(b.winner() == 'O', "O wins diagonal");

        b = playAll(0, 1, 2, 4, 3, 5, 7, 6, 8);    // full board, nobody wins
        check(b.isDraw() && b.isOver() && b.winner() == Board.EMPTY, "draw detected");

        b = playAll(0, 3, 1, 4, 6, 5);             // O fills the middle row on the last square
        check(b.winner() == 'O' && !b.isDraw(), "win is not counted as draw");

        b.reset();
        check(b.winner() == Board.EMPTY && b.turn() == 'X' && b.get(0) == Board.EMPTY, "reset clears");
        check(!new Board().play(9) && !new Board().play(-1), "out of range ignored");

        System.out.println("All " + passed + " checks passed.");
    }
}
