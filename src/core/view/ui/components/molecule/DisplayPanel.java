package core.view.ui.components.molecule;
 
import core.view.ui.components.atom.DisplayField;
import core.view.ui.components.atom.ResultLabel;
 
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

public class DisplayPanel extends JPanel {
    private final DisplayField expressionField;
    private final ResultLabel resultLabel;
 
    public DisplayPanel(Color fieldBg, Color txtColor, Color resColor, Font displayFont, Font resultFont) {
        super(new BorderLayout(5, 5));
        setOpaque(false);
 
        JLabel expressionTitle = new JLabel("Expresión matemática:");
        expressionTitle.setForeground(new Color(139, 233, 253));
        expressionTitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        add(expressionTitle, BorderLayout.NORTH);
 
        expressionField = new DisplayField(fieldBg, txtColor, displayFont);
        add(expressionField, BorderLayout.CENTER);
 
        resultLabel = new ResultLabel(resColor, resultFont);
        add(resultLabel, BorderLayout.SOUTH);
    }
 
    public DisplayField getExpressionField() {
        return expressionField;
    }
 
    public ResultLabel getResultLabel() {
        return resultLabel;
    }
}