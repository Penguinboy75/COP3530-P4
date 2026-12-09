import javax.swing.SwingUtilities;
import javax.swing.*;

/**
 * Project4
 * Entry point for the Study Habits Survey.
 */
public class Project4 {

    public static void main(String[] args) {
        // Swing programs should start on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            SurveyFrame frame = new SurveyFrame();
            frame.setVisible(true);
        });
    }
}