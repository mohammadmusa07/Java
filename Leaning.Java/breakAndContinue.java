public class breakAndContinue {
     public static void main (String[]args){
        // CONTINUE => SKIP 
        // BREAK => STOP
        for (int i = 1 ; i <= 10 ; i++){
            if ( i == 5){
                continue;
            }
            System.out.print(i + " ");
        }
}
}