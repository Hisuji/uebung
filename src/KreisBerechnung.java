import java.util.Scanner;

public class KreisBerechnung {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int radius = scanner.nextInt();


         double umfang = 2 * Math.PI * radius;

         double flaecheninhalt = Math.PI * Math.pow(radius, 2);

        System.out.println("umfang: " + umfang);
        System.out.println("flächeninhalt: " + flaecheninhalt);
    }
}
