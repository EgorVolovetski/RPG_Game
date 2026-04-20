import java.util.Scanner;
import java.util.Random;
public class BattleArena {
    private Character player;
    private Character enemy;
    private Scanner scanner = new Scanner(System.in);
    private Random random = new Random();

    public BattleArena(Character player, Character enemy){
        this.player = player;
        this.enemy = enemy;
    }

    public void startBattle() {
        System.out.println("The battle between " + player.getName() + " and " + enemy.getName() + " started");
        while (player.isAlive() && enemy.isAlive()) {
            while (true) {
                System.out.println("Your turn\n" +
                        "1. Attack\n" +
                        "2. Use ability\n");

                int choice = scanner.nextInt();
                if (choice == 1){ player.attack(enemy);break;}
                else if (choice == 2) {
                    if (!player.canUseAbility()) {
                        System.out.println("Wait " + player.getCurrentCooldown() + " turns.");
                    } else if (player instanceof SpecialAbility ability) {
                        ability.useAbility(enemy);
                        break;
                    }
                } else System.out.println("Wrong choice");

                if (!enemy.isAlive()) {
                    System.out.println("The enemy was defeated");
                    break;
                }
            }
            System.out.println("Enemies turn");
            if (enemy instanceof SpecialAbility ability && enemy.canUseAbility() && random.nextBoolean()) {
                ability.useAbility(player);
            } else {
                enemy.attack(player);
            }

            if (!player.isAlive()) {
                System.out.println("You are dead, ebat` ti loh");
                break;
            }
            player.decreaseAbilityCooldown();
            enemy.decreaseAbilityCooldown();
        }
    }
}
