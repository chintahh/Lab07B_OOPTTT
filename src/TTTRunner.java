import javax.swing.SwingUtilities;

public class TTTRunner
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> new TTTFrame().setVisible(true));
    }
}
