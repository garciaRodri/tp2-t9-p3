package core.model;
 
import java.util.List;
import core.model.exception.*;
import util.StringValidator;

public class ExpressionEvaluator {
    public double evaluate(String infixExpression) throws CalculatorException {
        if (infixExpression == null || infixExpression.trim().isEmpty()) {
            throw new InvalidExpressionException("Expression cannot be null or empty");
        }
        if (!StringValidator.isValidExpression(infixExpression)) {
            int parenCount = 0;
            for (char ch : infixExpression.toCharArray()) {
                if (ch == '(') {
                    parenCount++;
                } else if (ch == ')') {
                    parenCount--;
                    if (parenCount < 0) {
                        throw new ParenthesesMismatchException("Mismatched parentheses: closing parenthesis ')' has no matching opening parenthesis '('");
                    }
                }
            }
            if (parenCount != 0) {
                throw new ParenthesesMismatchException("Mismatched parentheses: unbalanced count of opening and closing parentheses");
            }
            throw new InvalidExpressionException("Expression contains invalid characters");
        }
 
        Tokenizer tokenizer = new Tokenizer();
        List<String> tokens = tokenizer.tokenize(infixExpression);
        PostfixConverter converter = new PostfixConverter();
        List<String> postfixTokens = converter.convert(tokens);
        Calculator calculator = new Calculator();
        return calculator.calculate(postfixTokens);
    }
}