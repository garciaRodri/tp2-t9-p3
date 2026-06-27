package core.view;
 
import java.util.ArrayList;
import java.util.List;

import core.model.ExpressionEvaluator;
import core.model.exception.CalculatorException;

public class UIController {
    private final ExpressionEvaluator evaluator;

    private final List<String> history = new ArrayList<>();
    private static final int MAX_HISTORY = 5;
 
    public UIController(ExpressionEvaluator evaluator) {
        this.evaluator = evaluator;
    }
    public double processInput(String expression) throws CalculatorException {
        double result = evaluator.evaluate(expression);
        String entry = expression + " = " + displayResult(result);
        history.add(0, entry);
        if (history.size() > MAX_HISTORY) {
            history.remove(history.size() - 1);
        }

        return result; 
    }
    public String displayResult(double result) {
        if (Double.isInfinite(result) || Double.isNaN(result)) {
            return String.valueOf(result);
        }
        if (result == (long) result) {
            return String.valueOf((long) result);
        }
        return String.valueOf(result);
    }
    public List<String> getHistory() {
        return history;
    }
}