import org.junit.Test;
import java.awt.Color;
import static org.junit.Assert.*;

public class MarkAndTileTest
{
    @Test
    public void testOpposite()
    {
        assertEquals(Mark.O, Mark.X.opposite());
        assertEquals(Mark.X, Mark.O.opposite());
    }

    @Test(expected = IllegalStateException.class)
    public void testEmptyHasNoOpposite()
    {
        Mark.EMPTY.opposite();
    }

    @Test
    public void testSymbols()
    {
        assertEquals("X", Mark.X.getSymbol());
        assertEquals("O", Mark.O.getSymbol());
        assertEquals(" ", Mark.EMPTY.getSymbol());
    }

    @Test
    public void testTileRemembersItsPosition()
    {
        TTTTileButton tile = new TTTTileButton(2, 1);
        assertEquals(2, tile.getRow());
        assertEquals(1, tile.getCol());
        assertEquals(" ", tile.getText());
    }

    @Test
    public void testTileShowsAndClearsMark()
    {
        TTTTileButton tile = new TTTTileButton(0, 0);
        tile.setMark(Mark.X);
        assertEquals("X", tile.getText());
        Color xColor = tile.getForeground();
        tile.setMark(Mark.O);
        assertEquals("O", tile.getText());
        assertNotEquals(xColor, tile.getForeground());
        tile.clear();
        assertEquals(" ", tile.getText());
    }
}
