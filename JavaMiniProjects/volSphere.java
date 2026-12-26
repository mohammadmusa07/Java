import java.util.Scanner;;
public class volSphere {
    public static void main (String[] args ){
        Scanner sc = new Scanner (System.in);
        System.out.print("ENTER THE RADIUS ( in cm ) ");
        double r = sc.nextDouble();
        double vol = (4.0/3.0) * Math.PI * Math.pow(r, 3);
        System.out.println("VOLUME OF THE CUBE = " + vol + "cm³");
        sc.close();
    }
}
