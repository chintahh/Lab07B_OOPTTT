import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TTTBoardTest
{
    private TTTBoard board;

    @Before
    public void setUp()
    {
        board = new TTTBoard();
    }

    private void put(Mark m, int... rowCol)
    {
        for (int i = 0; i < rowCol.length; i += 2)
        {
            assertTrue(board.place(m, rowCol[i], rowCol[i + 1]));
        }
    }

    @Test
    public void testNewBoardIsEmpty()
    {
        for (int r = 0; r < 3; r++)
        {
            for (int c = 0; c < 3; c++)
            {
                assertTrue(board.isEmpty(r, c));
                assertEquals(Mark.EMPTY, board.getMark(r, c));
            }
        }
        assertFalse(board.isFull());
        assertFalse(board.isWin(Mark.X));
        assertFalse(board.isWin(Mark.O));
        assertFalse(board.isTie());
    }

    @Test
    public void testPlaceAndGetMark()
    {
        assertTrue(board.place(Mark.X, 1, 2));
        assertEquals(Mark.X, board.getMark(1, 2));
        assertFalse(board.isEmpty(1, 2));
    }

    @Test
    public void testPlaceOnTakenSquareIsRefusedAndKeepsOldMark()
    {
        board.place(Mark.X, 0, 0);
        assertFalse(board.place(Mark.O, 0, 0));
        assertEquals(Mark.X, board.getMark(0, 0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPlaceOffBoardRejected()
    {
        board.place(Mark.X, 3, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetMarkNegativeIndexRejected()
    {
        board.getMark(0, -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPlaceEmptyRejected()
    {
        board.place(Mark.EMPTY, 0, 0);
    }

    @Test
    public void testEveryRowWins()
    {
        for (int r = 0; r < 3; r++)
        {
            board.clear();
            put(Mark.X, r, 0, r, 1, r, 2);
            assertTrue("row " + r, board.isWin(Mark.X));
            assertFalse(board.isWin(Mark.O));
        }
    }

    @Test
    public void testEveryColumnWins()
    {
        for (int c = 0; c < 3; c++)
        {
            board.clear();
            put(Mark.O, 0, c, 1, c, 2, c);
            assertTrue("col " + c, board.isWin(Mark.O));
            assertFalse(board.isWin(Mark.X));
        }
    }

    @Test
    public void testBothDiagonalsWin()
    {
        put(Mark.X, 0, 0, 1, 1, 2, 2);
        assertTrue(board.isWin(Mark.X));
        board.clear();
        put(Mark.X, 0, 2, 1, 1, 2, 0);
        assertTrue(board.isWin(Mark.X));
    }

    @Test
    public void testTwoInARowIsNotAWin()
    {
        put(Mark.X, 0, 0, 0, 1);
        assertFalse(board.isWin(Mark.X));
    }

    @Test
    public void testMixedLineIsNotAWin()
    {
        put(Mark.X, 0, 0, 0, 2);
        put(Mark.O, 0, 1);
        assertFalse(board.isWin(Mark.X));
        assertFalse(board.isWin(Mark.O));
    }

    @Test
    public void testTie()
    {
        // X O X
        // X O O
        // O X X
        put(Mark.X, 0, 0, 0, 2, 1, 0, 2, 1, 2, 2);
        put(Mark.O, 0, 1, 1, 1, 1, 2, 2, 0);
        assertTrue(board.isFull());
        assertTrue(board.isTie());
    }

    @Test
    public void testFullBoardWithWinnerIsNotATie()
    {
        // X X X
        // O O X
        // O X O
        put(Mark.X, 0, 0, 0, 1, 0, 2, 1, 2, 2, 1);
        put(Mark.O, 1, 0, 1, 1, 2, 0, 2, 2);
        assertTrue(board.isFull());
        assertTrue(board.isWin(Mark.X));
        assertFalse(board.isTie());
    }

    @Test
    public void testClear()
    {
        put(Mark.X, 0, 0, 1, 1);
        board.clear();
        assertTrue(board.isEmpty(0, 0));
        assertTrue(board.isEmpty(1, 1));
    }

    @Test
    public void testToString()
    {
        put(Mark.X, 0, 0);
        put(Mark.O, 1, 1);
        assertEquals("X..\n.O.\n...\n", board.toString());
    }
}
