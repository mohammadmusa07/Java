import java.util.Random;
import java.util.Scanner;
public class numberGuesserdoWhileLoop {
    public static void main (String [] args){
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        int num = random.nextInt(1 , 101);
        int guess = 0;
        int attempts = 0;
        do { System.out.print("ENTER YOUR GUESS ");
            attempts++;
            guess = sc.nextInt();
            if (guess > num ){
                System.out.println("LOWER. TRY AGAIN");
            } else if (guess < num ){
            System.out.println("HIGHER. TRY AGAIN");
            }
        } while (num != guess) ;
         System.out.println("CORRECT! THE NUMBER WAS " + guess);
         System.out.println("YOU GOT IT IN " + attempts + " ATTEMPTS");

        sc.close(); 
    }
}
