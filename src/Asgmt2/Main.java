package Asgmt2;

import java.util.*;

public class Main {
    static List<Team> teams = new ArrayList<>();
    static List<Player> players = new ArrayList<>();
    static List<Fixture> fixtures = new ArrayList<>();
    static List<Match> matches = new ArrayList<>();
    static List<DisciplinaryRecord> records = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Sports League Menu ---");
            System.out.println("1. Add Team");
            System.out.println("2. Add Player");
            System.out.println("3. Create Fixture");
            System.out.println("4. Record Match Result");
            System.out.println("5. View Standings");
            System.out.println("6. View Disciplinary Log");
            System.out.println("7. Add Disciplinary Record");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt(); sc.nextLine();

            switch(choice) {
                case 1 -> addTeam();
                case 2 -> addPlayer();
                case 3 -> createFixture();
                case 4 -> recordMatch();
                case 5 -> Standing.showStandings(teams);
                case 6 -> showDisciplinary();
                case 7 -> addDisciplinary();
            }
        } while(choice != 0);
    }

    static void addTeam() {
        System.out.print("Enter team name: ");
        teams.add(new Team(sc.nextLine()));
        System.out.println("Team added!");
    }

    static void addPlayer() {
        if(teams.isEmpty()) { System.out.println("Add teams first!"); return; }
        System.out.print("Enter player name: ");
        String name = sc.nextLine();
        System.out.println("Select team:");
        for(int i=0;i<teams.size();i++) System.out.println(i + ". " + teams.get(i).getName());
        int t = sc.nextInt(); sc.nextLine();
        Player p = new Player(name);
        p.setTeam(teams.get(t));
        teams.get(t).addPlayer(p);
        players.add(p);
        System.out.println("Player added!");
    }

    static void createFixture() {
        if(teams.size()<2) { System.out.println("Need at least 2 teams!"); return; }
        System.out.println("Select home team:");
        for(int i=0;i<teams.size();i++) System.out.println(i + ". " + teams.get(i).getName());
        int h = sc.nextInt();
        System.out.println("Select away team:");
        int a = sc.nextInt(); sc.nextLine();
        if(h==a) { System.out.println("Cannot play against itself!"); return; }
        fixtures.add(new Fixture(teams.get(h), teams.get(a)));
        System.out.println("Fixture created!");
    }

    static void recordMatch() {
        if(fixtures.isEmpty()) { System.out.println("No fixtures available!"); return; }
        System.out.println("Select fixture:");
        for(int i=0;i<fixtures.size();i++) { System.out.print(i + ". "); fixtures.get(i).showFixture(); }
        int f = sc.nextInt(); sc.nextLine();
        System.out.print("Home score: "); int home = sc.nextInt();
        System.out.print("Away score: "); int away = sc.nextInt(); sc.nextLine();
        matches.add(new Match(fixtures.get(f), new Result(home, away)));
        System.out.println("Match recorded!");
    }

    static void addDisciplinary() {
        if(players.isEmpty()) { System.out.println("Add players first!"); return; }
        System.out.println("Select player:");
        for(int i=0;i<players.size();i++) System.out.println(i + ". " + players.get(i).getName());
        int p = sc.nextInt(); sc.nextLine();
        System.out.print("Action: ");
        records.add(new DisciplinaryRecord(players.get(p), sc.nextLine()));
        System.out.println("Disciplinary record added!");
    }

    static void showDisciplinary() {
        if(records.isEmpty()) { System.out.println("No records!"); return; }
        System.out.println("\n--- Disciplinary Log ---");
        for(DisciplinaryRecord r: records) r.showRecord();
    }
}
