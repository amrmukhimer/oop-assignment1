public class Team {

    private String teamName;
    private FootballPlyear [] plyears;
    private int size;



    public Team (String teamName, int capacity){
        if (teamName == null || teamName.isEmpty()) {
            throw new IllegalArgumentException("Invalid team name");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        this.teamName = teamName;
        plyears = new FootballPlyear[capacity];
        size = 0;


    }


    public String getTeamName() {
        return teamName;
    }

    public int getCapacity() {
        return plyears.length;
    }

    public int getSize() {
        return size;
    }


    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public void setPlyears(FootballPlyear[] plyears) {
        this.plyears = plyears;
    }

    public void setSize(int size) {
        this.size = size;
    }



    public boolean addPlayer(FootballPlyear player) {

        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }

        if (size == plyears.length) {
            System.out.println("Team is full");
            return false;
        }

        if (searchPlayer(player.getId()) != null) {
            return false;
        }

        plyears[size] = player;
        size++;

        return true;
    }


    public FootballPlyear searchPlayer(int id) {

        for (int i = 0; i < size; i++) {

            if (plyears[i].getId() == id) {
                return plyears[i];
            }
        }

        return null;
    }






    public double averageGoals() {

        if (size == 0) {
            return 0;
        }

        int total = 0;

        for (int i = 0; i < size; i++) {
            total += plyears[i].getGoals();
        }

        return (double) total / size;
    }


    public int countActivePlayers() {

        int count = 0;

        for (int i = 0; i < size; i++) {

            if (plyears[i].isActive()) {
                count++;
            }
        }

        return count;
    }

    // Print all players
    public void printAllPlayers() {

        if (size == 0) {
            System.out.println("Team is empty");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(plyears[i]);
        }
    }

    public boolean removePlyear(int id) {
        return false;
    }
}
