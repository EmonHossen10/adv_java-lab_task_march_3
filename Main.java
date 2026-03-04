public class Main {
    public static void main(String[] args) {

        // Messi plays in LaLiga
        LaLigaPlayer messi = new LaLigaPlayer("Lionel Messi", 30, 35, 5000000);

        // Ronaldo plays in Premier League
        PremierLeaguePlayer ronaldo = new PremierLeaguePlayer("Cristiano Ronaldo", 28, 33, 4500000);

        // Display Details
        messi.displayDetails("LaLiga");
        ronaldo.displayDetails("Premier League");
    }
}