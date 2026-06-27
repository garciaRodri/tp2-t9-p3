package core.view.ui.components.organism;
 
import core.view.ui.components.atom.CalculatorButton;
 
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.function.Consumer;
 
public class KeypadPanel extends JPanel {
    public KeypadPanel(Consumer<String> onKeyPress, Color bg, Color numBg, Color opBg, Color clearBg, Color delBg, Color txtColor, Color opColor, Color darkColor, Font font) {
        super(new GridLayout(5, 4, 6, 6));
        setOpaque(false);
 
        String[] buttons = {
                "C", "(", ")", "%",
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "⌫", "+"
        };
 
        for (String text : buttons) {
            Color btnBg;
            Color btnFg;
 
            if (text.equals("C")) {
                btnBg = clearBg;
                btnFg = txtColor;
            } else if (text.equals("⌫")) {
                btnBg = delBg;
                btnFg = darkColor;
            } else if ("()^+-*/%".contains(text)) {
                btnBg = opBg;
                btnFg = opColor;
            } else {
                btnBg = numBg;
                btnFg = txtColor;
            }
 
            CalculatorButton button = new CalculatorButton(text, btnBg, btnFg, font);
            button.addActionListener(e -> onKeyPress.accept(text));
            add(button);
        }
    }
}