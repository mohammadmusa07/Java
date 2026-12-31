import java.util.Scanner;
import java.util.Random;

public class DiceRoller {
    public static void main(String[] agrs) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        System.out.println("WELCOME TO DICE ROILLER");
        System.out.println("HOW MANY TIMES WOULD YOU LIKE TO ROLL?");
        int noOfDice = sc.nextInt();
        int totalRolls = 0;

        if (noOfDice > 0) {
            for (int i = 1; i <= noOfDice; i++) {
                int diceValue = random.nextInt(1, 7);
                printDice(diceValue);
                System.out.println("YOU ROLLED " + diceValue);
                totalRolls += totalRolls;
            }
        } else {
            System.out.println("IT SHOULD BE A POSITIVE NON ZERO INTEGER");
        }
        System.out.println("TOTAL NUMBER = " + totalRolls);

        sc.close();
    }

    static void printDice(int diceValue) {
        switch (diceValue) {
            case 1:
                System.out.println("""
                                                        _ _ _ _ _
                                                        |        |
                                                        |   ⚪️   |
                                                        |_ _ _ _ |
                        """);

                break;
            case 2:
                System.out.println("""
                                                        _ _ _ _ _
                                                        |⚪️      |
                                                        |        |
                                                        |_ _ _ ⚪️|
                        """);
                break;
            case 3:
                System.out.println("""
                                                        _ _ _ _ _
                                                        |⚪️      |
                                                        |   ⚪️   |
                                                        |_ _ _ ⚪️|
                        """);
                break;

            case 4:
                System.out.println("""
                                                        _ _ _ _ _
                                                        |⚪️      ⚪️|
                                                        |          |
                                                        |⚪️_ _ _ ⚪️|
                        """);
                break;

            case 5:
                System.out.println("""
                                                        _ _ _ _ _
                                                        |⚪️      ⚪️|
                                                        |    ⚪️    |
                                                        |⚪️_ _ _ ⚪️|
                        """);
                break;

            case 6:
                System.out.println("""
                                                        _ _ _ _ _
                                                        |⚪️      ⚪️|
                                                        |⚪️      ⚪️|
                                                        |⚪️_ _ _ ⚪️|
                        """);
                break;

            default:
                System.out.println("INVALID ROLL");
                break;
        }
    }
}
