import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("🔐 Admin Login Required");
        System.out.print("Username: ");
        String username = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        // Check credentials
        if (username.equals("admin") && password.equals("admin123")) {
            System.out.println("✅ Login Successful! Opening Desktop App...");

            // Launch the Swing UI
            SwingUtilities.invokeLater(() -> {
                UI gui = new UI();
                gui.setVisible(true);
            });
        } else {
            System.out.println("❌ Invalid Credentials. Exiting.");
        }
        sc.close();
    }
}