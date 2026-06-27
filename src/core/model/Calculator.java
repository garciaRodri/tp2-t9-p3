package core.model;
 
import java.util.List;
import java.util.Stack;
import util.StringValidator;
import core.model.exception.*;
 
public class Calculator {
    private double operate(String operator, double operand1, double operand2) throws DivisionByZeroException {
        switch (operator) {
            case "+":
                return operand1 + operand2;
            case "-":
                return operand1 - operand2;
            case "*":
                return operand1 * operand2;
            case "/":
                if (operand2 == 0) {
                    throw new DivisionByZeroException();
                }
                return operand1 / operand2;
            case "%":
                if (operand2 == 0) {
                    throw new DivisionByZeroException();
                }
                return operand1 % operand2;
            case "^":
                return Math.pow(operand1, operand2);
            default:
                throw new IllegalArgumentException("Invalid operator: " + operator);
        }
    }
 
    private double evaluatePostfix(List<String> postfixTokens) throws CalculatorException {
        Stack<Double> stack = new Stack<>();
        for (String token : postfixTokens) {
            if (StringValidator.isValidNumber(token)) {
                stack.push(Double.parseDouble(token));
            } else {
                if (stack.size() < 2) {
                    throw new InvalidExpressionException("Insufficient operands for operator: " + token);
                }
                double operand2 = stack.pop();
                double operand1 = stack.pop();
                double result = operate(token, operand1, operand2);
                stack.push(result);
            }
        }
        if (stack.isEmpty()) {
            throw new InvalidExpressionException("Expression is empty or evaluation produced no result.");
        }
        if (stack.size() > 1) {
            throw new InvalidExpressionException("Invalid expression (leftover operands on stack).");
        }
        return stack.pop();
    }
 
    public double calculate(List<String> postfixTokens) throws CalculatorException {
        return evaluatePostfix(postfixTokens);
    }
}