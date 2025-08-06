CREATE TABLE customer (
  customer_id INT,
  customername VARCHAR(100),
  customer_address VARCHAR(255)
);




// CustomerInsertExample.java

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CustomerInsertExample {
    // JDBC URL, username and password of MySQL server
    private static final String JDBC_URL = 
        "jdbc:mysql://localhost:3306/CustomerDB?useSSL=false&serverTimezone=UTC";
    private static final String JDBC_USER = "appuser";
    private static final String JDBC_PASSWORD = "app_password";

    public static void main(String[] args) {
        // SQL statement for inserting a record into the customer table
        String sqlInsert = 
            "INSERT INTO customer (customername, customer_address) VALUES (?, ?)";
        
        // Use try-with-resources to ensure that Connection and PreparedStatement 
        // are closed automatically
        try (
            // Establish connection to the database
            Connection conn = DriverManager.getConnection(
                JDBC_URL, JDBC_USER, JDBC_PASSWORD
            );
            // Create a PreparedStatement for the INSERT operation
            PreparedStatement pstmt = conn.prepareStatement(sqlInsert)
        ) {
            // Set parameter values for the INSERT statement
            pstmt.setString(1, "Alice Johnson");                      // customername
            pstmt.setString(2, "123 Maple Street, Springfield, USA"); // customer_address

            // Execute the INSERT statement; returns number of rows affected
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " record(s) inserted.");

        } catch (SQLException e) {
            // Handle SQL errors (e.g., connection issues, syntax errors)
            System.err.println("SQLException: " + e.getMessage());
            System.err.println("SQLState:     " + e.getSQLState());
            System.err.println("VendorError:  " + e.getErrorCode());
        }
    }
}
