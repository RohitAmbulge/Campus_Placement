package model;

import java.util.*;
import exceptions.*;

public class Student extends User implements Comparable<Student> {
    private String degree;
    private double cgpa;
    private String college;
    private HashSet<String> skills;
    
    public Student(int userId, String email, String password, String name,
                   String degree, double cgpa, String college) {
        super(userId, email, password, name);
        this.degree = degree;
        this.cgpa = cgpa;
        this.college = college;
        this.skills = new HashSet<>();
    }
    
    // Add skill with validation
    public void addSkill(String skill) throws InvalidSkillException {
        if (skill == null || skill.trim().isEmpty()) {
            throw new InvalidSkillException("Skill cannot be empty");
        }
        skills.add(skill.toLowerCase().trim());
    }
    
    // Remove skill
    public void removeSkill(String skill) {
        skills.remove(skill.toLowerCase().trim());
    }
    
    @Override
    public boolean validateCredentials(String email, String password) {
        return this.email.equals(email) && this.password.equals(password);
    }
    
    @Override
    public void displayDashboard() {
        System.out.println("=== Student Dashboard ===");
        System.out.println("Name: " + name);
        System.out.println("CGPA: " + cgpa);
        System.out.println("College: " + college);
        System.out.println("Skills: " + skills);
    }
    
    @Override
    public int compareTo(Student other) {
        return Double.compare(other.cgpa, this.cgpa); // Descending order
    }
    
    // Getters
    public HashSet<String> getSkills() { return skills; }
    public double getCgpa() { return cgpa; }
    public String getDegree() { return degree; }
    public String getCollege() { return college; }
    
    @Override
    public String toString() {
        return "Student{" + name + ", CGPA: " + cgpa + ", Skills: " + skills + "}";
    }
}