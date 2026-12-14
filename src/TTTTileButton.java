import javax.swing.JButton;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

/**
 * One square of the board on screen: a big JButton that remembers its row and column and
 * knows how to show an X or an O. It contains no game logic.
 */
public class TTTTileButton extends JButton
{
    private final int row;
    private final int col;

    /**
     * Creates an empty tile.
     *
     * @param row the board row this tile stands for, 0 to 2
     * @param col the board column this tile stands for, 0 to 2
     */
    public TTTTileButton(int row, int col)
    {
        super(" ");
        this.row = row;
        this.col = col;
        setFont(new Font(Font.SANS_SERIF, Font.BOLD, 60));
        setPreferredSize(new Dimension(110, 110));
        setFocusPainted(false);
    }

    /** @return the board row of this tile */
    public int getRow()
    {
        return row;
    }

    /** @return the board column of this tile */
    public int getCol()
    {
        return col;
    }

    /**
     * Shows a mark on the tile: X in blue, O in red, or blank for EMPTY.
     *
     * @param mark the mark to show
     */
    public void setMark(Mark mark)
    {
        setText(mark.getSymbol());
        setForeground(mark == Mark.X ? new Color(0x1f4fbf) : mark == Mark.O ? new Color(0xc0392b) : Color.BLACK);
    }

    /** Makes the tile blank again. */
    public void clear()
    {
        setMark(Mark.EMPTY);
    }
}
