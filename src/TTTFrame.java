import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * The Tic Tac Toe window. It only shows the game and passes the player's clicks on to the
 * TTTGame; every rule lives in TTTGame and TTTBoard.
 */
public class TTTFrame extends JFrame
{
    private final TTTGame game = new TTTGame();
    private final TTTTileButton[][] tiles = new TTTTileButton[TTTBoard.SIZE][TTTBoard.SIZE];
    private final JLabel statusLabel = new JLabel("", SwingConstants.CENTER);

    public TTTFrame()
    {
        super("Tic Tac Toe");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter()
        {
            @Override
            public void windowClosing(WindowEvent e)
            {
                confirmQuit();
            }
        });

        setLayout(new BorderLayout(8, 8));
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        statusLabel.setFont(statusLabel.getFont().deriveFont(Font.BOLD, 16f));
        add(statusLabel, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(TTTBoard.SIZE, TTTBoard.SIZE, 4, 4));
        for (int r = 0; r < TTTBoard.SIZE; r++)
        {
            for (int c = 0; c < TTTBoard.SIZE; c++)
            {
                tiles[r][c] = new TTTTileButton(r, c);
                tiles[r][c].addActionListener(e -> handleMove((TTTTileButton) e.getSource()));
                grid.add(tiles[r][c]);
            }
        }
        add(grid, BorderLayout.CENTER);

        JButton quitButton = new JButton("Quit");
        quitButton.addActionListener(e -> confirmQuit());
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.add(quitButton);
        add(bottom, BorderLayout.SOUTH);

        updateStatus();
        pack();
        setLocationRelativeTo(null);
    }

    /** Hands the click to the game and shows what happened. */
    private void handleMove(TTTTileButton tile)
    {
        Mark mover = game.getCurrentPlayer();
        TTTGame.MoveResult result = game.play(tile.getRow(), tile.getCol());

        if (result == TTTGame.MoveResult.INVALID)
        {
            JOptionPane.showMessageDialog(this, "That square is already taken. Pick another one.",
                    "Illegal Move", JOptionPane.WARNING_MESSAGE);
            return;
        }

        tile.setMark(mover);
        switch (result)
        {
            case WIN:
                statusLabel.setText(mover.getSymbol() + " wins!");
                showResultAndAskPlayAgain(mover.getSymbol() + " wins!");
                break;
            case TIE:
                statusLabel.setText("It's a tie!");
                showResultAndAskPlayAgain("It's a tie!");
                break;
            default:
                updateStatus();
        }
    }

    private void showResultAndAskPlayAgain(String message)
    {
        JOptionPane.showMessageDialog(this, message, "Game Over", JOptionPane.INFORMATION_MESSAGE);
        int answer = JOptionPane.showConfirmDialog(this, "Play again?", "Tic Tac Toe",
                JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION)
        {
            resetBoard();
        }
        else
        {
            System.exit(0);
        }
    }

    private void resetBoard()
    {
        game.reset();
        for (TTTTileButton[] row : tiles)
        {
            for (TTTTileButton tile : row)
            {
                tile.clear();
            }
        }
        updateStatus();
    }

    private void updateStatus()
    {
        statusLabel.setText(game.getCurrentPlayer().getSymbol() + "'s turn");
    }

    private void confirmQuit()
    {
        int answer = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?",
                "Quit", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION)
        {
            System.exit(0);
        }
    }
}
