package util;
 
public class StringValidator {
    public static boolean isValidExpression(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            return false;
        }
 
        int parenthesesCount = 0;
        for (char ch : expression.toCharArray()) {
            if (ch == '(') {
                parenthesesCount++;
            } else if (ch == ')') {
                parenthesesCount--;
                if (parenthesesCount < 0) {
                    return false;
                }
            }
        }
        if (parenthesesCount != 0) {
            return false;
        }

        String validCharacters = "0123456789+-*/()^. %pieEPI";
        for (char ch : expression.toCharArray()) {
            if (validCharacters.indexOf(ch) == -1) {
                return false;
            }
        }
 
        return true;
    }
 
    public static boolean isValidNumber(String str) {
        if (str == null || str.trim().isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}