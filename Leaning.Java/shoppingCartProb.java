import java.util.Scanner;
public class shoppingCartProb {
    public static void main (String [] args){
Scanner sc = new Scanner(System.in);
char currency = '$';
System.out.print("WHAT WOULD YOU LIKE TO BUY ? ");
String item = sc.nextLine();
System.out.print("WHAT IS THE PRICE OF THE ITEM ? ");
double price = sc.nextDouble();
System.out.print("HOW MANY WOULD YOU LIKE TO BUY ?");
int quantity = sc.nextInt();
double total = (price * quantity);
System.out.print("YOU BOUGHT " + quantity + " " + item);
System.out.print("\nYOU TOTAL IS " + currency + total );
sc.close();
    }
}
