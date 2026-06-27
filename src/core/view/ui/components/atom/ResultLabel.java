package core.view.ui.components.atom;
 
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;

public class ResultLabel extends JLabel {
    public ResultLabel(Color fg, Font font) {
        super("= 0", SwingConstants.RIGHT);
        setForeground(fg);
        setFont(font);
        setBorder(new EmptyBorder(4, 4, 8, 4));
    }
}