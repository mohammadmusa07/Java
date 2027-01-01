public class varargs {
    public static void main (String[]args){
        /* varargs = allows a method to take varrying no of arguments 
        if we use this there is not need of overloaded methods */

        System.out.println(averageOfNumber(10 , 20 , 20 , 40));

    }
    static double averageOfNumber (double... numbers){ // THIS MAKES NUMBERS AN ARRAY
        double sum = 0 ;
        if (numbers.length == 0){
            return 0;
        }
        for ( int i  = 0 ; i < numbers.length; i++ ){
            sum += numbers[i];

        }
        return sum / numbers.length;
    

    }
}
 