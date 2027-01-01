import java.util.Scanner;

public class SearchArray {
    public static void main(String[] Args) {
        Scanner sc = new Scanner(System.in);

        String [] fruits = {"apple" , "banana" , "pineapple" , "mango"};

        System.out.println("ENTER THE TARGET FRUIT");
        String target = sc.nextLine();
        boolean isFound = false;

        for(int i = 0 ; i < fruits.length ; i++){
            if ( fruits[i].equals(target)) {
                System.out.print("FRUIT FOUND AT INDEX " + i);
                isFound = true;
            }
        }
        if (!isFound){
            System.out.println("THIS FRUIT IS NOT PRESENT IN THE ARRAY ");
        }
        sc.close();
        }


    }

