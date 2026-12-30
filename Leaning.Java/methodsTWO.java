public class methodsTWO {
        public static void main (String[]args){
            // double number = 3;
            // square(number);
            // cube(number);
            // String a = "Mohammad";
            // String b = "Musa";
            // String result = getFullName( a , b );
            int age = 21;
            if (ageCheck(age)){
                System.out.println("You are 18+");
            } else {
                System.out.println("You are a minor");
            }

        }
        static double square(double number){
                return number * number;// sends back the value to where the method was called 
        }   
        static double cube (double number){
            return Math.pow(number, 3) ;
        } 
        static String getFullName (String first, String last){
            return first + " " + last;
        }
        static boolean ageCheck(int age){
            if(age > 18){
                return true;
            } else { 
                return false;
            }
        }
    
}
