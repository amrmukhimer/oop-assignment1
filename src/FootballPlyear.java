public class FootballPlyear {

    private static int  nextId =1;

    private final int id;
    private String name;
    private int age;
    private String position;
    private int goals;
    private double salary;
    private boolean active;


    public FootballPlyear(String name, int age, String position, int goals, double salary, boolean active){

        this.id = nextId++;

        setName(name);
        setAge(age);
        setPosition(position);
        setGoals(goals);
        setSalary(salary);

        this.active = active;


    }

    public FootballPlyear(String name, int age, String position) {
        this(name, age, position, 0, 0.0, true);
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPosition() {
        return position;
    }

    public int getGoals() {
        return goals;
    }

    public double getSalary() {
        return salary;
    }

    public boolean isActive() {
        return active;
    }



    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Player name cannot be empty."
            );
        }
        this.name = name.trim();
    }

    public void setAge(int age) {
        if (age < 16 || age > 50) {
            throw new IllegalArgumentException(
                    "Age must be between 16 and 50."
            );
        }
        this.age = age;
    }

    public void setPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Position cannot be empty."
            );
        }
        this.position = position.trim();
    }

    public void setGoals(int goals) {
        if (goals < 0) {
            throw new IllegalArgumentException(
                    "Goals cannot be negative."
            );
        }
        this.goals = goals;
    }

    public void setSalary(double salary) {

        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }

        this.salary = salary;
    }




    public void scoreGoal() {
        goals++;
    }




    public void addBonus(double bonus) {

        if (bonus < 0) {
            throw new IllegalArgumentException("Bonus cannot be negative");
        }

        salary = salary + bonus;
    }



    public void changePosition(String newPosition) {
        setPosition(newPosition);
    }

    public void retire(){
        active = false;
    }




    @Override
    public String toString() {
        return "Player ID: " + id
                + ", Name: " + name
                + ", Age: " + age
                + ", Position: " + position
                + ", Goals: " + goals
                + ", Salary: " + salary
                + ", Active: " + active;
    }
}
