import java.util.Scanner;
public class compoundInterestCalculator {
    public static void main (String []args ){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter initial amount ");
        double A = sc.nextDouble();

        System.out.print("enter annual interest rate ");
        double r = sc.nextDouble();

        System.out.print("enter no of times the interest is compunded in a year ");
        int n = sc.nextInt();

        System.out.print("enter the time in years ");
        double t = sc.nextDouble();
        
        double finalAmount = A * Math.pow( 1 + r/(100*n) , n * t);
        System.out.println(finalAmount);
        sc.close();
    }
}
