import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

/**
 * Tic Tac Toe for two players on one computer (Java Swing).
 * Same colours and layout as the original Eclipse project.
 */
public class TicTacToe {
    private static final Color SQUARE = new Color(51, 255, 204);
    private static final Color X_COLOR = new Color(153, 0, 0);
    private static final Color O_COLOR = Color.WHITE;
    private static final Color WIN_COLOR = new Color(255, 215, 0);
    private static final Color BORDER = new Color(0, 0, 160);
    private static final Font MARK_FONT = new Font("Tahoma", Font.BOLD, 85);
    private static final Font LABEL_FONT = new Font("Tahoma", Font.BOLD, 24);
    private static final Font SCORE_FONT = new Font("Tahoma", Font.BOLD, 36);
    private static final Font BUTTON_FONT = new Font("Tahoma", Font.BOLD, 25);

    private final JFrame frame = new JFrame("<<<======TIC TAC TOE======>>>");
    private final Board board = new Board();
    private final JButton[] squares = new JButton[9];
    private final JLabel scoreX = scoreLabel(X_COLOR);
    private final JLabel scoreO = scoreLabel(O_COLOR);
    private final JLabel status = new JLabel("", SwingConstants.CENTER);
    private int xWins = 0;
    private int oWins = 0;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new TicTacToe().frame.setVisible(true));
    }

    public TicTacToe() {
        frame.setBounds(475, 150, 400, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel grid = new JPanel(new GridLayout(5, 3, 2, 2));
        grid.setBorder(new LineBorder(new Color(128, 128, 255), 3, true));

        for (int i = 0; i < 9; i++) {
            final int square = i;
            JButton button = new JButton("");
            button.setBackground(SQUARE);
            button.setFont(MARK_FONT);
            button.setFocusPainted(false);
            button.addActionListener(e -> play(square));
            squares[i] = button;
            grid.add(cell(button));
        }

        grid.add(cell(nameLabel("PLAYER X", X_COLOR)));
        grid.add(cell(scoreX));
        grid.add(cell(actionButton("RESET", e -> confirmReset())));
        grid.add(cell(nameLabel("PLAYER O", O_COLOR)));
        grid.add(cell(scoreO));
        grid.add(cell(actionButton("EXIT", e -> confirmExit())));

        status.setFont(new Font("Tahoma", Font.BOLD, 16));
        status.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        frame.getContentPane().setLayout(new BorderLayout());
        frame.getContentPane().add(grid, BorderLayout.CENTER);
        frame.getContentPane().add(status, BorderLayout.SOUTH);
        refresh();
    }

    private void play(int square) {
        if (!board.play(square)) {
            return; // square taken or game already over
        }
        refresh();
        if (board.winner() != Board.EMPTY) {
            if (board.winner() == 'X') xWins++; else oWins++;
            refresh();
            JOptionPane.showMessageDialog(frame, " " + board.winner() + " Won !", "Tic Tac Toe",
                    JOptionPane.INFORMATION_MESSAGE);
        } else if (board.isDraw()) {
            JOptionPane.showMessageDialog(frame, " Draw ! ", "Tic Tac Toe", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void refresh() {
        int[] line = board.winningLine();
        for (int i = 0; i < 9; i++) {
            char mark = board.get(i);
            squares[i].setText(mark == Board.EMPTY ? "" : String.valueOf(mark));
            squares[i].setForeground(mark == 'X' ? X_COLOR : O_COLOR);
            squares[i].setBackground(SQUARE);
        }
        if (line != null) {
            for (int i : line) squares[i].setBackground(WIN_COLOR);
        }
        scoreX.setText(String.valueOf(xWins));
        scoreO.setText(String.valueOf(oWins));
        if (board.winner() != Board.EMPTY) {
            status.setText(board.winner() + " won! Press RESET to play again.");
        } else if (board.isDraw()) {
            status.setText("Draw! Press RESET to play again.");
        } else {
            status.setText("Turn: " + board.turn());
        }
    }

    /** Clears the board and keeps the scores. */
    private void confirmReset() {
        if (ask("Are you sure you want to Reset the game !")) {
            board.reset();
            refresh();
        }
    }

    private void confirmExit() {
        if (ask("Are you sure you want to exit !")) {
            System.exit(0);
        }
    }

    private boolean ask(String question) {
        return JOptionPane.showConfirmDialog(frame, question, "Tic Tac Toe",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    private static JPanel cell(java.awt.Component content) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new LineBorder(BORDER, 1, true));
        panel.add(content, BorderLayout.CENTER);
        return panel;
    }

    private static JLabel nameLabel(String text, Color color) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setOpaque(true);
        label.setBackground(SQUARE);
        label.setForeground(color);
        label.setFont(LABEL_FONT);
        return label;
    }

    private static JLabel scoreLabel(Color color) {
        JLabel label = nameLabel("0", color);
        label.setFont(SCORE_FONT);
        return label;
    }

    private static JButton actionButton(String text, java.awt.event.ActionListener action) {
        JButton button = new JButton(text);
        button.setBackground(X_COLOR);
        button.setForeground(Color.WHITE);
        button.setFont(BUTTON_FONT);
        button.addActionListener(action);
        return button;
    }
}
