public class overLoadedMethod {
    // IT ACCEPTS THE FUNCTION IN WHICH THE PARAMETERS MATCH
    public static void main (String[]args){
       System.out.println( add(1, 2, 3));
    }
    static double add (int a , int b ){
        return a + b ;
    }
    static double add (int a , int b , int c ){
        return a + b + c ;
    }
}
