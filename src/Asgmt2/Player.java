package Asgmt2;

public class Player {
    private String name;
    private Team team;

    public Player(String name) { this.name = name; }

    public String getName() { return name; }
    public Team getTeam() { return team; }
    public void setTeam(Team t) { this.team = t; }

    public void showPlayer() {
        System.out.println(name + " | Team: " + (team != null ? team.getName() : "Unassigned"));
    }
}
