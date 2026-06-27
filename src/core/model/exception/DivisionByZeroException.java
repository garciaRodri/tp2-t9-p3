package core.model.exception;

public class DivisionByZeroException extends CalculatorException {
    public DivisionByZeroException() {
        super("Error: Division by zero is not allowed.");
    }
}