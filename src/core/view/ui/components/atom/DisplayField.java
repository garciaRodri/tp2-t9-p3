package core.view.ui.components.atom;
 
import javax.swing.JTextField;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Font;

public class DisplayField extends JTextField {
    public DisplayField(Color bg, Color fg, Font font) {
        super();
        setBackground(bg);
        setForeground(fg);
        setCaretColor(fg);
        setFont(font);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(98, 114, 164), 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
    }
}