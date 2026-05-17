package exceptionsdemo;

public class Project {

    private int progress;
    private final int requiredWork;

    public Project(int requiredWork) {

        if (requiredWork <= 0) {
            throw new IllegalArgumentException(
                    "Required work must be positive."
            );
        }

        this.requiredWork = requiredWork;
        this.progress = 0;
    }

    public void addProgress(int amount) {

        if (isFinished()) {
            throw new ProjectAlreadyFinishedException(
                    "Cannot add progress to a finished project."
            );
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }

        progress += amount;

        if (progress > requiredWork) {
            progress = requiredWork;
        }
    }

    public boolean isFinished() {
        return progress >= requiredWork;
    }
}