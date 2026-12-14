/**
 * The 3 x 3 Tic Tac Toe board. Knows what is in every square and can tell whether a player
 * has three in a row, or whether the board is full. It knows nothing about whose turn it is.
 */
public class TTTBoard
{
    /** Number of rows and columns. */
    public static final int SIZE = 3;

    private final Mark[][] cells = new Mark[SIZE][SIZE];

    /** Creates an empty board. */
    public TTTBoard()
    {
        clear();
    }

    private void checkBounds(int row, int col)
    {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE)
        {
            throw new IllegalArgumentException("no such square: row " + row + ", col " + col);
        }
    }

    /**
     * @param row the row, 0 to 2
     * @param col the column, 0 to 2
     * @return what is in that square
     * @throws IllegalArgumentException if the square is off the board
     */
    public Mark getMark(int row, int col)
    {
        checkBounds(row, col);
        return cells[row][col];
    }

    /**
     * @param row the row, 0 to 2
     * @param col the column, 0 to 2
     * @return true if nothing has been played in that square
     * @throws IllegalArgumentException if the square is off the board
     */
    public boolean isEmpty(int row, int col)
    {
        return getMark(row, col) == Mark.EMPTY;
    }

    /**
     * Puts a mark in a square if the square is empty.
     *
     * @param mark X or O
     * @param row  the row, 0 to 2
     * @param col  the column, 0 to 2
     * @return true if the mark was placed, false if the square was already taken
     * @throws IllegalArgumentException if the square is off the board or the mark is EMPTY
     */
    public boolean place(Mark mark, int row, int col)
    {
        checkBounds(row, col);
        if (mark == Mark.EMPTY)
        {
            throw new IllegalArgumentException("cannot place EMPTY; use clear()");
        }
        if (cells[row][col] != Mark.EMPTY)
        {
            return false;
        }
        cells[row][col] = mark;
        return true;
    }

    /** Empties every square. */
    public void clear()
    {
        for (int r = 0; r < SIZE; r++)
        {
            for (int c = 0; c < SIZE; c++)
            {
                cells[r][c] = Mark.EMPTY;
            }
        }
    }

    /** @return true if every square has a mark */
    public boolean isFull()
    {
        for (int r = 0; r < SIZE; r++)
        {
            for (int c = 0; c < SIZE; c++)
            {
                if (cells[r][c] == Mark.EMPTY)
                {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * @param mark X or O
     * @return true if that player has three in a row, in a column or on a diagonal
     */
    public boolean isWin(Mark mark)
    {
        return isRowWin(mark) || isColumnWin(mark) || isDiagonalWin(mark);
    }

    private boolean isRowWin(Mark m)
    {
        for (int r = 0; r < SIZE; r++)
        {
            if (cells[r][0] == m && cells[r][1] == m && cells[r][2] == m)
            {
                return true;
            }
        }
        return false;
    }

    private boolean isColumnWin(Mark m)
    {
        for (int c = 0; c < SIZE; c++)
        {
            if (cells[0][c] == m && cells[1][c] == m && cells[2][c] == m)
            {
                return true;
            }
        }
        return false;
    }

    private boolean isDiagonalWin(Mark m)
    {
        return (cells[0][0] == m && cells[1][1] == m && cells[2][2] == m)
                || (cells[0][2] == m && cells[1][1] == m && cells[2][0] == m);
    }

    /** @return true if the board is full and neither player has won */
    public boolean isTie()
    {
        return isFull() && !isWin(Mark.X) && !isWin(Mark.O);
    }

    /** @return the board drawn as three lines of text, for debugging */
    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < SIZE; r++)
        {
            for (int c = 0; c < SIZE; c++)
            {
                sb.append(cells[r][c] == Mark.EMPTY ? "." : cells[r][c].getSymbol());
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
