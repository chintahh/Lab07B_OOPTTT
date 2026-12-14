import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TTTGameTest
{
    private TTTGame game;

    @Before
    public void setUp()
    {
        game = new TTTGame();
    }

    @Test
    public void testXGoesFirstAndPlayersAlternate()
    {
        assertEquals(Mark.X, game.getCurrentPlayer());
        assertEquals(TTTGame.MoveResult.CONTINUE, game.play(0, 0));
        assertEquals(Mark.O, game.getCurrentPlayer());
        assertEquals(TTTGame.MoveResult.CONTINUE, game.play(1, 1));
        assertEquals(Mark.X, game.getCurrentPlayer());
        assertEquals(Mark.X, game.getBoard().getMark(0, 0));
        assertEquals(Mark.O, game.getBoard().getMark(1, 1));
    }

    @Test
    public void testTakenSquareIsInvalidAndDoesNotChangeTurn()
    {
        game.play(0, 0);
        assertEquals(TTTGame.MoveResult.INVALID, game.play(0, 0));
        assertEquals(Mark.O, game.getCurrentPlayer());
        assertEquals(Mark.X, game.getBoard().getMark(0, 0));
    }

    @Test
    public void testXWinsOnTopRow()
    {
        game.play(0, 0);   // X
        game.play(1, 0);   // O
        game.play(0, 1);   // X
        game.play(1, 1);   // O
        assertFalse(game.isOver());
        assertEquals(TTTGame.MoveResult.WIN, game.play(0, 2));   // X
        assertTrue(game.isOver());
        assertEquals(Mark.X, game.getWinner());
        assertEquals(Mark.X, game.getCurrentPlayer());
    }

    @Test
    public void testOCanWin()
    {
        game.play(0, 0);   // X
        game.play(1, 0);   // O
        game.play(0, 1);   // X
        game.play(1, 1);   // O
        game.play(2, 2);   // X
        assertEquals(TTTGame.MoveResult.WIN, game.play(1, 2));   // O completes row 1
        assertEquals(Mark.O, game.getWinner());
    }

    @Test
    public void testTie()
    {
        int[][] moves = {{0, 0}, {0, 1}, {0, 2}, {1, 1}, {1, 0}, {1, 2}, {2, 1}, {2, 0}};
        for (int[] m : moves)
        {
            assertEquals(TTTGame.MoveResult.CONTINUE, game.play(m[0], m[1]));
        }
        assertEquals(TTTGame.MoveResult.TIE, game.play(2, 2));
        assertTrue(game.isOver());
        assertEquals(Mark.EMPTY, game.getWinner());
    }

    @Test
    public void testNoMovesAfterGameOver()
    {
        game.play(0, 0);
        game.play(1, 0);
        game.play(0, 1);
        game.play(1, 1);
        game.play(0, 2);   // X wins
        assertEquals(TTTGame.MoveResult.INVALID, game.play(2, 2));
        assertTrue(game.getBoard().isEmpty(2, 2));
    }

    @Test
    public void testReset()
    {
        game.play(0, 0);
        game.play(1, 0);
        game.play(0, 1);
        game.play(1, 1);
        game.play(0, 2);   // X wins
        game.reset();
        assertFalse(game.isOver());
        assertEquals(Mark.EMPTY, game.getWinner());
        assertEquals(Mark.X, game.getCurrentPlayer());
        assertTrue(game.getBoard().isEmpty(0, 0));
        assertEquals(TTTGame.MoveResult.CONTINUE, game.play(0, 0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testOffBoardMoveRejected()
    {
        game.play(3, 3);
    }
}
