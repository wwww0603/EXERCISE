package exceptionsdemo;

public class ProjectAlreadyFinishedException extends RuntimeException {

    public ProjectAlreadyFinishedException(String message) {
        super(message);
    }
}