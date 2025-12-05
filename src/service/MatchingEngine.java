package service;

import model.*;
import java.util.*;

public class MatchingEngine {
    
    /**
     * Calculate skill match percentage between student and job
     * THIS IS THE CORE ALGORITHM!
     */
    public double calculateMatchPercentage(Student student, Job job) {
        HashSet<String> studentSkills = student.getSkills();
        HashSet<String> requiredSkills = job.getRequiredSkills();
        
        if (requiredSkills.isEmpty()) {
            return 0.0;
        }
        
        // Find common skills (intersection)
        HashSet<String> commonSkills = new HashSet<>(studentSkills);
        commonSkills.retainAll(requiredSkills); // Keep only common elements
        
        // Calculate percentage
        double matchPercentage = (commonSkills.size() * 100.0) / requiredSkills.size();
        return matchPercentage;
    }
    
    /**
     * Get recommended jobs for a student (sorted by match %)
     */
    public ArrayList<Job> getRecommendedJobs(Student student, HashMap<Integer, Job> allJobs) {
        ArrayList<JobMatch> jobMatches = new ArrayList<>();
        
        // Calculate match for each job
        for (Job job : allJobs.values()) {
            // Check CGPA eligibility first
            if (student.getCgpa() >= job.getMinCgpa()) {
                double matchPercentage = calculateMatchPercentage(student, job);
                
                // Only recommend if match > 40%
                if (matchPercentage > 40) {
                    jobMatches.add(new JobMatch(job, matchPercentage));
                }
            }
        }
        
        // Sort by match percentage (descending)
        jobMatches.sort((a, b) -> Double.compare(b.matchPercentage, a.matchPercentage));
        
        // Extract jobs
        ArrayList<Job> recommendedJobs = new ArrayList<>();
        for (JobMatch jm : jobMatches) {
            recommendedJobs.add(jm.job);
        }
        
        return recommendedJobs;
    }
    
    /**
     * Get recommended students for a job (sorted by match %)
     */
    public ArrayList<Student> getRecommendedStudents(Job job, HashMap<Integer, Student> allStudents) {
        ArrayList<StudentMatch> studentMatches = new ArrayList<>();
        
        // Calculate match for each student
        for (Student student : allStudents.values()) {
            // Check CGPA eligibility
            if (student.getCgpa() >= job.getMinCgpa()) {
                double matchPercentage = calculateMatchPercentage(student, job);
                
                // Only recommend if match > 50%
                if (matchPercentage > 50) {
                    studentMatches.add(new StudentMatch(student, matchPercentage));
                }
            }
        }
        
        // Sort by match percentage (descending), then by CGPA
        studentMatches.sort((a, b) -> {
            int matchCompare = Double.compare(b.matchPercentage, a.matchPercentage);
            if (matchCompare != 0) return matchCompare;
            return Double.compare(b.student.getCgpa(), a.student.getCgpa());
        });
        
        // Extract students
        ArrayList<Student> recommendedStudents = new ArrayList<>();
        for (StudentMatch sm : studentMatches) {
            recommendedStudents.add(sm.student);
        }
        
        return recommendedStudents;
    }
    
    // Helper classes for sorting
    private static class JobMatch {
        Job job;
        double matchPercentage;
        JobMatch(Job job, double matchPercentage) {
            this.job = job;
            this.matchPercentage = matchPercentage;
        }
    }
    
    private static class StudentMatch {
        Student student;
        double matchPercentage;
        StudentMatch(Student student, double matchPercentage) {
            this.student = student;
            this.matchPercentage = matchPercentage;
        }
    }
}