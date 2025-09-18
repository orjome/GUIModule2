package module2gui;
import javax.swing.SwingUtilities;

public class AgeCalculatorApp {
    public static void main(String[] args) {
        // Always build Swing UIs on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            AgeCalculatorFrame frame = new AgeCalculatorFrame();
            frame.setVisible(true);
        });
    }
}
