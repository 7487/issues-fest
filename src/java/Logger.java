// Simple logging utility
public class Logger {
    public static void log(String message) {
        System.out.println("[LOG] " + message);
    }
    
    # FIXED: error method
    public static void error(String message) {
        System.err.println("[ERROR] " + message);
    }
}

    public static void warn(String message) {
        System.out.println("[WARN] " + message);
    }
