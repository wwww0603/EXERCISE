package game;

public class Main {

    public static void main(String[] args) {

        Company playerCompany = new Company("Player TechCorp", 50000);

        playerCompany.hire(new Developer("Anna", 8, 7000));
        playerCompany.hire(new Tester("Piotr", 6, 6000));
        playerCompany.hire(new Manager("Maria", 5, 8000));

        playerCompany.addProject(
                new Project(
                        "Strategic AI Platform",
                        60,
                        30000,
                        true
                )
        );

        Company aiCompany = new Company("AI Systems Ltd", 50000);

        aiCompany.hire(new Developer("Bot Dev", 7, 6500));
        aiCompany.hire(new Tester("Bot Tester", 5, 5500));
        aiCompany.hire(new Manager("Bot Manager", 4, 7500));

        aiCompany.addProject(
                new Project(
                        "Competing AI Platform",
                        60,
                        30000,
                        true
                )
        );

        AIPlayer aiPlayer = new AIPlayer(aiCompany);

        GameEngine engine = new GameEngine(playerCompany, aiPlayer, 12);

        engine.run();
    }
}