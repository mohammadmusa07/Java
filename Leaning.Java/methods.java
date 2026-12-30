import Arrays.names;

public class methods {
    public static void main (String[]args){
    // methods is a block of reuseable code that is executed when we call it ()
    String name = "Musa";
    int age = 19;
     happyBirthday(name , age);
     happyBirthday(name , age);
    }
    static void happyBirthday (String name , int age){
        System.out.println("HAPPY BIRTHDAY DEAR " + name );
        System.out.println("YOU ARE " + age + " YEARS OLD ");
    }
}
