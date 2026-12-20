//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    public static void main(String[] args) {

        System.out.println("FOOTBALL TEAM MANAGEMENT SYSTEM");

        // Create team
        Team team = new Team("Real Madrid", 3);

        // Create players
        FootballPlyear p1 = new FootballPlyear(
                "Ronaldo", 39, "Forward", 20, 1000,true);

        FootballPlyear p2 = new FootballPlyear(
                "Messi", 36, "Forward"
        );

        FootballPlyear p3 = new FootballPlyear(
                "Modric", 38, "Midfielder", 10, 2000, true);

        FootballPlyear p4 = new FootballPlyear(
                "Ramos", 37, "Defender"
        );

        // Test getters
        System.out.println("\nPLAYER INFORMATION");

        System.out.println("ID: " + p1.getId());
        System.out.println("Name: " + p1.getName());
        System.out.println("Age: " + p1.getAge());
        System.out.println("Position: " + p1.getPosition());
        System.out.println("Goals: " + p1.getGoals());
        System.out.println("Salary: " + p1.getSalary());
        System.out.println("Active: " + p1.isActive());

        // Test setters
        p1.setAge(40);
        p1.setGoals(21);
        p1.setSalary(1500);

        // Test behaviour methods
        p1.scoreGoal();
        p1.changePosition("Striker");
        p1.addBonus(500);

        p2.retire();

        System.out.println("\nAFTER CHANGES");
        System.out.println(p1);

        // Add players
        System.out.println("\nADD PLAYERS");

        System.out.println(team.addPlayer(p1));
        System.out.println(team.addPlayer(p2));
        System.out.println(team.addPlayer(p3));

        // Test full team
        System.out.println("\nADD FOURTH PLAYER");
        System.out.println(team.addPlayer(p4));

        // Print players
        System.out.println("\nALL PLAYERS");
        team.printAllPlayers();

        // Search player
        System.out.println("\nSEARCH PLAYER");

        FootballPlyear result = team.searchPlayer(p1.getId());

        if (result != null) {
            System.out.println("Player found: " + result);
        } else {
            System.out.println("Player not found");
        }

        // Statistics
        System.out.println("\nTEAM STATISTICS");

        System.out.println("Team: " + team.getTeamName());
        System.out.println("Size: " + team.getSize());
        System.out.println("Capacity: " + team.getCapacity());
        System.out.println("Average goals: " + team.averageGoals());
        System.out.println("Active players: " + team.countActivePlayers());

        // Remove player
        System.out.println("\nREMOVE PLAYER");

        System.out.println(team.removePlyear(p1.getId()));

        team.printAllPlayers();

        // Empty team test
        System.out.println("\nEMPTY TEAM");

        Team emptyTeam = new Team("Empty Team", 2);

        emptyTeam.printAllPlayers();

        System.out.println("Average: " + emptyTeam.averageGoals());


        System.out.println("\nPROGRAM FINISHED");
    }
}
