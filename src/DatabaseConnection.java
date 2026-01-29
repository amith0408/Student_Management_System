import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    // Database credentials
    private static final String URL = "jdbc:mysql://localhost:3306/SmartStudentDB";
    private static final String USER = "root"; // Update if your XAMPP/Workbench has a password
    private static final String PASS = "Amithsk@99";

    // Method to establish connection with MySQL
    public static Connection getConnection() {
        try {
            // Returns a connection object if successful
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            // Logs error if the database name or password is wrong
            System.err.println("❌ Connection Failed: " + e.getMessage());
            return null;
        }
    }
}