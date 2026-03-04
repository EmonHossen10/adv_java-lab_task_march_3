public abstract class FootballPlayer {

    protected String name;
    protected int goals;
    private double monthlySalary;  
    protected int matchesPlayed;

    // Constructor
    public FootballPlayer(String name, int goals, int matchesPlayed, double monthlySalary) {
        this.name = name;
        this.goals = goals;
        this.matchesPlayed = matchesPlayed;
        this.monthlySalary = monthlySalary;
    }


    public double getMonthlySalary() {
        return monthlySalary;
    }


    public abstract double calculateGoalRate();


    public void displayDetails(String league) {
        System.out.println("Player Name: " + name);
        System.out.println("League: " + league);
        System.out.println("Goals Scored: " + goals);
        System.out.println("Matches Played: " + matchesPlayed);
        System.out.println("Goal Rate: " + calculateGoalRate());
        System.out.println("-----------------------------");
    }
}

class Striker extends FootballPlayer {
    public Striker(String name, int goals, int matchesPlayed, double monthlySalary) {
        super(name, goals, matchesPlayed, monthlySalary);
    }

    @Override
    public double calculateGoalRate() {
        return matchesPlayed > 0 ? (double) goals / matchesPlayed : 0;
    }

    public static void main(String[] args) {
        Striker player = new Striker("Cristiano Ronaldo", 50, 40, 500000);
        player.displayDetails("Premier League");
    }
}