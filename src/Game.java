import java.util.Random;
import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose your character:\n" +
                            "1. Warrior\n" +
                            "2. Mage \n" +
                            "3. Archer\n");
        int choice = scanner.nextInt();
        Character player = switch (choice){
            case 1 -> new Warrior("Warrior");
            case 2 -> new Mage("Mage");
            case 3 -> new Archer("Archer");
            default -> new Warrior("Warrior");
        };
        Character enemy = switch (new Random().nextInt(3)){
            case 0 -> new Warrior("Ork Warrior");
            case 1 -> new Mage("The Dark Mage");
            default -> new Archer("Skeleton Archer");
        };

        BattleArena arena = new BattleArena(player, enemy);
        arena.startBattle();

        System.out.println("ty for playing");
    }
}