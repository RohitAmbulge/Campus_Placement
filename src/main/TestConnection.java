package main;

import repository.DatabaseConnection;
import java.sql.*;

public class TestConnection {
    public static void main(String[] args) {
        System.out.println("=== Testing Database Connection ===\n");
        
        Connection conn = null;
        try {
            // Test connection
            conn = DatabaseConnection.getConnection();
            System.out.println("✅ SUCCESS! Connected to database!");
            
            // Test a query
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students LIMIT 3");
            
            System.out.println("\n📊 Sample Students from Database:");
            while (rs.next()) {
                System.out.println("- " + rs.getString("name") + 
                                 " | CGPA: " + rs.getDouble("cgpa") +
                                 " | College: " + rs.getString("college"));
            }
            
            rs.close();
            stmt.close();
            
            System.out.println("\n🎉 Everything is working perfectly!");
            System.out.println("✅ Database connection: OK");
            System.out.println("✅ Data retrieval: OK");
            System.out.println("\nReady to build the application! 🚀");
            
        } catch (SQLException e) {
            System.err.println("\n❌ Connection FAILED!");
            System.err.println("\nPossible issues:");
            System.err.println("1. Is MySQL running?");
            System.err.println("2. Is password correct in DatabaseConnection.java?");
            System.err.println("3. Does database 'placement_db' exist?");
            System.err.println("4. Is JDBC driver added to Build Path?");
            System.err.println("\nError details: " + e.getMessage());
            e.printStackTrace();
        } finally {
            DatabaseConnection.closeResources(conn, null, null);
        }
    }
}