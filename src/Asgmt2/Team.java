package Asgmt2;

import java.util.*;

public class Team {
    private String name;
    private List<Player> players = new ArrayList<>();
    private int points = 0;
    private int goalDifference = 0;

    public Team(String name) { this.name = name; }

    public String getName() { return name; }
    public int getPoints() { return points; }
    public int getGoalDifference() { return goalDifference; }

    public void addPlayer(Player p) {
        players.add(p);
        p.setTeam(this);
    }

    public void updateStats(int points, int gd) {
        this.points += points;
        this.goalDifference += gd;
    }

    public void showTeam() {
        System.out.println(name + " | Points: " + points + " | GD: " + goalDifference);
    }
}
