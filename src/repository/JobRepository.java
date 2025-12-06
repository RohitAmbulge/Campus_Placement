package repository;

import model.Job;
import java.sql.*;
import java.util.HashMap;

public class JobRepository {
    
    /**
     * Load all jobs from database into HashMap
     */
    public HashMap<Integer, Job> getAllJobs() throws SQLException {
        HashMap<Integer, Job> jobs = new HashMap<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT * FROM jobs WHERE is_active = TRUE");
            
            while (rs.next()) {
                Job job = new Job(
                    rs.getInt("job_id"),
                    rs.getInt("company_id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getDouble("min_cgpa"),
                    rs.getString("location"),
                    rs.getDouble("salary")
                );
                
                // Load required skills for this job
                loadJobSkills(conn, job);
                
                // Store in HashMap
                jobs.put(job.getJobId(), job);
            }
            
            System.out.println("✅ Loaded " + jobs.size() + " jobs from database");
            
        } finally {
            DatabaseConnection.closeResources(conn, stmt, rs);
        }
        
        return jobs;
    }
    
    /**
     * Load required skills for a specific job from database into HashSet
     */
    private void loadJobSkills(Connection conn, Job job) throws SQLException {
        String sql = "SELECT skill_name FROM job_skills WHERE job_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, job.getJobId());
        ResultSet rs = pstmt.executeQuery();
        
        while (rs.next()) {
            try {
                job.addRequiredSkill(rs.getString("skill_name"));
            } catch (Exception e) {
                // Skip invalid skills
            }
        }
        
        rs.close();
        pstmt.close();
    }
    
    /**
     * Get a single job by ID
     */
    public Job getJobById(int jobId) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            
            String sql = "SELECT * FROM jobs WHERE job_id = ? AND is_active = TRUE";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, jobId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Job job = new Job(
                    rs.getInt("job_id"),
                    rs.getInt("company_id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getDouble("min_cgpa"),
                    rs.getString("location"),
                    rs.getDouble("salary")
                );
                
                loadJobSkills(conn, job);
                return job;
            }
            
            return null;
            
        } finally {
            DatabaseConnection.closeResources(conn, pstmt, rs);
        }
    }
}