package Asgmt2;

public class Match {
    private Fixture fixture;
    private Result result;

    public Match(Fixture fixture, Result result) {
        this.fixture = fixture;
        this.result = result;
        updateStandings();
    }

    private void updateStandings() {
        Team home = fixture.getHomeTeam();
        Team away = fixture.getAwayTeam();

        if (result.getHomeScore() > result.getAwayScore()) {
            home.updateStats(3, result.getHomeScore() - result.getAwayScore());
        } else if (result.getHomeScore() < result.getAwayScore()) {
            away.updateStats(3, result.getAwayScore() - result.getHomeScore());
        } else {
            home.updateStats(1, 0);
            away.updateStats(1, 0);
        }
    }

    public void showMatch() {
        fixture.showFixture();
        result.showResult();
    }
}
