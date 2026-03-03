import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeFrame extends JFrame implements ActionListener {
    JButton[][] board = new JButton[3][3];
    char currentPlayer = 'X';
    int moves = 0;

    public TicTacToeFrame() {
        setTitle("Tic Tac Toe");
        setSize(300, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(3, 3));

        // make 3x3 grid of buttons
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = new JButton("");
                board[i][j].setFont(new Font("Arial", Font.BOLD, 40));
                board[i][j].addActionListener(this);
                panel.add(board[i][j]);
            }
        }

        JButton quitBtn = new JButton("Quit");
        quitBtn.addActionListener(e -> System.exit(0));

        add(panel, BorderLayout.CENTER);
        add(quitBtn, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton btn = (JButton) e.getSource();

        if (!btn.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "That spot is already taken!");
            return;
        }

        btn.setText(String.valueOf(currentPlayer));
        moves++;

        if (checkWin()) {
            JOptionPane.showMessageDialog(this, "Player " + currentPlayer + " wins!");
            int option = JOptionPane.showConfirmDialog(this, "Play again?", "Tic Tac Toe", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                resetBoard();
            } else {
                System.exit(0);
            }
            return;
        }

        if (moves == 9) {
            JOptionPane.showMessageDialog(this, "It's a tie!");
            int option = JOptionPane.showConfirmDialog(this, "Play again?", "Tic Tac Toe", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                resetBoard();
            } else {
                System.exit(0);
            }
            return;
        }

        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            if (same(board[i][0], board[i][1], board[i][2])) return true;
            if (same(board[0][i], board[1][i], board[2][i])) return true;
        }
        return (same(board[0][0], board[1][1], board[2][2]) ||
                same(board[0][2], board[1][1], board[2][0]));
    }

    boolean same(JButton a, JButton b, JButton c) {
        String s = a.getText();
        return !s.equals("") && s.equals(b.getText()) && s.equals(c.getText());
    }

    void resetBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j].setText("");
        currentPlayer = 'X';
        moves = 0;
    }
}
