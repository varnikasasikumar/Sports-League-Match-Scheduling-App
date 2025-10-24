package Asgmt2;

public class Fixture {
    private Team homeTeam, awayTeam;

    public Fixture(Team home, Team away) {
        this.homeTeam = home;
        this.awayTeam = away;
    }

    public Team getHomeTeam() { return homeTeam; }
    public Team getAwayTeam() { return awayTeam; }

    public void showFixture() {
        System.out.println(homeTeam.getName() + " vs " + awayTeam.getName());
    }
}

