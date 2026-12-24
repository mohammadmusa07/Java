import java.util.Scanner;
public class FirstClass {
    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Your Name is : "  );
        String name = scanner.nextLine();

        System.out.print("Enter your age : ");    
        int age = scanner.nextInt();

        System.out.print("what is your GPA : ");
        float GPA = scanner.nextFloat();
        System.out.print("Are you a student ? (True/False) ");
        boolean isStudent = scanner.nextBoolean();

        System.out.println("Hello " + name );
        System.out.println("You are " + age + " years old ");
        System.out.println("Your GPA is : " + GPA);
        if (isStudent){
            System.out.println("you are enrolled"  );
        } else {
            System.out.println("you are not enrolled ");
        }
        scanner.close();
    }
}

