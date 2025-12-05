package exceptions;

public class JobNotFoundException extends Exception {
    public JobNotFoundException(int jobId) {
        super("Job with ID " + jobId + " not found");
    }
}