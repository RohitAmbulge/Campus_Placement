package model;

public abstract class User {
    protected int userId;
    protected String email;
    protected String password;
    protected String name;
    
    public User(int userId, String email, String password, String name) {
        this.userId = userId;
        this.email = email;
        this.password = password;
        this.name = name;
    }
    
    // Abstract methods - must be implemented by subclasses
    public abstract boolean validateCredentials(String email, String password);
    public abstract void displayDashboard();
    
    // Concrete method - shared by all users
    public void sendNotification(String message) {
        System.out.println("📧 Notification to " + email + ": " + message);
    }
    
    // Getters
    public int getUserId() { return userId; }
    public String getEmail() { return email; }
    public String getName() { return name; }
}