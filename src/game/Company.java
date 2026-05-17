package game;

import java.util.ArrayList;
import java.util.List;

public class Company {

    private String name;
    private double cash;
    private int reputation;

    private List<Employee> employees;
    private List<Project> projects;

    private boolean savingCashThisTurn;

    public Company(String name, double cash) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Company name cannot be blank.");
        }

        if (cash < 0) {
            throw new IllegalArgumentException("Cash cannot be negative.");
        }

        this.name = name;
        this.cash = cash;
        this.reputation = 0;

        this.employees = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public void hire(Employee employee) {
        employees.add(employee);
    }

    public void addProject(Project project) {
        projects.add(project);
    }

    public void workOnProjects() {

        if (savingCashThisTurn) {
            return;
        }

        for (Project project : projects) {
            project.workOneTurn();
        }
    }

    public void paySalaries() {

        for (Employee employee : employees) {

            double salaryCost = employee.getSalary();

            if (savingCashThisTurn) {
                salaryCost *= 0.8;
            }

            cash -= salaryCost;
        }

        savingCashThisTurn = false;
    }

    public void collectRevenue() {

        for (Project project : projects) {

            if (project.isFinished() && !project.isPaid()) {

                cash += project.getReward();
                reputation += 10;

                project.markAsPaid();
            }
        }
    }

    public void saveCashThisTurn() {

        savingCashThisTurn = true;

        for (Project project : projects) {
            project.clearTeam();
        }
    }

    public void loseCash(double amount) {
        cash -= amount;
    }

    public boolean isBankrupt() {
        return cash < 0;
    }

    public double calculateCompanyValue() {

        return cash
                + reputation * 1000
                + countFinishedProjects() * 5000;
    }

    public int countFinishedProjects() {

        int count = 0;

        for (Project project : projects) {
            if (project.isFinished()) {
                count++;
            }
        }

        return count;
    }

    public boolean hasFinishedStrategicProject() {

        for (Project project : projects) {

            if (project.isStrategic() && project.isFinished()) {
                return true;
            }
        }

        return false;
    }

    public Project getStrategicProject() {

        for (Project project : projects) {
            if (project.isStrategic()) {
                return project;
            }
        }

        return null;
    }

    public String getName() {
        return name;
    }

    public double getCash() {
        return cash;
    }

    public int getReputation() {
        return reputation;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Project> getProjects() {
        return projects;
    }
}