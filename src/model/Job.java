package model;

import java.util.*;
import exceptions.*;

public class Job {
    private int jobId;
    private int companyId;
    private String title;
    private String description;
    private HashSet<String> requiredSkills;
    private double minCgpa;
    private String location;
    private double salary;
    
    public Job(int jobId, int companyId, String title, String description,
               double minCgpa, String location, double salary) {
        this.jobId = jobId;
        this.companyId = companyId;
        this.title = title;
        this.description = description;
        this.minCgpa = minCgpa;
        this.location = location;
        this.salary = salary;
        this.requiredSkills = new HashSet<>();
    }
    
    // Add required skill
    public void addRequiredSkill(String skill) throws InvalidSkillException {
        if (skill == null || skill.trim().isEmpty()) {
            throw new InvalidSkillException("Skill cannot be empty");
        }
        requiredSkills.add(skill.toLowerCase().trim());
    }
    
    // Getters
    public int getJobId() { return jobId; }
    public int getCompanyId() { return companyId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public HashSet<String> getRequiredSkills() { return requiredSkills; }
    public double getMinCgpa() { return minCgpa; }
    public String getLocation() { return location; }
    public double getSalary() { return salary; }
    
    @Override
    public String toString() {
        return "Job{" + title + ", Skills: " + requiredSkills + 
               ", CGPA: " + minCgpa + ", Salary: " + salary + "}";
    }
}