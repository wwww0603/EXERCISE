package game;

public class AIPlayer {

    private Company company;

    public AIPlayer(Company company) {
        this.company = company;
    }

    public void makeDecision() {

        if (company.getProjects().isEmpty()) {
            return;
        }

        if (company.getCash() < 15000) {
            company.saveCashThisTurn();
            System.out.println("AI saves cash this turn.");
            return;
        }

        Project project = company.getStrategicProject();

        for (Employee employee : company.getEmployees()) {
            project.addEmployee(employee);
        }

        System.out.println("AI works aggressively.");
    }

    public Company getCompany() {
        return company;
    }
}