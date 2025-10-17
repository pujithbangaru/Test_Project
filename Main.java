import com.parking.controller.AppController;
import com.parking.ui.ConsoleUI;

/**
 * Main application class to initialize the system and start the UI.
 * This class is outside the standard packages for easy execution.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Initialize Controller (starts managers, loads data, and runs the AutoSaver thread)
        AppController controller = new AppController();
        
        // 2. Initialize and Start the UI
        ConsoleUI ui = new ConsoleUI(controller);
        ui.start();
        
        // Execution returns here when the user selects 'Exit System'
    }
}