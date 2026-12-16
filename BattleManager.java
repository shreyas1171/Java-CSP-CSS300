
public class BattleManager {
    private TeamManager teamManager;

    public void startBattle(TeamManager manager) {

        this.teamManager = teamManager;

        if (manager.getTeam().size() == 0) {
            System.out.println("You need to add characters before battling.");
            return;
        }

        Character opponent = new Warrior("Opponent");

        System.out.println("\nBattle started!");

        for (int i = 0; i < manager.getTeam().size(); i++) {

            Character character = manager.getTeam().get(i);

            if (character.getHealth() > 0 && opponent.getHealth() > 0) {
                System.out.println(character.getName() + " attacks!");
                character.basicAttack(opponent);
            }
        }

        System.out.println("Opponent Health: " + opponent.getHealth());

        if (opponent.getHealth() > 0) {
            System.out.println("The opponent survived!");
        } else {
            System.out.println("Your team won!");
        }
    }
}
