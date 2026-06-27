package core.view.ui;
 
import core.view.UIController;
import core.model.exception.CalculatorException;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final UIController controller;
 
    public ConsoleUI(UIController controller) {
        this.controller = controller;
    }
 
    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=================================================");
        System.out.println("   Calculadora Híbrida - Interfaz de Consola   ");
        System.out.println("=================================================");
        System.out.println("Escriba su expresión matemática (o 'salir' para terminar).");
        System.out.println("Ejemplo: 3 + 5 * (2 - 8)");
        System.out.println("-------------------------------------------------");
        System.out.println("Desafío 1: puede usar el operador '%'. Ej: 10 % 3");
        System.out.println("Desafío 3: escriba 'history' para ver el historial.");
        System.out.println("-------------------------------------------------");
        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine();
            if (input == null) {
                break;
            }
            input = input.trim();
            if (input.equalsIgnoreCase("salir") || input.equalsIgnoreCase("exit")) {
                System.out.println("¡Hasta luego!");
                break;
            }
            if (input.isEmpty()) {
                continue;
            }
            if (input.equalsIgnoreCase("history")) {
                showHistory();
                continue;
            }
 
            try {
                double result = controller.processInput(input);
                System.out.println("= " + controller.displayResult(result));
            } catch (CalculatorException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (ArithmeticException e) {
                System.out.println("Error: División por cero o error aritmético.");
            } catch (Exception e) {
                System.out.println("Error: Expresión inválida (" + e.getMessage() + ")");
            }
        }
    }
    private void showHistory() {
        List<String> history = controller.getHistory();
 
        System.out.println("-------------------------------------------------");
        if (history.isEmpty()) {
            System.out.println("  Historial vacío. Aún no hay cálculos.");
        } else {
            System.out.println("  Historial (últimos " + history.size() + " cálculo(s)):");
            for (int i = 0; i < history.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + history.get(i));
            }
        }
        System.out.println("-------------------------------------------------");
    }
}