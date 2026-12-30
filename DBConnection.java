import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // MySQL database details
    private static final String URL =
            "jdbc:mysql://localhost:3306/mini_billing_db";

    private static final String USER = "root";

    // Mee MySQL root password ikkada enter cheyyali
    private static final String PASSWORD = System.getenv("MYSQL_PASSWORD");

    // Database connection method
    public static Connection getConnection() {

        Connection connection = null;

        try {

            // Java nunchi MySQL ki connection establish chestham
            connection = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            System.out.println("MySQL Database Connected Successfully!");

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

        }

        return connection;
    }
}