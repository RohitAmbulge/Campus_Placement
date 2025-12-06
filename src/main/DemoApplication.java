package main;

import service.*;
import model.*;
import java.util.*;

public class DemoApplication {
    
    public static void main(String[] args) {
        try {
            System.out.println("╔════════════════════════════════════════════════════╗");
            System.out.println("║   SMART CAMPUS PLACEMENT RECOMMENDATION SYSTEM    ║");
            System.out.println("╚════════════════════════════════════════════════════╝");
            
            // Initialize system
            PlacementSystem system = new PlacementSystem();
            
            // Load data from database
            system.loadDataFromDatabase();
            
            // Display statistics
            system.displayStatistics();
            
            // Demo 1: Show all students
            demo1_ShowAllStudents(system);
            
            // Demo 2: Show all jobs
            demo2_ShowAllJobs(system);
            
            // Demo 3: Job recommendations for Alice
            demo3_JobRecommendationsForStudent(system, 1, "Alice Smith");
            
            // Demo 4: Job recommendations for Bob
            demo3_JobRecommendationsForStudent(system, 2, "Bob Johnson");
            
            // Demo 5: Candidate recommendations for Java Developer job
            demo4_CandidateRecommendationsForJob(system, 1, "Java Backend Developer");
            
            // Demo 6: Show match percentages for all student-job combinations
            demo5_MatchMatrix(system);
            
            System.out.println("\n╔════════════════════════════════════════════════════╗");
            System.out.println("║           DEMO COMPLETED SUCCESSFULLY! 🎉          ║");
            System.out.println("╚════════════════════════════════════════════════════╝\n");
            
        } catch (Exception e) {
            System.err.println("\n❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Helper: Repeat string (Java 8 compatible) - DEFINED FIRST!
     */
    private static String repeat(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
    
    /**
     * DEMO 1: Display all students with their skills
     */
    private static void demo1_ShowAllStudents(PlacementSystem system) {
        System.out.println("\n" + repeat("=", 70));
        System.out.println("DEMO 1: ALL STUDENTS IN DATABASE");
        System.out.println(repeat("=", 70));
        
        HashMap<Integer, Student> students = system.getAllStudents();
        
        for (Student student : students.values()) {
            System.out.println("\n👤 " + student.getName());
            System.out.println("   ID: " + student.getUserId());
            System.out.println("   Email: " + student.getEmail());
            System.out.println("   College: " + student.getCollege());
            System.out.println("   Degree: " + student.getDegree());
            System.out.println("   CGPA: " + student.getCgpa());
            System.out.println("   Skills: " + student.getSkills());
        }
    }
    
    /**
     * DEMO 2: Display all jobs with required skills
     */
    private static void demo2_ShowAllJobs(PlacementSystem system) {
        System.out.println("\n" + repeat("=", 70));
        System.out.println("DEMO 2: ALL JOBS IN DATABASE");
        System.out.println(repeat("=", 70));
        
        HashMap<Integer, Job> jobs = system.getAllJobs();
        
        for (Job job : jobs.values()) {
            System.out.println("\n💼 " + job.getTitle());
            System.out.println("   ID: " + job.getJobId());
            System.out.println("   Location: " + job.getLocation());
            System.out.println("   Min CGPA: " + job.getMinCgpa());
            System.out.println("   Salary: ₹" + String.format("%,.0f", job.getSalary()));
            System.out.println("   Required Skills: " + job.getRequiredSkills());
        }
    }
    
    /**
     * DEMO 3: Show job recommendations for a specific student
     */
    private static void demo3_JobRecommendationsForStudent(
            PlacementSystem system, int studentId, String studentName) {
        
        System.out.println("\n" + repeat("=", 70));
        System.out.println("DEMO 3: JOB RECOMMENDATIONS FOR " + studentName.toUpperCase());
        System.out.println(repeat("=", 70));
        
        Student student = system.getStudent(studentId);
        if (student == null) {
            System.out.println("❌ Student not found!");
            return;
        }
        
        System.out.println("\n📋 Student Profile:");
        System.out.println("   Name: " + student.getName());
        System.out.println("   CGPA: " + student.getCgpa());
        System.out.println("   Skills: " + student.getSkills());
        
        ArrayList<Job> recommendations = system.getJobRecommendations(studentId);
        
        if (recommendations.isEmpty()) {
            System.out.println("\n❌ No matching jobs found (need >40% match)");
        } else {
            System.out.println("\n✅ Found " + recommendations.size() + " matching job(s):\n");
            
            int rank = 1;
            for (Job job : recommendations) {
                try {
                    double matchPercentage = system.calculateMatch(studentId, job.getJobId());
                    
                    System.out.println("🏆 Rank #" + rank);
                    System.out.println("   Job: " + job.getTitle());
                    System.out.println("   Location: " + job.getLocation());
                    System.out.println("   Salary: ₹" + String.format("%,.0f", job.getSalary()));
                    System.out.println("   Match: " + String.format("%.1f", matchPercentage) + "%");
                    System.out.println("   Required Skills: " + job.getRequiredSkills());
                    System.out.println("   Student Has: " + getMatchingSkills(student, job));
                    System.out.println();
                    
                    rank++;
                } catch (Exception e) {
                    // Skip
                }
            }
        }
    }
    
    /**
     * DEMO 4: Show candidate recommendations for a specific job
     */
    private static void demo4_CandidateRecommendationsForJob(
            PlacementSystem system, int jobId, String jobTitle) {
        
        System.out.println("\n" + repeat("=", 70));
        System.out.println("DEMO 4: CANDIDATE RECOMMENDATIONS FOR " + jobTitle.toUpperCase());
        System.out.println(repeat("=", 70));
        
        try {
            Job job = system.getJob(jobId);
            
            System.out.println("\n💼 Job Details:");
            System.out.println("   Title: " + job.getTitle());
            System.out.println("   Min CGPA: " + job.getMinCgpa());
            System.out.println("   Required Skills: " + job.getRequiredSkills());
            
            ArrayList<Student> candidates = system.getStudentRecommendations(jobId);
            
            if (candidates.isEmpty()) {
                System.out.println("\n❌ No matching candidates found (need >50% match)");
            } else {
                System.out.println("\n✅ Found " + candidates.size() + " matching candidate(s):\n");
                
                int rank = 1;
                for (Student student : candidates) {
                    double matchPercentage = system.calculateMatch(student.getUserId(), jobId);
                    
                    System.out.println("🎓 Rank #" + rank);
                    System.out.println("   Name: " + student.getName());
                    System.out.println("   College: " + student.getCollege());
                    System.out.println("   CGPA: " + student.getCgpa());
                    System.out.println("   Match: " + String.format("%.1f", matchPercentage) + "%");
                    System.out.println("   Skills: " + student.getSkills());
                    System.out.println("   Matching Skills: " + getMatchingSkills(student, job));
                    System.out.println();
                    
                    rank++;
                }
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
    
    /**
     * DEMO 5: Show match matrix for all students and jobs
     */
    private static void demo5_MatchMatrix(PlacementSystem system) {
        System.out.println("\n" + repeat("=", 70));
        System.out.println("DEMO 5: MATCH PERCENTAGE MATRIX");
        System.out.println(repeat("=", 70));
        System.out.println("\nThis shows the skill match % between each student and job:\n");
        
        HashMap<Integer, Student> students = system.getAllStudents();
        HashMap<Integer, Job> jobs = system.getAllJobs();
        
        // Print header
        System.out.printf("%-20s", "Student \\ Job");
        for (Job job : jobs.values()) {
            System.out.printf("%-25s", truncate(job.getTitle(), 24));
        }
        System.out.println();
        System.out.println(repeat("-", 70));
        
        // Print each student's match with all jobs
        for (Student student : students.values()) {
            System.out.printf("%-20s", truncate(student.getName(), 19));
            
            for (Job job : jobs.values()) {
                try {
                    double match = system.calculateMatch(student.getUserId(), job.getJobId());
                    String matchStr = String.format("%.1f%%", match);
                    
                    // Color code: >70% excellent, >50% good, <50% poor
                    if (match >= 70) {
                        System.out.printf("%-25s", "🟢 " + matchStr);
                    } else if (match >= 50) {
                        System.out.printf("%-25s", "🟡 " + matchStr);
                    } else {
                        System.out.printf("%-25s", "🔴 " + matchStr);
                    }
                } catch (Exception e) {
                    System.out.printf("%-25s", "N/A");
                }
            }
            System.out.println();
        }
        
        System.out.println("\n🟢 Excellent Match (≥70%)  |  🟡 Good Match (≥50%)  |  🔴 Poor Match (<50%)");
    }
    
    /**
     * Helper: Get matching skills between student and job
     */
    private static HashSet<String> getMatchingSkills(Student student, Job job) {
        HashSet<String> matching = new HashSet<String>(student.getSkills());
        matching.retainAll(job.getRequiredSkills());
        return matching;
    }
    
    /**
     * Helper: Truncate string to max length
     */
    private static String truncate(String str, int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }
}