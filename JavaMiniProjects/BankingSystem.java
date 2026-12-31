import java.util.Scanner;
public class BankingSystem {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
                double balance = 100.0;
                char currency = '$';
                int savedPin = 2027;
                System.out.println("WELCOME TO THE BANK ");
                System.out.println("ENTER PIN");
                int pin = sc.nextInt();
                if (savedPin == pin ){
                    int input = 0;
                    while (input != 4) {
                        
                    
                 System.out.println("1. CHECK BALANCE ");
                System.out.println("2. WITHDRAW MONEY ");
                System.out.println("3. DEPOSIT MONEY ");
                System.out.println("4. EXIT");
                input = sc.nextInt();


                    switch (input) {
                    case 1: System.out.println(" BALANCE = " + currency + balance );
                        break;


                    case 2 : System.out.println(" ENTER AMOUNT ");
                    double amount = sc.nextDouble();
                    if ((balance - amount) < 0 ) {
                        System.out.println("INSUFFICIENT BALANCE! TRY AGAIN.");
                    }else if (amount <= 0) {
                        System.out.println("ENTER VALID INPUT");
                    }
                     else { balance = balance - amount;
                    System.out.println("BALANCE LEFT = " + balance);
                    } 
                    break;


                    case 3 : System.out.println("ENTER AMOUNT");
                    double amountt = sc.nextDouble();
                    if (amountt <= 0) {
                        System.out.println("ENTER VALID INPUT");
                    } else {
                    balance = balance + amountt;
                    System.out.println("UPDATED BALANCE  = " + balance);
                    }
                    break;


                    case 4 : System.out.println("THANK YOU. HAVE A NICE DAY !");
                         break;
                    default: System.out.println("INVALID INPUT ");
                        break;
                }
            }
                    } else {
                    System.out.println("INVALID PIN ");
                
                }
                sc.close();;
    }
}
