public class twoDArray {
    public static void main(String[] args) {
        String[] meats = { "chicken ", "lamb ", "beef" };
        String[] fruits = { "apple ", "mango ", "orange " };

        String[][] groceries = { meats, fruits };

        groceries[0][1] = "fish ";  // CHANGING VALUE IN THE MATRIX
        
        // for (int i = 0; i < groceries.length; i++) {
        // for (int j = 0 ; j < groceries[i].length ; j++){
        // System.out.print(groceries[i][j]);
        // }

        // LETS USE ENHANCED FOR LOOP
        for (String[] row : groceries) { // BEACUSE IT USES ARAAYS INSIDE 2D ARRAY
            // ROWS = MEATS , FRUITS
            for (String items : row) {
                System.out.print(items);
            }
            System.out.println();

        }
    }
}
