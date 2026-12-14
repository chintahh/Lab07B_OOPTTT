/**
 * The rules of a game of Tic Tac Toe: X goes first, the players alternate, and the game ends
 * when someone has three in a row or the board is full. Has no user interface code.
 */
public class TTTGame
{
    /** What happened when a player tried to move. */
    public enum MoveResult
    {
        /** The move was not allowed (square taken, or the game is already over). */
        INVALID,
        /** The move was made and the game goes on with the other player. */
        CONTINUE,
        /** The move was made and the player who made it won. */
        WIN,
        /** The move was made, the board is full, and nobody won. */
        TIE
    }

    private final TTTBoard board = new TTTBoard();
    private Mark currentPlayer = Mark.X;
    private Mark winner = Mark.EMPTY;
    private boolean over = false;

    /** @return the board (the game keeps the only board; do not replace its contents directly) */
    public TTTBoard getBoard()
    {
        return board;
    }

    /**
     * @return the player whose turn it is; after a win this is the winner,
     *         and after a tie it is the player who made the last move
     */
    public Mark getCurrentPlayer()
    {
        return currentPlayer;
    }

    /** @return X or O if that player has won, otherwise EMPTY */
    public Mark getWinner()
    {
        return winner;
    }

    /** @return true if the game ended in a win or a tie */
    public boolean isOver()
    {
        return over;
    }

    /**
     * The current player tries to mark a square.
     *
     * @param row the row, 0 to 2
     * @param col the column, 0 to 2
     * @return INVALID if the game is over or the square is taken; otherwise CONTINUE, WIN or TIE
     * @throws IllegalArgumentException if the square is off the board
     */
    public MoveResult play(int row, int col)
    {
        if (over || !board.place(currentPlayer, row, col))
        {
            return MoveResult.INVALID;
        }
        if (board.isWin(currentPlayer))
        {
            winner = currentPlayer;
            over = true;
            return MoveResult.WIN;
        }
        if (board.isFull())
        {
            over = true;
            return MoveResult.TIE;
        }
        currentPlayer = currentPlayer.opposite();
        return MoveResult.CONTINUE;
    }

    /** Starts a new game: empty board, X to move. */
    public void reset()
    {
        board.clear();
        currentPlayer = Mark.X;
        winner = Mark.EMPTY;
        over = false;
    }
}
