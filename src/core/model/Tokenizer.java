package core.model;
 
import java.util.ArrayList;
import java.util.List;
 
public class Tokenizer {
    public List<String> tokenize(String expression) {
        List<String> tokens = new ArrayList<>();

        expression = expression.replace("pi", "3.141592653589793");
        expression = expression.replace("PI", "3.141592653589793");
        expression = expression.replaceAll("(?<![0-9\\.])e(?![0-9\\.])", "2.718281828459045");
        expression = expression.replaceAll("(?<![0-9\\.])E(?![0-9\\.])", "2.718281828459045");
        StringBuilder currentToken = new StringBuilder();
 
        for (char ch : expression.toCharArray()) {
            if (Character.isWhitespace(ch)) {
                continue; 
            }
            if (OperatorPrecedence.isOperator(ch) || ch == '(' || ch == ')') {
                if (currentToken.length() > 0) {
                    tokens.add(currentToken.toString());
                    currentToken.setLength(0);
                }
                tokens.add(String.valueOf(ch));
            } else {
                currentToken.append(ch); 
            }
        }
        if (currentToken.length() > 0) {
            tokens.add(currentToken.toString());
        }
        return tokens;
    }
}