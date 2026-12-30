
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseSetup {

    public static void main(String[] args) {

        // MySQL server details
        String url = "jdbc:mysql://localhost:3306/";
        String databaseName = "mini_billing_db";
        String username = "root";
        String password = "Mysql@2026"; 
        // First database ni create chestham
        try (Connection con = DriverManager.getConnection(url, username, password);
        // Create statement object to execute SQL queries
             Statement stmt = con.createStatement()) {

            String createDatabase = "CREATE DATABASE IF NOT EXISTS " + databaseName;

            stmt.executeUpdate(createDatabase);

            System.out.println("Database Created Successfully!");

        } catch (SQLException e) {

            System.out.println("Database Creation Failed!");
            e.printStackTrace();
            return;
        }

        // Database lopala tables create cheyyadaniki connection
        String databaseUrl = url + databaseName;

        try (Connection con = DriverManager.getConnection(databaseUrl, username, password);
             Statement stmt = con.createStatement()) {

            // 1. Customers table
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS customers (" +
                "customer_id INT AUTO_INCREMENT PRIMARY KEY, " +
                "customer_name VARCHAR(100) NOT NULL, " +
                "phone_number VARCHAR(15), " + // phone numbers ni manam text format lo store chestham because avi identifiers kabbati
                "email VARCHAR(100) NOT NULL UNIQUE)"
            );

            // 2. Products table
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS products (" +
                "product_id INT AUTO_INCREMENT PRIMARY KEY, " +
                "product_name VARCHAR(100) NOT NULL, " +
                "price DECIMAL(10,2) NOT NULL)"
            );

            // 3. Bills table
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS bills (" +
                "bill_id INT AUTO_INCREMENT PRIMARY KEY, " +
                "customer_id INT NOT NULL, " +
                "bill_date DATETIME DEFAULT CURRENT_TIMESTAMP, " +
                "total_amount DECIMAL(10,2) NOT NULL DEFAULT 0.00, " +
                "FOREIGN KEY (customer_id) REFERENCES customers(customer_id))"
            );

            // 4. Bill items table
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS bill_items (" +
                "bill_item_id INT AUTO_INCREMENT PRIMARY KEY, " +
                "bill_id INT NOT NULL, " +
                "product_id INT NOT NULL, " +
                "quantity INT NOT NULL, " +
                "price DECIMAL(10,2) NOT NULL, " +
                "subtotal DECIMAL(10,2) NOT NULL, " +
                "FOREIGN KEY (bill_id) REFERENCES bills(bill_id), " +
                "FOREIGN KEY (product_id) REFERENCES products(product_id))"
            );

            // 5. Invoices table
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS invoices (" +
                "invoice_id INT AUTO_INCREMENT PRIMARY KEY, " +
                "bill_id INT NOT NULL UNIQUE, " +
                "invoice_date DATETIME DEFAULT CURRENT_TIMESTAMP, " +
                "FOREIGN KEY (bill_id) REFERENCES bills(bill_id))"
            );

            System.out.println("All Tables Created Successfully!");

        } catch (SQLException e) {

            System.out.println("Table Creation Failed!");
            e.printStackTrace();
        }
    }
}

