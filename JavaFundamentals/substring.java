public class substring {
    public static void main (String [] args){
        String email = "musa@gmail.com";
        // String username = email.substring(0, 4);
        String username = email.substring(0 , email.lastIndexOf("@"));
         System.out.println(username);
        
    }
}
