package core.view.ui;
 
import core.view.UIController;
import core.model.exception.CalculatorException;
import core.view.ui.components.molecule.DisplayPanel;
import core.view.ui.components.organism.KeypadPanel;
import core.view.ui.components.atom.CalculatorButton;
 
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
 
public class SwingUI extends JFrame {
    private final UIController controller;
    private DisplayPanel displayPanel;
    private KeypadPanel keypadPanel;
 
    public SwingUI(UIController controller) {
        this.controller = controller;
        setupUI();
    }
 
    private void setupUI() {
        setTitle("Calculadora Híbrida Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 520);
        setMinimumSize(new Dimension(340, 480));
        setLocationRelativeTo(null);

        Color bgColor = new Color(40, 42, 54);
        Color fieldBgColor = new Color(56, 58, 89);
        Color textColor = new Color(248, 248, 242);
        Color numberBtnColor = new Color(98, 114, 164);
        Color operatorBtnColor = new Color(68, 71, 90);
        Color clearBtnColor = new Color(255, 85, 85);
        Color deleteBtnColor = new Color(255, 184, 108);
        Color equalsBtnColor = new Color(80, 250, 123);
        Color darkTextColor = new Color(40, 42, 54);
        Color historyBtnColor = new Color(189, 147, 249);

 
        Font displayFont = new Font("Monospaced", Font.BOLD, 20);
        Font resultFont = new Font("SansSerif", Font.BOLD, 24);
        Font buttonFont = new Font("SansSerif", Font.BOLD, 16);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(bgColor);
        mainPanel.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(mainPanel);

        displayPanel = new DisplayPanel(fieldBgColor, textColor, new Color(80, 250, 123), displayFont, resultFont);
        mainPanel.add(displayPanel, BorderLayout.NORTH);

        keypadPanel = new KeypadPanel(
                this::handleButtonPress,
                bgColor,
                numberBtnColor,
                operatorBtnColor,
                clearBtnColor,
                deleteBtnColor,
                textColor,
                new Color(139, 233, 253),
                darkTextColor,
                buttonFont
        );
        mainPanel.add(keypadPanel, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout(6, 0));
        southPanel.setOpaque(false);

        CalculatorButton equalsButton = new CalculatorButton("=", equalsBtnColor, darkTextColor, buttonFont.deriveFont(20f));
        equalsButton.setPreferredSize(new Dimension(0, 45));
        equalsButton.addActionListener(e -> evaluateExpression());
        mainPanel.add(equalsButton, BorderLayout.CENTER);
        CalculatorButton historyButton = new CalculatorButton("History", historyBtnColor, darkTextColor, new Font("SansSerif", Font.BOLD, 13));
        historyButton.setPreferredSize(new Dimension(90, 45));
        historyButton.addActionListener(e -> showHistory());
        southPanel.add(historyButton, BorderLayout.EAST);
 
        mainPanel.add(southPanel, BorderLayout.SOUTH);

        displayPanel.getExpressionField().addActionListener(e -> evaluateExpression());

        SwingUtilities.invokeLater(() -> displayPanel.getExpressionField().requestFocusInWindow());
    }
 
    private void handleButtonPress(String text) {
        JTextField expressionField = displayPanel.getExpressionField();
        JLabel resultLabel = displayPanel.getResultLabel();
 
        if (text.equals("C")) {
            expressionField.setText("");
            resultLabel.setForeground(new Color(80, 250, 123));
            resultLabel.setText("= 0");
        } else if (text.equals("⌫")) {
            String current = expressionField.getText();
            if (current.length() > 0) {
                expressionField.setText(current.substring(0, current.length() - 1));
            }
        } else {
            expressionField.setText(expressionField.getText() + text);
        }
        expressionField.requestFocusInWindow();
    }
 
    private void evaluateExpression() {
        JTextField expressionField = displayPanel.getExpressionField();
        JLabel resultLabel = displayPanel.getResultLabel();
 
        String expr = expressionField.getText();
        if (expr.trim().isEmpty()) {
            resultLabel.setForeground(new Color(80, 250, 123));
            resultLabel.setText("= 0");
            return;
        }
 
        try {
            double result = controller.processInput(expr);
            resultLabel.setForeground(new Color(80, 250, 123)); // Green for success
            resultLabel.setText("= " + controller.displayResult(result));
        } catch (CalculatorException e) {
            resultLabel.setForeground(new Color(255, 85, 85)); // Red for calculator errors
            resultLabel.setText(e.getMessage());
        } catch (Exception e) {
            resultLabel.setForeground(new Color(255, 85, 85));
            resultLabel.setText("Error: Expresión inválida");
        }
        expressionField.requestFocusInWindow();
    }
    private void showHistory() {
        List<String> history = controller.getHistory();
 
        if (history.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No hay cálculos en el historial aún.",
                    "Historial de Cálculos",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }
 
        StringBuilder sb = new StringBuilder();
        sb.append("Últimos ").append(history.size()).append(" cálculo(s):\n");
        sb.append("─────────────────────────────\n");
        for (int i = 0; i < history.size(); i++) {
            sb.append(i + 1).append(". ").append(history.get(i)).append("\n");
        }
 
        JOptionPane.showMessageDialog(
                this,
                sb.toString(),
                "Historial de Cálculos",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    public void start() {
        setVisible(true);
    }
}