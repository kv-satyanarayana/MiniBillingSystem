
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import io.github.cdimascio.dotenv.Dotenv;

public class DBConnection {

    // .env file nunchi database details load chestham
    private static final Dotenv dotenv = Dotenv.load();

    private static final String URL =dotenv.get("DB_URL");

    private static final String USER =dotenv.get("DB_USER");

    private static final String PASSWORD =dotenv.get("DB_PASSWORD");

    // Java nunchi MySQL database ki connection establish chestham
    public static Connection getConnection() {

        Connection connection = null;

        try {

            connection = DriverManager.getConnection(
                    URL, USER, PASSWORD
            );

            //System.out.println("MySQL Database Connected Successfully!");

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

        }

        return connection;
    }
}
