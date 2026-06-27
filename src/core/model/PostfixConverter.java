package core.model;
 
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import util.StringValidator;
import core.model.exception.*;

public class PostfixConverter {
    private boolean isRightAssociative(String op) {
        return op.equals("^");
    }
 
    public List<String> convert(List<String> infixExpression) throws CalculatorException {
        List<String> out = new ArrayList<>();
        Stack<String> operatorStack = new Stack<>();
 
        for (int i = 0; i < infixExpression.size(); i++) {
            String token = infixExpression.get(i);
 
            if (token.equals(" ")) {
                continue;
            } else if (StringValidator.isValidNumber(token) || token.equals(".")) {
                
                StringBuilder allDigits = new StringBuilder();
                while (i < infixExpression.size() && (StringValidator.isValidNumber(infixExpression.get(i))
                        || infixExpression.get(i).equals("."))) {
                    allDigits.append(infixExpression.get(i));
                    i++;
                }
                out.add(allDigits.toString());
                i--; 
            } else if (token.equals("(")) {
                operatorStack.push(token);
            } else if (token.equals(")")) {
                while (!operatorStack.isEmpty() && !operatorStack.peek().equals("(")) {
                    out.add(operatorStack.pop());
                }
                if (!operatorStack.isEmpty()) {
                    operatorStack.pop();
                } else {
                    throw new ParenthesesMismatchException("Mismatched parentheses: closing parenthesis ')' has no matching opening parenthesis '('");
                }
            } else if (OperatorPrecedence.isOperator(token)) {
                while (!operatorStack.isEmpty() && !operatorStack.peek().equals("(")) {
                    String top = operatorStack.peek();
                    int pTop = OperatorPrecedence.getPrecedence(top);
                    int pToken = OperatorPrecedence.getPrecedence(token);
 
                    if (isRightAssociative(token)) {
                        if (pTop > pToken) {
                            out.add(operatorStack.pop());
                        } else {
                            break;
                        }
                    } else {
                        if (pTop >= pToken) {
                            out.add(operatorStack.pop());
                        } else {
                            break;
                        }
                    }
                }
                operatorStack.push(token);
            } else {
                throw new InvalidExpressionException("Invalid token: " + token);
            }
        }
        while (!operatorStack.isEmpty()) {
            String op = operatorStack.pop();
            if (op.equals("(")) {
                throw new ParenthesesMismatchException("Mismatched parentheses: opening parenthesis '(' has no matching closing parenthesis ')'");
            }
            out.add(op);
        }
        return out;
    }
}