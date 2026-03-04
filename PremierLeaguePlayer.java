class PremierLeaguePlayer extends FootballPlayer {

    public PremierLeaguePlayer(String name, int goals, int matchesPlayed, double monthlySalary) {
        super(name, goals, matchesPlayed, monthlySalary);
    }

    @Override
    public double calculateGoalRate() {
        return (double) goals / matchesPlayed;
    }
}