import java.util.Scanner;
public class madLibs {
    public static void main (String [] args ){

        // MAD LIBS //

    
        Scanner sc = new Scanner(System.in);
        System.out.print(" ENTER AN ADJECTIVE ");
        String adjective= sc.nextLine();

        System.out.print("NAME AN ANIMAL ");
        String animal = sc.nextLine();

        System.out.print("ENTER A NOUN ");
        String noun = sc.nextLine();

        System.out.print("ENTER A VERB");
        String verb = sc.nextLine();



        System.out.println("TODAY I SAW A " + adjective + " " + animal + "\nIT WAS IN A " + noun + ".\nSUDDENLY IT STARTED TO " + verb + ".");
        sc.close();
    }
}
