package exceptionsdemo;

public class SalaryCalculator {

    public static double calculateSalaryCost(int employees, double salary) {

        if (employees <= 0) {
            throw new IllegalArgumentException("Employees must be positive.");
        }

        if (salary < 0) {
            throw new IllegalArgumentException("Salary must not be negative.");
        }

        return employees * salary;
    }
}