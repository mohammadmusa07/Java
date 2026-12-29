import java.lang.reflect.Array;
import java.util.Arrays;
public class arraysTWO {
            public static void main (String[]args){
                char vowel [] = {'a' , 'e' , 'o', 'i' , 'u'};
                // LENGTH

                 System.out.println("length is " + vowel.length);
                // SORT  
                // 1,4 IS THE RANGE, IF WE OMIT IT RANGE IT TAKES THE WHOLE ARRAY
                Arrays.sort(vowel , 1 , 4);

                // FILL
                Arrays.fill(vowel, 0 , 4 , 'x');

                // BINARY SEARCH => ON SORTED ARRAYS 
                // BINARY SEARCH STARTS BY CHECKING THE MIDDLE INDEX
                int foundIndex = Arrays.binarySearch(vowel, 'x');




                System.out.println(Arrays.toString(vowel));
                System.out.println(foundIndex );



            }
}
