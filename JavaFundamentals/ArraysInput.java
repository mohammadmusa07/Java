import java.util.Scanner;
public class ArraysInput {
    public static void main (String [] args ){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE SIZE OF THE ARRAY");
        int size = sc.nextInt();
        sc.nextLine();
        String [] Array = new String[size];
        for (int i = 0 ; i < Array.length ; i++){
            System.out.println("ENTER INPUTS");
            Array[i] = sc.nextLine();
        }
        for (int i = 0 ; i < Array.length ; i++){
            System.out.print(Array[i] + " ");
        }
    }
}
