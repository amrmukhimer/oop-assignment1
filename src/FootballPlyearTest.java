
public class FootballPlyearTest {

    public static void main(String[] args) {

        System.out.println("FOOTBALL PLAYER TESTS");

        // Test 1: Create player
        FootballPlyear p1 = new FootballPlyear(
                "Ronaldo", 39, "Forward"
        );

        check("Create player",p1.getName().equals("Ronaldo"));

        // Test 2: Score goal
        p1.scoreGoal();

        check("Score goal",
                p1.getGoals() == 1);

        // Test 3: Change position
        p1.changePosition("Striker");

        check("Change position",
                p1.getPosition().equals("Striker"));

        // Test 4: Retire player
        p1.retire();

        check("Retire player",
                !p1.isActive());

        // Test 5: Minimum age
        FootballPlyear p2 = new FootballPlyear(
                "Player 2", 16, "Defender"
        );

        check("Minimum age",
                p2.getAge() == 16);

        // Test 6: Add player to team
        Team team = new Team("Test Team", 1);

        check("Add player",
                team.addPlayer(p2));

        // Test 7: Full team
        FootballPlyear p3 = new FootballPlyear(
                "Player 3", 25, "Forward"
        );

        check("Full team",
                !team.addPlayer(p3));

        // Test 8: Search player
        check("Search player",
                team.searchPlayer(p2.getId()) == p2);



        // Test 10: Empty team
        check("Empty team",
                team.averageGoals() == 0);



        System.out.println("\nTESTS FINISHED");
    }

    // Check method
    public static void check(String name, boolean result) {

        if (result) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name);
        }
    }
}
