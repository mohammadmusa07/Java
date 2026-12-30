import java.util.Scanner;
public class ternaryOperator {
     public static void main (String [] args){
     // TERNARY OPERATOR RETURNS ONE OF THE TWO VALUES
     // VARIBLE = (CONDITION)? ifTrue : ifFalse
     Scanner sc = new Scanner ( System.in);
     int num = sc.nextInt();
     String evenOrOdd = (num%2 == 0) ? "even" : "odd" ;
     System.out.println(evenOrOdd);
     sc.close();
    }
}
