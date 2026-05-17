package exceptionsdemo;

public class Main {

    public static void main(String[] args) {

        try {

            double cost = SalaryCalculator.calculateSalaryCost(3, 5000);
            System.out.println("Salary cost: " + cost);

            Budget budget = new Budget(1000);

            budget.spend(300);
            System.out.println("Balance: " + budget.getBalance());

            budget.spend(800);

        }
        catch (InsufficientBudgetException e) {
            System.out.println("Budget error: " + e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }

        ProjectLoader loader = new ProjectLoader();

        try {
            loader.loadProject("");
        }
        catch (InvalidProjectFileException e) {
            System.out.println("Project loading error: " + e.getMessage());
        }

        try {

            Project project = new Project(10);

            project.addProgress(5);
            project.addProgress(5);
            project.addProgress(1);
        }
        catch (ProjectAlreadyFinishedException e) {
            System.out.println("Domain error: " + e.getMessage());
        }
        finally {
            System.out.println("Cleanup section reached.");
        }
    }
}