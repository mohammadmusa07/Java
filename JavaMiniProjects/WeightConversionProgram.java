import java.util.Scanner;
public class WeightConversionProgram {
    public static void main (String []args ){
Scanner sc = new Scanner(System.in);
        System.out.println("CHOOSE 1 or 2 ");
        System.out.println("1. lbs to kgs");
        System.out.println("2. kgs to lbs");
        int option = sc.nextInt();
        if(option == 1 ){
            System.out.print("ENTER THE WEIGHT IN POUNDS (LBS) ");
            double weight = sc.nextDouble();
            weight = (weight*0.4535);
            // USING PRINTF FOR DECIMAL PLACES CONTROL
            System.out.printf("THE WEIGHT IN KGS =%.2f%n" , weight ); 

        } else if  (option == 2){System.out.print("ENTER THE WEIGHT IN POUNDS (KGS) ");
            double weight = sc.nextDouble();
            weight = (weight/0.4535);
            // USING PRINTF FOR DECIMAL PLACES CONTROL

            System.out.printf("THE WEIGHT IN LBS =%.2f%n" , weight );

        } else {
            System.out.println("INVALID INPUT");
        }
        sc.close();
    }
}
