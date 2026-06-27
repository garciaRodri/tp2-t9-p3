package core.model;
 
import java.util.HashMap;
import java.util.Map;

public class OperatorPrecedence {
    private static final Map<Character, Integer> precedence = new HashMap<>();
 
    static {
        precedence.put('+', 1);
        precedence.put('-', 1);
        precedence.put('*', 2);
        precedence.put('/', 2);
        precedence.put('%', 2);
        precedence.put('^', 3); 
    }
    public static int getPrecedence(String operator) {
        if (operator == null || operator.isEmpty()) {
            return 0;
        }
        return precedence.getOrDefault(operator.charAt(0), 0);
    }
    public static boolean isOperator(String token) {
        return token.length() == 1 && precedence.containsKey(token.charAt(0));
    }
    public static boolean isOperator(char ch) {
        return "+-*/^%".indexOf(ch) != -1;
    }
}