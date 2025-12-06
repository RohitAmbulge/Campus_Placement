package service;

import model.*;
import repository.*;
import exceptions.*;
import java.sql.SQLException;
import java.util.*;

public class PlacementSystem {
    // Core data structures - using ONLY HashMap, HashSet, ArrayList
    private HashMap<Integer, Student> students;
    private HashMap<Integer, Job> jobs;
    private MatchingEngine matchingEngine;
    private StudentRepository studentRepo;
    private JobRepository jobRepo;
    
    public PlacementSystem() {
        this.students = new HashMap<>();
        this.jobs = new HashMap<>();
        this.matchingEngine = new MatchingEngine();
        this.studentRepo = new StudentRepository();
        this.jobRepo = new JobRepository();
    }
    
    /**
     * Load all data from database
     */
    public void loadDataFromDatabase() throws SQLException {
        System.out.println("\n🔄 Loading data from database...\n");
        
        // Load students
        students = studentRepo.getAllStudents();
        
        // Load jobs
        jobs = jobRepo.getAllJobs();
        
        System.out.println("\n✅ Data loaded successfully!");
        System.out.println("📊 Total Students: " + students.size());
        System.out.println("📊 Total Jobs: " + jobs.size());
    }
    
    /**
     * Get student by ID
     */
    public Student getStudent(int studentId) {
        return students.get(studentId);
    }
    
    /**
     * Get job by ID
     */
    public Job getJob(int jobId) throws JobNotFoundException {
        Job job = jobs.get(jobId);
        if (job == null) {
            throw new JobNotFoundException(jobId);
        }
        return job;
    }
    
    /**
     * Get job recommendations for a student
     */
    public ArrayList<Job> getJobRecommendations(int studentId) {
        Student student = students.get(studentId);
        if (student == null) {
            return new ArrayList<>();
        }
        
        return matchingEngine.getRecommendedJobs(student, jobs);
    }
    
    /**
     * Get student recommendations for a job
     */
    public ArrayList<Student> getStudentRecommendations(int jobId) throws JobNotFoundException {
        Job job = getJob(jobId);
        return matchingEngine.getRecommendedStudents(job, students);
    }
    
    /**
     * Calculate match percentage between student and job
     */
    public double calculateMatch(int studentId, int jobId) throws JobNotFoundException {
        Student student = students.get(studentId);
        Job job = getJob(jobId);
        
        if (student == null || job == null) {
            return 0.0;
        }
        
        return matchingEngine.calculateMatchPercentage(student, job);
    }
    
    /**
     * Get all students
     */
    public HashMap<Integer, Student> getAllStudents() {
        return students;
    }
    
    /**
     * Get all jobs
     */
    public HashMap<Integer, Job> getAllJobs() {
        return jobs;
    }
    
    /**
     * Display system statistics
     */
    public void displayStatistics() {
        System.out.println("\n" + repeat("=", 50));
        System.out.println("📊 PLACEMENT SYSTEM STATISTICS");
        System.out.println(repeat("=", 50));
        System.out.println("Total Students: " + students.size());
        System.out.println("Total Jobs: " + jobs.size());
        
        // Calculate average CGPA
        double totalCgpa = 0;
        for (Student s : students.values()) {
            totalCgpa += s.getCgpa();
        }
        double avgCgpa = students.isEmpty() ? 0 : totalCgpa / students.size();
        System.out.println("Average Student CGPA: " + String.format("%.2f", avgCgpa));
        
        System.out.println(repeat("=", 50) + "\n");
    }
    
    /**
     * Helper method to repeat a string (Java 8 compatible)
     */
    private String repeat(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}