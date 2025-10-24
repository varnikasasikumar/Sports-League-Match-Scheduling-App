package Asgmt2;

import java.util.*;

public class Standing {
    public static void showStandings(List<Team> teams) {
        teams.sort((t1, t2) -> t2.getPoints() != t1.getPoints() 
                                ? t2.getPoints() - t1.getPoints() 
                                : t2.getGoalDifference() - t1.getGoalDifference());

        System.out.println("\n--- League Standings ---");
        for (Team t : teams) t.showTeam();
    }
}
