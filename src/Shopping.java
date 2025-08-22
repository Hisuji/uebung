import java.util.Scanner;

public class Shopping {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("wie viele produkte hast du eingekauft ?");
        int menge = scanner.nextInt();
        double summe = 0;

        double[] werte = new double[menge];


        for (int i = 0; i < menge; i++){
            System.out.println("preis von objekt " + (i+1) + ": ");
            werte[i] = scanner.nextDouble();
        }

        for (int j = 0; j < menge; j++) {
            summe += werte[j];
        }

        // Ausgabe der Gesamtsumme
        System.out.println("Die Gesamtsumme Ihres Einkaufs beträgt: " + summe + " Euro.");
    }
}
