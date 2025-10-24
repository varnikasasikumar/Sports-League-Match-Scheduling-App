package Asgmt2;

public class DisciplinaryRecord extends Record {
    private Player player;
    private String action;

    public DisciplinaryRecord(Player player, String action) {
        this.player = player;
        this.action = action;
    }

    @Override
    public void showRecord() {
        System.out.println(player.getName() + " | Action: " + action);
    }
}
