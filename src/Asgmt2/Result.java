package Asgmt2;

public class Result {
    private int homeScore, awayScore;

    public Result(int homeScore, int awayScore) {
        this.homeScore = homeScore;
        this.awayScore = awayScore;
    }

    public int getHomeScore() { return homeScore; }
    public int getAwayScore() { return awayScore; }

    public void showResult() {
        System.out.println("Result: " + homeScore + " - " + awayScore);
    }
}

