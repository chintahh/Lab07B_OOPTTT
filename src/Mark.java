/**
 * What can be in one square of the Tic Tac Toe board.
 */
public enum Mark
{
    X("X"), O("O"), EMPTY(" ");

    private final String symbol;

    Mark(String symbol)
    {
        this.symbol = symbol;
    }

    /** @return the text shown for this mark ("X", "O" or a space) */
    public String getSymbol()
    {
        return symbol;
    }

    /**
     * @return the other player's mark
     * @throws IllegalStateException if this mark is EMPTY, which has no opposite
     */
    public Mark opposite()
    {
        switch (this)
        {
            case X: return O;
            case O: return X;
            default: throw new IllegalStateException("EMPTY has no opposite");
        }
    }
}
