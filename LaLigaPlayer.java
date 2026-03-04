class LaLigaPlayer extends FootballPlayer {

    public LaLigaPlayer(String name, int goals, int matchesPlayed, double monthlySalary) {
        super(name, goals, matchesPlayed, monthlySalary);
    }

    @Override
    public double calculateGoalRate() {
        return (double) goals / matchesPlayed;
    }
}