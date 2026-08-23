package employee.management.system;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Application entry point. */
public final class EmployeeManagementSystem {
    private EmployeeManagementSystem() { }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // The default Swing look and feel is a safe fallback.
            }
            new Splash();
        });
    }
}
