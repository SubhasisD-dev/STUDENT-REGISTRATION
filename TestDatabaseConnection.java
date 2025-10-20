import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class TestDatabaseConnection {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "student_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "1amGOINGTOBEKINGOFPIRATES!";
    
    public static void main(String[] args) {
        System.out.println("Testing database connection...");
        
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL JDBC Driver loaded successfully.");
            
            // First, connect without specifying database to create it
            Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("Connected to MySQL server.");
            
            // Create database if it doesn't exist
            Statement stmt = connection.createStatement();
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
            System.out.println("Database '" + DB_NAME + "' is ready.");
            
            // Close initial connection
            stmt.close();
            connection.close();
            
            // Now connect to the specific database
            String fullDbUrl = DB_URL + DB_NAME;
            connection = DriverManager.getConnection(fullDbUrl, DB_USER, DB_PASSWORD);
            System.out.println("Connected to database '" + DB_NAME + "' successfully!");
            
            // Create students table if it doesn't exist
            stmt = connection.createStatement();
            String createTableSQL = "CREATE TABLE IF NOT EXISTS students (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "email VARCHAR(100) NOT NULL, " +
                    "phone VARCHAR(20), " +
                    "gender VARCHAR(10), " +
                    "address VARCHAR(200), " +
                    "course VARCHAR(100))";
            
            stmt.executeUpdate(createTableSQL);
            System.out.println("Table 'students' is ready.");
            
            // Close connection
            stmt.close();
            connection.close();
            System.out.println("Database setup completed successfully!");
            
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}