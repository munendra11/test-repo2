package test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class JdbcExample {
	
    public static void main(String[] args) {
    	
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            // 1. Load JDBC Driver (optional for modern JDBC)
        	Class.forName("com.mysql.cj.jdbc.Driver");
        	
            // Database credentials
            String url = "jdbc:mysql://localhost:3306/testdb";
            String user = "root";
            String password = "root";

            // 2. Establish connection
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Database connected successfully!");

            // 3. Create statement
            statement = connection.createStatement();

            // 4. Execute a query
            String sql = "SELECT id, name FROM users";
            resultSet = statement.executeQuery(sql);

            // 5. Process result set
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                System.out.println("ID: " + id + ", Name: " + name);
            }

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error.");
            e.printStackTrace();
        } finally {
            // 6. Close resources
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
