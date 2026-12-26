public class StringsMethods {
    public static void main ( String []args ){
        String name = "Mmusa";

        // LENGTH
        System.out.println(name.length());

        //CHARECTER 
        System.out.println(name.charAt(0)); // STARTS FROM INDEX 0 
        
        //INDEX
        System.out.println(name.indexOf("m"));

        //LAST INDEX
        System.out.println(name.lastIndexOf("m"));

        // MAKE UPPER/LOWER CASE ONLY 
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());

        // REPLACE
        System.out.println(name.replace("m", "n"));

        // EMPTY 
        System.out.println(name.isEmpty());

        // IF STRING CONTAINS SPACE/SOMETHING 
        if(name.contains(" ")){
            System.out.println("it contains space ");
        } else {
            System.out.println("it doesnt contain any space");
        
            // COMPARISON OF STRINGS 
            if (name.equals("password")) {
                System.out.println(" Your pasword cant be your name ");
                
            } else {
                System.out.println("Your pasword can be your name ");
            }
        }
    }
}
