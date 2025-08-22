import java.util.Scanner;

public class GroßerKleiner {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("erste zahl");
        int zahl1 = scanner.nextInt();

        System.out.println("zweite zahl");
        int zahl2 = scanner.nextInt();

        if (zahl1 < zahl2){
            System.out.println( "größere zahl: " + zahl2 + " " +  "kleinere zahl: " + zahl1);
        }else if (zahl1 > zahl2) {
            System.out.println("größere zahl: " + zahl1 + " " +  "kleinere zahl: " + zahl2);
        } else {
            System.out.println(" beide zahlen sind gleich! erste zahl: " + zahl1 + " zweite zahl: " + zahl2);
        }


    }
}
