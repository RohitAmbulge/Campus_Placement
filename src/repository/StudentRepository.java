package repository;

import model.Student;
import java.sql.*;
import java.util.HashMap;

public class StudentRepository {
    
    /**
     * Load all students from database into HashMap
     */
    public HashMap<Integer, Student> getAllStudents() throws SQLException {
        HashMap<Integer, Student> students = new HashMap<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT * FROM students");
            
            while (rs.next()) {
                Student student = new Student(
                    rs.getInt("student_id"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("name"),
                    rs.getString("degree"),
                    rs.getDouble("cgpa"),
                    rs.getString("college")
                );
                
                // Load skills for this student
                loadStudentSkills(conn, student);
                
                // Store in HashMap
                students.put(student.getUserId(), student);
            }
            
            System.out.println("✅ Loaded " + students.size() + " students from database");
            
        } finally {
            DatabaseConnection.closeResources(conn, stmt, rs);
        }
        
        return students;
    }
    
    /**
     * Load skills for a specific student from database into HashSet
     */
    private void loadStudentSkills(Connection conn, Student student) throws SQLException {
        String sql = "SELECT skill_name FROM student_skills WHERE student_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, student.getUserId());
        ResultSet rs = pstmt.executeQuery();
        
        while (rs.next()) {
            try {
                student.addSkill(rs.getString("skill_name"));
            } catch (Exception e) {
                // Skip invalid skills
            }
        }
        
        rs.close();
        pstmt.close();
    }
    
    /**
     * Get a single student by ID
     */
    public Student getStudentById(int studentId) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            
            String sql = "SELECT * FROM students WHERE student_id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Student student = new Student(
                    rs.getInt("student_id"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("name"),
                    rs.getString("degree"),
                    rs.getDouble("cgpa"),
                    rs.getString("college")
                );
                
                loadStudentSkills(conn, student);
                return student;
            }
            
            return null;
            
        } finally {
            DatabaseConnection.closeResources(conn, pstmt, rs);
        }
    }
}