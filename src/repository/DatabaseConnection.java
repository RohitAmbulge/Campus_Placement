package repository;

import java.sql.*;

public class DatabaseConnection {
    
    // ⚠️ CHANGE THESE TO MATCH YOUR MYSQL SETUP
    private static final String URL = "jdbc:mysql://localhost:3306/placement_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root"; // ⚠️ CHANGE THIS!
    
    /**
     * Get database connection
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Create connection
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            return conn;
            
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found!", e);
        }
    }
    
    /**
     * Close resources safely
     */
    public static void closeResources(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}