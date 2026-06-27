package core.view.ui.components.atom;
 
import javax.swing.JButton;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;

public class CalculatorButton extends JButton {
    public CalculatorButton(String text, Color bg, Color fg, Font font) {
        super(text);
        setFont(font);
        setBackground(bg);
        setForeground(fg);
        setFocusPainted(false);
        setBorder(BorderFactory.createLineBorder(new Color(40, 42, 54), 1));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}