package game;

import java.util.Scanner;

public class GameEngine {

    private Company playerCompany;
    private AIPlayer aiPlayer;

    private Scanner scanner;

    private int turn;
    private int maxTurns;

    private GameResult result;

    public GameEngine(Company playerCompany, AIPlayer aiPlayer, int maxTurns) {

        this.playerCompany = playerCompany;
        this.aiPlayer = aiPlayer;

        this.maxTurns = maxTurns;

        this.turn = 1;
        this.result = GameResult.IN_PROGRESS;

        this.scanner = new Scanner(System.in);
    }

    public void run() {

        while (result == GameResult.IN_PROGRESS) {

            showState();

            playerDecision();

            aiPlayer.makeDecision();

            processTurn();

            processRandomEvent();

            evaluateGameResult();

            turn++;
        }

        showFinalResult();

        scanner.close();
    }

    private void playerDecision() {

        System.out.println();
        System.out.println("Choose action:");
        System.out.println("1. Assign all employees to strategic project");
        System.out.println("2. Skip decision");
        System.out.println("3. Save cash this turn");

        System.out.print("Your choice: ");

        int choice = scanner.nextInt();

        if (choice == 1) {
            assignAllEmployeesToStrategicProject(playerCompany);
        }

        if (choice == 3) {
            playerCompany.saveCashThisTurn();
        }
    }

    private void assignAllEmployeesToStrategicProject(Company company) {

        Project strategicProject = company.getStrategicProject();

        for (Employee employee : company.getEmployees()) {
            strategicProject.addEmployee(employee);
        }
    }

    private void processTurn() {

        playerCompany.workOnProjects();
        aiPlayer.getCompany().workOnProjects();

        playerCompany.paySalaries();
        aiPlayer.getCompany().paySalaries();

        playerCompany.collectRevenue();
        aiPlayer.getCompany().collectRevenue();
    }

    private void processRandomEvent() {

        if (turn % 3 == 0) {

            System.out.println("Market crisis! Both companies lose 3000 cash.");

            playerCompany.loseCash(3000);
            aiPlayer.getCompany().loseCash(3000);
        }
    }

    private void evaluateGameResult() {

        Company aiCompany = aiPlayer.getCompany();

        if (playerCompany.isBankrupt()) {
            result = GameResult.AI_WINS;
            return;
        }

        if (aiCompany.isBankrupt()) {
            result = GameResult.PLAYER_WINS;
            return;
        }

        if (playerCompany.getReputation() >= 50) {
            result = GameResult.PLAYER_WINS;
            return;
        }

        if (aiCompany.getReputation() >= 50) {
            result = GameResult.AI_WINS;
            return;
        }

        if (turn >= maxTurns) {

            double playerValue = playerCompany.calculateCompanyValue();
            double aiValue = aiCompany.calculateCompanyValue();

            if (playerValue > aiValue) {
                result = GameResult.PLAYER_WINS;
            }
            else if (aiValue > playerValue) {
                result = GameResult.AI_WINS;
            }
            else {
                result = GameResult.DRAW;
            }
        }
    }

    private void showState() {

        System.out.println();
        System.out.println("========== TURN " + turn + " ==========");

        showCompany(playerCompany);
        showCompany(aiPlayer.getCompany());
    }

    private void showCompany(Company company) {

        System.out.println();
        System.out.println("Company: " + company.getName());
        System.out.println("Cash: " + company.getCash());
        System.out.println("Reputation: " + company.getReputation());
        System.out.println("Value: " + company.calculateCompanyValue());

        for (Project project : company.getProjects()) {

            System.out.println(
                    project.getName()
                            + " progress: "
                            + project.getProgress()
                            + "/"
                            + project.getRequiredWork()
            );
        }
    }

    private void showFinalResult() {

        System.out.println();
        System.out.println("========== GAME OVER ==========");
        System.out.println("Result: " + result);
    }
}