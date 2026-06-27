import core.model.ExpressionEvaluator;
import core.view.UIController;
import core.view.ui.ConsoleUI;
import core.view.ui.SwingUI;
import javax.swing.SwingUtilities;
 
public class App {
    public static void main(String[] args) {
        try {
            boolean useSwing = args.length > 0 && args[0].equals("--swing");
 
            ExpressionEvaluator evaluator = new ExpressionEvaluator();
            UIController controller = new UIController(evaluator);
 
            if (useSwing) {
                SwingUtilities.invokeLater(() -> {
                    SwingUI swingUI = new SwingUI(controller);
                    swingUI.start();
                });
            } else {
                ConsoleUI consoleUI = new ConsoleUI(controller);
                consoleUI.start();
            }
        } catch (Exception e) {
            System.err.println("Error fatal al iniciar la aplicación: " + e.getMessage());
            e.printStackTrace();
        }
    }
}