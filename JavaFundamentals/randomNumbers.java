import java.util.Random;
public class randomNumbers {
public static void main(String [] args ){
Random random = new Random();

// READ THIS FOR INT , DOUBLE , FLOAT
// int a = random.nextInt(1,7);    // INCLUDES 1 BUT EXCLUDES 7 
// double b = random.nextDouble(2,3); // INCLUDES 2 BUT NOT 3 
// System.out.println(a);
// System.out.println(b);

// BOOLEAN 
boolean isHeads = random.nextBoolean();
if(isHeads){
    System.out.println("HEADS");
} else {
    System.out.println("TAILS");
}
}
}
